package com.mapbox.navigation.core;

import androidx.annotation.RequiresPermission;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import c1.i;
import c1.v;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.annotation.module.MapboxModuleType;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.LoggingLevel;
import com.mapbox.common.TileStore;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.internal.NavigationRouterV2;
import com.mapbox.navigation.base.internal.trip.notification.TripNotificationInterceptorOwner;
import com.mapbox.navigation.base.internal.utils.RouteParsingManager;
import com.mapbox.navigation.base.internal.utils.RoutesParsingManagerKt;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.NavigationRouter;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import com.mapbox.navigation.base.route.Router;
import com.mapbox.navigation.base.route.RouterCallback;
import com.mapbox.navigation.base.route.RouterFailure;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.notification.NotificationAction;
import com.mapbox.navigation.base.trip.notification.TripNotification;
import com.mapbox.navigation.base.trip.notification.TripNotificationInterceptor;
import com.mapbox.navigation.core.accounts.BillingController;
import com.mapbox.navigation.core.adas.AdasisConfig;
import com.mapbox.navigation.core.adas.AdasisV2MessageObserver;
import com.mapbox.navigation.core.arrival.ArrivalController;
import com.mapbox.navigation.core.arrival.ArrivalObserver;
import com.mapbox.navigation.core.arrival.ArrivalProgressObserver;
import com.mapbox.navigation.core.arrival.AutoArrivalController;
import com.mapbox.navigation.core.directions.LegacyNavigationRouterAdapter;
import com.mapbox.navigation.core.directions.LegacyRouterAdapter;
import com.mapbox.navigation.core.directions.session.DirectionsSession;
import com.mapbox.navigation.core.directions.session.DirectionsSessionRoutes;
import com.mapbox.navigation.core.directions.session.IgnoredRoute;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesSetStartedParams;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.directions.session.SetNavigationRoutesStartedObserver;
import com.mapbox.navigation.core.directions.session.Utils;
import com.mapbox.navigation.core.ev.EVDynamicDataHolder;
import com.mapbox.navigation.core.history.MapboxHistoryRecorder;
import com.mapbox.navigation.core.internal.MapboxNavigationSDKInitializerImpl;
import com.mapbox.navigation.core.internal.ReachabilityService;
import com.mapbox.navigation.core.internal.RouteProgressData;
import com.mapbox.navigation.core.internal.telemetry.CustomEvent;
import com.mapbox.navigation.core.internal.telemetry.UserFeedbackCallback;
import com.mapbox.navigation.core.internal.utils.InternalUtils;
import com.mapbox.navigation.core.internal.utils.ModuleParams;
import com.mapbox.navigation.core.internal.utils.ModulesUtilsKt;
import com.mapbox.navigation.core.internal.utils.RouterExKt;
import com.mapbox.navigation.core.internal.utils.SetRoutesExKt;
import com.mapbox.navigation.core.navigator.CacheHandleWrapper;
import com.mapbox.navigation.core.navigator.TilesetDescriptorFactory;
import com.mapbox.navigation.core.preview.RoutesPreview;
import com.mapbox.navigation.core.preview.RoutesPreviewController;
import com.mapbox.navigation.core.preview.RoutesPreviewObserver;
import com.mapbox.navigation.core.replay.MapboxReplayer;
import com.mapbox.navigation.core.reroute.InternalRerouteController;
import com.mapbox.navigation.core.reroute.InternalRerouteControllerAdapter;
import com.mapbox.navigation.core.reroute.LegacyRerouteControllerAdapter;
import com.mapbox.navigation.core.reroute.MapboxRerouteController;
import com.mapbox.navigation.core.reroute.NavigationRerouteController;
import com.mapbox.navigation.core.reroute.RerouteController;
import com.mapbox.navigation.core.reroute.RerouteOptionsAdapter;
import com.mapbox.navigation.core.reroute.RerouteResult;
import com.mapbox.navigation.core.reroute.RerouteState;
import com.mapbox.navigation.core.routealternatives.AlternativeRouteMetadata;
import com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesObserver;
import com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesRequestCallback;
import com.mapbox.navigation.core.routealternatives.RouteAlternativesController;
import com.mapbox.navigation.core.routealternatives.RouteAlternativesControllerProvider;
import com.mapbox.navigation.core.routealternatives.RouteAlternativesError;
import com.mapbox.navigation.core.routealternatives.RouteAlternativesObserver;
import com.mapbox.navigation.core.routealternatives.RouteAlternativesRequestCallback;
import com.mapbox.navigation.core.routeoptions.RouteOptionsUpdater;
import com.mapbox.navigation.core.routerefresh.RouteRefreshController;
import com.mapbox.navigation.core.routerefresh.RouteRefreshControllerProvider;
import com.mapbox.navigation.core.routerefresh.RouteRefreshObserver;
import com.mapbox.navigation.core.routerefresh.RouteRefresherResult;
import com.mapbox.navigation.core.routerefresh.RoutesRefresherResult;
import com.mapbox.navigation.core.sensor.SensorData;
import com.mapbox.navigation.core.sensor.UpdateExternalSensorDataCallback;
import com.mapbox.navigation.core.telemetry.TelemetryWrapper;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadata;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadataWrapper;
import com.mapbox.navigation.core.trip.service.TripService;
import com.mapbox.navigation.core.trip.session.BannerInstructionsObserver;
import com.mapbox.navigation.core.trip.session.LegIndexUpdatedCallback;
import com.mapbox.navigation.core.trip.session.LocationObserver;
import com.mapbox.navigation.core.trip.session.NativeSetRouteError;
import com.mapbox.navigation.core.trip.session.NativeSetRouteResult;
import com.mapbox.navigation.core.trip.session.NativeSetRouteValue;
import com.mapbox.navigation.core.trip.session.NavigationSession;
import com.mapbox.navigation.core.trip.session.NavigationSessionState;
import com.mapbox.navigation.core.trip.session.NavigationSessionStateObserver;
import com.mapbox.navigation.core.trip.session.OffRouteObserver;
import com.mapbox.navigation.core.trip.session.RoadObjectsOnRouteObserver;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import com.mapbox.navigation.core.trip.session.TripSession;
import com.mapbox.navigation.core.trip.session.TripSessionLocationEngine;
import com.mapbox.navigation.core.trip.session.TripSessionState;
import com.mapbox.navigation.core.trip.session.TripSessionStateObserver;
import com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver;
import com.mapbox.navigation.core.trip.session.eh.EHorizonObserver;
import com.mapbox.navigation.core.trip.session.eh.GraphAccessor;
import com.mapbox.navigation.core.trip.session.eh.RoadObjectMatcher;
import com.mapbox.navigation.core.trip.session.eh.RoadObjectsStore;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigation.navigator.internal.NavigatorLoader;
import com.mapbox.navigation.navigator.internal.router.RouterInterfaceAdapter;
import com.mapbox.navigation.utils.internal.ConnectivityHandler;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigation.utils.internal.ThreadControllerKt;
import com.mapbox.navigation.utils.internal.Time;
import com.mapbox.navigator.ADASISv2MessageCallback;
import com.mapbox.navigator.AlertsServiceOptions;
import com.mapbox.navigator.CacheHandle;
import com.mapbox.navigator.ConfigHandle;
import com.mapbox.navigator.ElectronicHorizonOptions;
import com.mapbox.navigator.Experimental;
import com.mapbox.navigator.FallbackVersionsObserver;
import com.mapbox.navigator.HistoryRecorderHandle;
import com.mapbox.navigator.IncidentsOptions;
import com.mapbox.navigator.NavigatorConfig;
import com.mapbox.navigator.PollingConfig;
import com.mapbox.navigator.RouterInterface;
import com.mapbox.navigator.SetRoutesReason;
import com.mapbox.navigator.TileEndpointConfiguration;
import com.mapbox.navigator.TilesConfig;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.k;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¡\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\"\b\u0007\u0018\u0000 ½\u00032\u00020\u0001:\u0002½\u0003B+\b\u0001\u0012\b\u0010\u0094\u0002\u001a\u00030\u0093\u0002\u0012\b\u0010\u0099\u0002\u001a\u00030\u0098\u0002\u0012\n\b\u0002\u0010\u009c\u0002\u001a\u00030\u009b\u0002¢\u0006\u0006\bº\u0003\u0010»\u0003B\u0015\b\u0016\u0012\b\u0010\u0094\u0002\u001a\u00030\u0093\u0002¢\u0006\u0006\bº\u0003\u0010¼\u0003J1\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\rJ\u000f\u0010+\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020\t2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u0002022\u0006\u0010%\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\t2\u000e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000105H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b9\u0010\rJ\u0013\u0010:\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0017H\u0007¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\t2\b\b\u0002\u0010>\u001a\u00020\u0017H\u0007¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\t¢\u0006\u0004\bA\u0010\rJ\u0019\u0010B\u001a\u00020\t2\b\b\u0002\u0010>\u001a\u00020\u0017H\u0007¢\u0006\u0004\bB\u0010@J\u000f\u0010C\u001a\u00020\tH\u0007¢\u0006\u0004\bC\u0010\rJ\u0015\u0010C\u001a\u00020\t2\u0006\u0010\b\u001a\u00020D¢\u0006\u0004\bC\u0010EJ\r\u0010F\u001a\u00020\u0017¢\u0006\u0004\bF\u0010=J\r\u0010H\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\r\u0010K\u001a\u00020J¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010M¢\u0006\u0004\bN\u0010OJ\u001f\u0010U\u001a\u00020T2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020RH\u0007¢\u0006\u0004\bU\u0010VJ\u001d\u0010U\u001a\u00020T2\u0006\u0010Q\u001a\u00020P2\u0006\u0010\b\u001a\u00020W¢\u0006\u0004\bU\u0010XJ\u0015\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020T¢\u0006\u0004\bZ\u0010[J'\u0010^\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\\0\u00022\b\b\u0002\u0010]\u001a\u00020MH\u0007¢\u0006\u0004\b^\u0010_J3\u0010`\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010]\u001a\u00020M2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b`\u0010aJ'\u0010c\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010b\u001a\u00020MH\u0007¢\u0006\u0004\bc\u0010_J\u0017\u0010e\u001a\u00020\t2\u0006\u0010d\u001a\u00020\u0003H\u0007¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\tH\u0007¢\u0006\u0004\bg\u0010\rJ\u0017\u0010j\u001a\u00020\t2\u0006\u0010i\u001a\u00020hH\u0007¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\t2\u0006\u0010i\u001a\u00020hH\u0007¢\u0006\u0004\bl\u0010kJ\u0011\u0010n\u001a\u0004\u0018\u00010mH\u0007¢\u0006\u0004\bn\u0010oJ\u0015\u0010q\u001a\u00020\t2\u0006\u0010\b\u001a\u00020p¢\u0006\u0004\bq\u0010rJ\r\u0010s\u001a\u00020M¢\u0006\u0004\bs\u0010tJ\u0015\u0010u\u001a\b\u0012\u0004\u0012\u00020\\0\u0002H\u0007¢\u0006\u0004\bu\u0010vJ\u0013\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\bw\u0010vJ\r\u0010x\u001a\u00020\t¢\u0006\u0004\bx\u0010\rJ\u0019\u0010x\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010y¢\u0006\u0004\bx\u0010zJ\u0015\u0010x\u001a\u00020\t2\u0006\u0010\b\u001a\u00020{¢\u0006\u0004\bx\u0010|J\r\u0010}\u001a\u00020\t¢\u0006\u0004\b}\u0010\rJ\u0018\u0010\u0080\u0001\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020~¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0018\u0010\u0082\u0001\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020~¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\t2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\t2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0086\u0001J\u0019\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u001f¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0019\u0010\u008b\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u001f¢\u0006\u0006\b\u008b\u0001\u0010\u008a\u0001J\u0019\u0010\u008d\u0001\u001a\u00020\t2\u0007\u0010\u008c\u0001\u001a\u00020\u001c¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0019\u0010\u008f\u0001\u001a\u00020\t2\u0007\u0010\u008c\u0001\u001a\u00020\u001c¢\u0006\u0006\b\u008f\u0001\u0010\u008e\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\t2\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001a\u0010\u0094\u0001\u001a\u00020\t2\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0093\u0001J\u001a\u0010\u0097\u0001\u001a\u00020\t2\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001a\u0010\u0099\u0001\u001a\u00020\t2\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u0098\u0001J\u001a\u0010\u009c\u0001\u001a\u00020\t2\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001a\u0010\u009e\u0001\u001a\u00020\t2\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001¢\u0006\u0006\b\u009e\u0001\u0010\u009d\u0001J\u0019\u0010 \u0001\u001a\u00020\t2\u0007\u0010i\u001a\u00030\u009f\u0001¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0019\u0010¢\u0001\u001a\u00020\t2\u0007\u0010i\u001a\u00030\u009f\u0001¢\u0006\u0006\b¢\u0001\u0010¡\u0001J\u001c\u0010¥\u0001\u001a\u00020\t2\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001¢\u0006\u0006\b¥\u0001\u0010¦\u0001J \u0010©\u0001\u001a\u00020\t2\f\b\u0002\u0010¨\u0001\u001a\u0005\u0018\u00010§\u0001H\u0007¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001e\u0010\u00ad\u0001\u001a\u00020\t2\n\u0010¬\u0001\u001a\u0005\u0018\u00010«\u0001H\u0007¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J \u0010\u00ad\u0001\u001a\u00020\t2\f\b\u0002\u0010¬\u0001\u001a\u0005\u0018\u00010¯\u0001H\u0007¢\u0006\u0006\b\u00ad\u0001\u0010°\u0001J\u001c\u0010³\u0001\u001a\u00020\t2\n\u0010²\u0001\u001a\u0005\u0018\u00010±\u0001¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0013\u0010µ\u0001\u001a\u0005\u0018\u00010¯\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0018\u0010¸\u0001\u001a\u00020\t2\u0007\u0010·\u0001\u001a\u00020\u0017¢\u0006\u0005\b¸\u0001\u0010@J\u000f\u0010¹\u0001\u001a\u00020\u0017¢\u0006\u0005\b¹\u0001\u0010=J\u001a\u0010¼\u0001\u001a\u00020\t2\b\u0010»\u0001\u001a\u00030º\u0001¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001a\u0010¾\u0001\u001a\u00020\t2\b\u0010»\u0001\u001a\u00030º\u0001¢\u0006\u0006\b¾\u0001\u0010½\u0001J\u0019\u0010À\u0001\u001a\u00020\t2\u0007\u0010\b\u001a\u00030¿\u0001¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Ä\u0001\u001a\u00020\t2\b\u0010Ã\u0001\u001a\u00030Â\u0001¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001a\u0010Æ\u0001\u001a\u00020\t2\b\u0010Ã\u0001\u001a\u00030Â\u0001¢\u0006\u0006\bÆ\u0001\u0010Å\u0001J\u001c\u0010É\u0001\u001a\u00020\t2\b\u0010È\u0001\u001a\u00030Ç\u0001H\u0007¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001c\u0010Ë\u0001\u001a\u00020\t2\b\u0010È\u0001\u001a\u00030Ç\u0001H\u0007¢\u0006\u0006\bË\u0001\u0010Ê\u0001JL\u0010Ò\u0001\u001a\u00020\t2\u0007\u0010Ì\u0001\u001a\u00020&2\u0007\u0010Í\u0001\u001a\u00020&2\t\b\u0001\u0010Î\u0001\u001a\u00020&2\u0007\u0010Ï\u0001\u001a\u00020&2\u0012\b\u0002\u0010Ñ\u0001\u001a\u000b\u0012\u0004\u0012\u00020&\u0018\u00010Ð\u0001H\u0007¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001JV\u0010Ò\u0001\u001a\u00020\t2\u0007\u0010Ì\u0001\u001a\u00020&2\u0007\u0010Í\u0001\u001a\u00020&2\t\b\u0001\u0010Î\u0001\u001a\u00020&2\u0007\u0010Ï\u0001\u001a\u00020&2\u0012\b\u0002\u0010Ñ\u0001\u001a\u000b\u0012\u0004\u0012\u00020&\u0018\u00010Ð\u00012\b\u0010Õ\u0001\u001a\u00030Ô\u0001H\u0007¢\u0006\u0006\bÒ\u0001\u0010Ö\u0001Jb\u0010Ò\u0001\u001a\u00020\t2\u0007\u0010Ì\u0001\u001a\u00020&2\u0007\u0010Í\u0001\u001a\u00020&2\t\b\u0001\u0010Î\u0001\u001a\u00020&2\u0007\u0010Ï\u0001\u001a\u00020&2\u0010\u0010Ñ\u0001\u001a\u000b\u0012\u0004\u0012\u00020&\u0018\u00010Ð\u00012\n\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00012\n\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u0001H\u0001¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J/\u0010à\u0001\u001a\u00020\t2\u0007\u0010Û\u0001\u001a\u00020&2\t\b\u0001\u0010Ü\u0001\u001a\u00020&2\u0007\u0010Ý\u0001\u001a\u00020&H\u0001¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0013\u0010â\u0001\u001a\u00030á\u0001H\u0007¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u001a\u0010æ\u0001\u001a\u00020\t2\b\u0010å\u0001\u001a\u00030ä\u0001¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u001a\u0010è\u0001\u001a\u00020\t2\b\u0010å\u0001\u001a\u00030ä\u0001¢\u0006\u0006\bè\u0001\u0010ç\u0001J\u001a\u0010æ\u0001\u001a\u00020\t2\b\u0010å\u0001\u001a\u00030é\u0001¢\u0006\u0006\bæ\u0001\u0010ê\u0001J\u001a\u0010è\u0001\u001a\u00020\t2\b\u0010å\u0001\u001a\u00030é\u0001¢\u0006\u0006\bè\u0001\u0010ê\u0001J\u001c\u0010í\u0001\u001a\u0005\u0018\u00010ì\u00012\u0007\u0010ë\u0001\u001a\u00020\u0003¢\u0006\u0006\bí\u0001\u0010î\u0001J&\u0010í\u0001\u001a\t\u0012\u0005\u0012\u00030ì\u00010\u00022\r\u0010ï\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0006\bí\u0001\u0010ð\u0001J\u0019\u0010ò\u0001\u001a\u00020\t2\u0007\u0010i\u001a\u00030ñ\u0001¢\u0006\u0006\bò\u0001\u0010ó\u0001J\u0019\u0010ô\u0001\u001a\u00020\t2\u0007\u0010i\u001a\u00030ñ\u0001¢\u0006\u0006\bô\u0001\u0010ó\u0001J\u001a\u0010÷\u0001\u001a\u00020\t2\b\u0010ö\u0001\u001a\u00030õ\u0001¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\u001a\u0010ù\u0001\u001a\u00020\t2\b\u0010ö\u0001\u001a\u00030õ\u0001¢\u0006\u0006\bù\u0001\u0010ø\u0001J\u001c\u0010ü\u0001\u001a\u00020\t2\b\u0010û\u0001\u001a\u00030ú\u0001H\u0007¢\u0006\u0006\bü\u0001\u0010ý\u0001J\u001c\u0010þ\u0001\u001a\u00020\t2\b\u0010û\u0001\u001a\u00030ú\u0001H\u0007¢\u0006\u0006\bþ\u0001\u0010ý\u0001J(\u0010\u0081\u0002\u001a\u00020\t2\u0014\u0010\u0080\u0002\u001a\u000f\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0ÿ\u0001H\u0007¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J%\u0010\u0085\u0002\u001a\u00020\t2\b\u0010\u0080\u0002\u001a\u00030\u0083\u00022\u0007\u0010\b\u001a\u00030\u0084\u0002H\u0007¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J%\u0010\u008a\u0002\u001a\u00020\t2\b\u0010\u0088\u0002\u001a\u00030\u0087\u00022\u0007\u0010i\u001a\u00030\u0089\u0002H\u0007¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\u0011\u0010\u008c\u0002\u001a\u00020\tH\u0007¢\u0006\u0005\b\u008c\u0002\u0010\rJ\u001b\u0010\u0090\u0002\u001a\u00020\t2\u0007\u0010i\u001a\u00030\u008d\u0002H\u0000¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J\u001b\u0010\u0092\u0002\u001a\u00020\t2\u0007\u0010i\u001a\u00030\u008d\u0002H\u0000¢\u0006\u0006\b\u0091\u0002\u0010\u008f\u0002R\u001d\u0010\u0094\u0002\u001a\u00030\u0093\u00028\u0006¢\u0006\u0010\n\u0006\b\u0094\u0002\u0010\u0095\u0002\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0018\u0010\u0099\u0002\u001a\u00030\u0098\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R\u0018\u0010\u009c\u0002\u001a\u00030\u009b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0018\u0010\u009f\u0002\u001a\u00030\u009e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002R\u0018\u0010¢\u0002\u001a\u00030¡\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R\u0019\u0010¤\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010¥\u0002R\u0018\u0010§\u0002\u001a\u00030¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u0018\u0010ª\u0002\u001a\u00030©\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R\u0018\u0010\u00ad\u0002\u001a\u00030¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R \u0010°\u0002\u001a\u00030¯\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002R\u0018\u0010µ\u0002\u001a\u00030´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R\u0018\u0010¸\u0002\u001a\u00030·\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R\u0018\u0010»\u0002\u001a\u00030º\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R\u0018\u0010¾\u0002\u001a\u00030½\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u0018\u0010Á\u0002\u001a\u00030À\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0002\u0010Â\u0002R\u0017\u0010Ã\u0002\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002R\u0018\u0010Æ\u0002\u001a\u00030Å\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0002\u0010Ç\u0002R\u0017\u0010È\u0002\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R\u0018\u0010Ë\u0002\u001a\u00030Ê\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0002\u0010Ì\u0002R\u0018\u0010Î\u0002\u001a\u00030Í\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0002\u0010Ï\u0002R\u0018\u0010Ñ\u0002\u001a\u00030Ð\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0002\u0010Ò\u0002R\u0018\u0010Ô\u0002\u001a\u00030Ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0002\u0010Õ\u0002R\u0018\u0010×\u0002\u001a\u00030Ö\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0002\u0010Ø\u0002R\u0018\u0010Ú\u0002\u001a\u00030Ù\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0002\u0010Û\u0002R\u0018\u0010Ý\u0002\u001a\u00030Ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0002\u0010Þ\u0002R\u0018\u0010à\u0002\u001a\u00030ß\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0002\u0010á\u0002R\u0018\u0010ã\u0002\u001a\u00030â\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0002\u0010ä\u0002R\u0018\u0010æ\u0002\u001a\u00030å\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0002\u0010ç\u0002R\u001a\u0010é\u0002\u001a\u0005\u0018\u00010è\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0002\u0010ê\u0002R\u0018\u0010ì\u0002\u001a\u00030ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R\u0018\u0010ï\u0002\u001a\u00030î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0002\u0010ð\u0002R\u001c\u0010ò\u0002\u001a\u0005\u0018\u00010ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0002\u0010ó\u0002R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010ô\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010õ\u0002R\u0018\u0010ö\u0002\u001a\u00030ô\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0002\u0010õ\u0002R\u001c\u0010ø\u0002\u001a\u0005\u0018\u00010÷\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0002\u0010ù\u0002R\u001f\u0010û\u0002\u001a\n\u0012\u0005\u0012\u00030ñ\u00010ú\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0002\u0010ü\u0002R\u001d\u0010þ\u0002\u001a\u00030ý\u00028\u0006¢\u0006\u0010\n\u0006\bþ\u0002\u0010ÿ\u0002\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003R\u001d\u0010\u0083\u0003\u001a\u00030\u0082\u00038\u0006¢\u0006\u0010\n\u0006\b\u0083\u0003\u0010\u0084\u0003\u001a\u0006\b\u0085\u0003\u0010\u0086\u0003R\u001d\u0010\u0088\u0003\u001a\u00030\u0087\u00038\u0006¢\u0006\u0010\n\u0006\b\u0088\u0003\u0010\u0089\u0003\u001a\u0006\b\u008a\u0003\u0010\u008b\u0003R\u001d\u0010\u008d\u0003\u001a\u00030\u008c\u00038\u0006¢\u0006\u0010\n\u0006\b\u008d\u0003\u0010\u008e\u0003\u001a\u0006\b\u008f\u0003\u0010\u0090\u0003R\u001d\u0010\u0092\u0003\u001a\u00030\u0091\u00038\u0006¢\u0006\u0010\n\u0006\b\u0092\u0003\u0010\u0093\u0003\u001a\u0006\b\u0094\u0003\u0010\u0095\u0003R'\u0010\u0097\u0003\u001a\u00030\u0096\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0097\u0003\u0010\u0098\u0003\u0012\u0005\b\u009b\u0003\u0010\r\u001a\u0006\b\u0099\u0003\u0010\u009a\u0003R \u0010\u009c\u0003\u001a\u00030\u0091\u00038\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009c\u0003\u0010\u0093\u0003\u001a\u0006\b\u009d\u0003\u0010\u0095\u0003R'\u0010\u009f\u0003\u001a\u00030\u009e\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u009f\u0003\u0010 \u0003\u0012\u0005\b£\u0003\u0010\r\u001a\u0006\b¡\u0003\u0010¢\u0003R\u001b\u0010¤\u0003\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0003\u0010¥\u0003R\u001b\u0010¦\u0003\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0003\u0010§\u0003R)\u0010©\u0003\u001a\u00020\u00172\u0007\u0010¨\u0003\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b©\u0003\u0010ª\u0003\u001a\u0005\b©\u0003\u0010=R(\u0010±\u0003\u001a\u00030«\u00038FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b¬\u0003\u0010\u00ad\u0003\u0012\u0005\b°\u0003\u0010\r\u001a\u0006\b®\u0003\u0010¯\u0003R\u0018\u0010´\u0003\u001a\u00030÷\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b²\u0003\u0010³\u0003R\u001f\u0010¹\u0003\u001a\u00030µ\u00038FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b¸\u0003\u0010\r\u001a\u0006\b¶\u0003\u0010·\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006¾\u0003"}, d2 = {"Lcom/mapbox/navigation/core/MapboxNavigation;", "", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", MapExtensionsKt.ROUTES_SOURCE, "Lcom/mapbox/navigation/core/SetRoutes;", "setRoutesInfo", "Lcom/mapbox/navigation/core/RoutesSetCallback;", "callback", "", "internalSetNavigationRoutes", "(Ljava/util/List;Lcom/mapbox/navigation/core/SetRoutes;Lcom/mapbox/navigation/core/RoutesSetCallback;)V", "resetTripSessionRoutes", "()V", "Lcom/mapbox/navigation/core/trip/session/NativeSetRouteResult;", "setRoutesToTripSession", "(Ljava/util/List;Lcom/mapbox/navigation/core/SetRoutes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigator/ConfigHandle;", "config", "Lcom/mapbox/navigation/navigator/internal/NavigatorLoader$HistoryRecorderHandles;", "createHistoryRecorderHandles", "(Lcom/mapbox/navigator/ConfigHandle;)Lcom/mapbox/navigation/navigator/internal/NavigatorLoader$HistoryRecorderHandles;", "assignHistoryRecorders", "", "withTripService", "withReplayEnabled", "startSession", "(ZZ)V", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "createInternalRoutesObserver", "()Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;", "createInternalOffRouteObserver", "()Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;", "com/mapbox/navigation/core/MapboxNavigation$createInternalFallbackVersionsObserver$1", "createInternalFallbackVersionsObserver", "()Lcom/mapbox/navigation/core/MapboxNavigation$createInternalFallbackVersionsObserver$1;", "isFallback", "", "tilesVersion", "recreateNavigatorInstance", "(ZLjava/lang/String;)V", FeedbackEvent.REROUTE, "obtainUserAgent", "()Ljava/lang/String;", "Lc1/v;", "Lcom/mapbox/navigation/base/trip/notification/NotificationAction;", "channel", "monitorNotificationActionButton", "(Lc1/v;)V", "Lcom/mapbox/navigator/TilesConfig;", "createTilesConfig", "(ZLjava/lang/String;)Lcom/mapbox/navigator/TilesConfig;", "Lkotlin/Function0;", V6FeatureType.BLOCK, "runIfNotDestroyed", "(Lkotlin/jvm/functions/Function0;)V", "setUpRouteCacheClearer", "prepareNavigationForRoutesParsing", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReplayEnabled", "()Z", "withForegroundService", "startTripSession", "(Z)V", "stopTripSession", "startReplayTripSession", "resetTripSession", "Lcom/mapbox/navigation/core/TripSessionResetCallback;", "(Lcom/mapbox/navigation/core/TripSessionResetCallback;)V", "isRunningForegroundService", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "getTripSessionState", "()Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "getNavigationSessionState", "()Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "", "getZLevel", "()Ljava/lang/Integer;", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeOptions", "Lcom/mapbox/navigation/base/route/RouterCallback;", "routesRequestCallback", "", "requestRoutes", "(Lcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/navigation/base/route/RouterCallback;)J", "Lcom/mapbox/navigation/base/route/NavigationRouterCallback;", "(Lcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/navigation/base/route/NavigationRouterCallback;)J", "requestId", "cancelRouteRequest", "(J)V", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "initialLegIndex", "setRoutes", "(Ljava/util/List;I)V", "setNavigationRoutes", "(Ljava/util/List;ILcom/mapbox/navigation/core/RoutesSetCallback;)V", "primaryRouteIndex", "setRoutesPreview", "newPrimaryRoute", "changeRoutesPreviewPrimaryRoute", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)V", "moveRoutesFromPreviewToNavigator", "Lcom/mapbox/navigation/core/preview/RoutesPreviewObserver;", "observer", "registerRoutesPreviewObserver", "(Lcom/mapbox/navigation/core/preview/RoutesPreviewObserver;)V", "unregisterRoutesPreviewObserver", "Lcom/mapbox/navigation/core/preview/RoutesPreview;", "getRoutesPreview", "()Lcom/mapbox/navigation/core/preview/RoutesPreview;", "Lcom/mapbox/navigation/core/RoadGraphDataUpdateCallback;", "requestRoadGraphDataUpdate", "(Lcom/mapbox/navigation/core/RoadGraphDataUpdateCallback;)V", "currentLegIndex", "()I", "getRoutes", "()Ljava/util/List;", "getNavigationRoutes", "requestAlternativeRoutes", "Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesRequestCallback;", "(Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesRequestCallback;)V", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesRequestCallback;", "(Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesRequestCallback;)V", "onDestroy", "Lcom/mapbox/navigation/core/trip/session/LocationObserver;", "locationObserver", "registerLocationObserver", "(Lcom/mapbox/navigation/core/trip/session/LocationObserver;)V", "unregisterLocationObserver", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "routeProgressObserver", "registerRouteProgressObserver", "(Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;)V", "unregisterRouteProgressObserver", "offRouteObserver", "registerOffRouteObserver", "(Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;)V", "unregisterOffRouteObserver", "routesObserver", "registerRoutesObserver", "(Lcom/mapbox/navigation/core/directions/session/RoutesObserver;)V", "unregisterRoutesObserver", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionsObserver;", "bannerInstructionsObserver", "registerBannerInstructionsObserver", "(Lcom/mapbox/navigation/core/trip/session/BannerInstructionsObserver;)V", "unregisterBannerInstructionsObserver", "Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "voiceInstructionsObserver", "registerVoiceInstructionsObserver", "(Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;)V", "unregisterVoiceInstructionsObserver", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "tripSessionStateObserver", "registerTripSessionStateObserver", "(Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;)V", "unregisterTripSessionStateObserver", "Lcom/mapbox/navigation/core/RoutesInvalidatedObserver;", "registerRoutesInvalidatedObserver", "(Lcom/mapbox/navigation/core/RoutesInvalidatedObserver;)V", "unregisterRoutesInvalidatedObserver", "Lcom/mapbox/navigation/base/trip/notification/TripNotificationInterceptor;", "interceptor", "setTripNotificationInterceptor", "(Lcom/mapbox/navigation/base/trip/notification/TripNotificationInterceptor;)V", "Lcom/mapbox/navigation/core/arrival/ArrivalController;", "arrivalController", "setArrivalController", "(Lcom/mapbox/navigation/core/arrival/ArrivalController;)V", "Lcom/mapbox/navigation/core/reroute/RerouteController;", "rerouteController", "setRerouteController", "(Lcom/mapbox/navigation/core/reroute/RerouteController;)V", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;", "(Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;)V", "Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;", "rerouteOptionsAdapter", "setRerouteOptionsAdapter", "(Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;)V", "getRerouteController", "()Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;", "enabled", "setRerouteEnabled", "isRerouteEnabled", "Lcom/mapbox/navigation/core/arrival/ArrivalObserver;", "arrivalObserver", "registerArrivalObserver", "(Lcom/mapbox/navigation/core/arrival/ArrivalObserver;)V", "unregisterArrivalObserver", "Lcom/mapbox/navigation/core/trip/session/LegIndexUpdatedCallback;", "navigateNextRouteLeg", "(Lcom/mapbox/navigation/core/trip/session/LegIndexUpdatedCallback;)V", "Lcom/mapbox/navigation/core/trip/session/RoadObjectsOnRouteObserver;", "roadObjectsOnRouteObserver", "registerRoadObjectsOnRouteObserver", "(Lcom/mapbox/navigation/core/trip/session/RoadObjectsOnRouteObserver;)V", "unregisterRoadObjectsOnRouteObserver", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;", "eHorizonObserver", "registerEHorizonObserver", "(Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;)V", "unregisterEHorizonObserver", "feedbackType", "description", "feedbackSource", "screenshot", "", "feedbackSubType", "postUserFeedback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;", "feedbackMetadata", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;)V", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;", "userFeedbackCallback", "postUserFeedback$libnavigation_core_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;)V", "payload", "customEventType", "customEventVersion", "postCustomEvent$libnavigation_core_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "postCustomEvent", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadataWrapper;", "provideFeedbackMetadataWrapper", "()Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadataWrapper;", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesObserver;", "routeAlternativesObserver", "registerRouteAlternativesObserver", "(Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesObserver;)V", "unregisterRouteAlternativesObserver", "Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesObserver;", "(Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesObserver;)V", "navigationRoute", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "getAlternativeMetadataFor", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "navigationRoutes", "(Ljava/util/List;)Ljava/util/List;", "Lcom/mapbox/navigation/core/NavigationVersionSwitchObserver;", "registerNavigationVersionSwitchObserver", "(Lcom/mapbox/navigation/core/NavigationVersionSwitchObserver;)V", "unregisterNavigationVersionSwitchObserver", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionStateObserver;", "navigationSessionStateObserver", "registerNavigationSessionStateObserver", "(Lcom/mapbox/navigation/core/trip/session/NavigationSessionStateObserver;)V", "unregisterNavigationSessionStateObserver", "Lcom/mapbox/navigation/core/DeveloperMetadataObserver;", "developerMetadataObserver", "registerDeveloperMetadataObserver", "(Lcom/mapbox/navigation/core/DeveloperMetadataObserver;)V", "unregisterDeveloperMetadataObserver", "", "data", "onEVDataUpdated", "(Ljava/util/Map;)V", "Lcom/mapbox/navigation/core/sensor/SensorData;", "Lcom/mapbox/navigation/core/sensor/UpdateExternalSensorDataCallback;", "updateExternalSensorData", "(Lcom/mapbox/navigation/core/sensor/SensorData;Lcom/mapbox/navigation/core/sensor/UpdateExternalSensorDataCallback;)V", "Lcom/mapbox/navigation/core/adas/AdasisConfig;", "adasisConfig", "Lcom/mapbox/navigation/core/adas/AdasisV2MessageObserver;", "setAdasisMessageObserver", "(Lcom/mapbox/navigation/core/adas/AdasisConfig;Lcom/mapbox/navigation/core/adas/AdasisV2MessageObserver;)V", "resetAdasisMessageObserver", "Lcom/mapbox/navigation/core/directions/session/SetNavigationRoutesStartedObserver;", "registerOnRoutesSetStartedObserver$libnavigation_core_release", "(Lcom/mapbox/navigation/core/directions/session/SetNavigationRoutesStartedObserver;)V", "registerOnRoutesSetStartedObserver", "unregisterOnRoutesSetStartedObserver$libnavigation_core_release", "unregisterOnRoutesSetStartedObserver", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "getNavigationOptions", "()Lcom/mapbox/navigation/base/options/NavigationOptions;", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "Lcom/mapbox/navigation/core/telemetry/TelemetryWrapper;", "telemetryWrapper", "Lcom/mapbox/navigation/core/telemetry/TelemetryWrapper;", "Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "directionsSession", "Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "historyRecorderHandles", "Lcom/mapbox/navigation/navigator/internal/NavigatorLoader$HistoryRecorderHandles;", "Lcom/mapbox/navigation/core/trip/service/TripService;", "tripService", "Lcom/mapbox/navigation/core/trip/service/TripService;", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "tripSession", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "Lcom/mapbox/navigation/core/trip/session/NavigationSession;", "navigationSession", "Lcom/mapbox/navigation/core/trip/session/NavigationSession;", "Lcom/mapbox/navigation/core/HistoryRecordingStateHandler;", "historyRecordingStateHandler", "Lcom/mapbox/navigation/core/HistoryRecordingStateHandler;", "getHistoryRecordingStateHandler$libnavigation_core_release", "()Lcom/mapbox/navigation/core/HistoryRecordingStateHandler;", "Lcom/mapbox/navigation/core/DeveloperMetadataAggregator;", "developerMetadataAggregator", "Lcom/mapbox/navigation/core/DeveloperMetadataAggregator;", "Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;", "tripSessionLocationEngine", "Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;", "Lcom/mapbox/navigation/core/accounts/BillingController;", "billingController", "Lcom/mapbox/navigation/core/accounts/BillingController;", "Lcom/mapbox/navigation/utils/internal/ConnectivityHandler;", "connectivityHandler", "Lcom/mapbox/navigation/utils/internal/ConnectivityHandler;", "Lcom/mapbox/navigation/base/internal/trip/notification/TripNotificationInterceptorOwner;", "tripNotificationInterceptorOwner", "Lcom/mapbox/navigation/base/internal/trip/notification/TripNotificationInterceptorOwner;", "internalRoutesObserver", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "Lcom/mapbox/navigation/core/RoutesCacheClearer;", "routesCacheClearer", "Lcom/mapbox/navigation/core/RoutesCacheClearer;", "internalOffRouteObserver", "Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;", "Lcom/mapbox/navigator/FallbackVersionsObserver;", "internalFallbackVersionsObserver", "Lcom/mapbox/navigator/FallbackVersionsObserver;", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesController;", "routeAlternativesController", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesController;", "Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;", "arrivalProgressObserver", "Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;", "Lcom/mapbox/navigator/ElectronicHorizonOptions;", "electronicHorizonOptions", "Lcom/mapbox/navigator/ElectronicHorizonOptions;", "Lcom/mapbox/navigation/core/preview/RoutesPreviewController;", "routesPreviewController", "Lcom/mapbox/navigation/core/preview/RoutesPreviewController;", "Lkotlinx/coroutines/sync/b;", "routeUpdateMutex", "Lkotlinx/coroutines/sync/b;", "Lcom/mapbox/navigator/RouterInterface;", "nativeRouter", "Lcom/mapbox/navigator/RouterInterface;", "Lcom/mapbox/navigation/core/RoutesProgressDataProvider;", "routesProgressDataProvider", "Lcom/mapbox/navigation/core/RoutesProgressDataProvider;", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "evDynamicDataHolder", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "Lcom/mapbox/navigation/base/internal/NavigationRouterV2;", "moduleRouter", "Lcom/mapbox/navigation/base/internal/NavigationRouterV2;", "Lcom/mapbox/navigator/IncidentsOptions;", "incidentsOptions", "Lcom/mapbox/navigator/IncidentsOptions;", "Lcom/mapbox/navigator/PollingConfig;", "pollingConfig", "Lcom/mapbox/navigator/PollingConfig;", "Lcom/mapbox/navigator/NavigatorConfig;", "navigatorConfig", "Lcom/mapbox/navigator/NavigatorConfig;", "Ljava/lang/reflect/Field;", "notificationChannelField", "Ljava/lang/reflect/Field;", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController;", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController;", "defaultRerouteController", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "_navigator", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "", "navigationVersionSwitchObservers", "Ljava/util/Set;", "Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectsStore;", "roadObjectsStore", "Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectsStore;", "getRoadObjectsStore", "()Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectsStore;", "Lcom/mapbox/navigation/core/trip/session/eh/GraphAccessor;", "graphAccessor", "Lcom/mapbox/navigation/core/trip/session/eh/GraphAccessor;", "getGraphAccessor", "()Lcom/mapbox/navigation/core/trip/session/eh/GraphAccessor;", "Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory;", "tilesetDescriptorFactory", "Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory;", "getTilesetDescriptorFactory", "()Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory;", "Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectMatcher;", "roadObjectMatcher", "Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectMatcher;", "getRoadObjectMatcher", "()Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectMatcher;", "Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", "historyRecorder", "Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", "getHistoryRecorder", "()Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshController;", "routeRefreshController", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshController;", "getRouteRefreshController", "()Lcom/mapbox/navigation/core/routerefresh/RouteRefreshController;", "getRouteRefreshController$annotations", "copilotHistoryRecorder", "getCopilotHistoryRecorder$libnavigation_core_release", "Lcom/mapbox/navigation/core/EtcGateApi;", "etcGateAPI", "Lcom/mapbox/navigation/core/EtcGateApi;", "getEtcGateAPI", "()Lcom/mapbox/navigation/core/EtcGateApi;", "getEtcGateAPI$annotations", "reachabilityObserverId", "Ljava/lang/Long;", "latestLegIndex", "Ljava/lang/Integer;", "<set-?>", "isDestroyed", "Z", "Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "mapboxReplayer$delegate", "Lkotlin/Lazy;", "getMapboxReplayer", "()Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "getMapboxReplayer$annotations", "mapboxReplayer", "getNavigator$libnavigation_core_release", "()Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "navigator", "Lcom/mapbox/navigator/Experimental;", "getExperimental", "()Lcom/mapbox/navigator/Experimental;", "getExperimental$annotations", "experimental", "<init>", "(Lcom/mapbox/navigation/base/options/NavigationOptions;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/core/telemetry/TelemetryWrapper;)V", "(Lcom/mapbox/navigation/base/options/NavigationOptions;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
@UiThread
public final class MapboxNavigation {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxNavigation";

    @Deprecated
    private static final double ONE_SECOND_IN_MILLIS = 1000.0d;

    @Deprecated
    private static volatile boolean hasInstance;

    @Nullable
    private MapboxNativeNavigator _navigator;

    @NotNull
    private final ArrivalProgressObserver arrivalProgressObserver;

    @NotNull
    private final BillingController billingController;

    @NotNull
    private final ConnectivityHandler connectivityHandler;

    @NotNull
    private final MapboxHistoryRecorder copilotHistoryRecorder;

    @NotNull
    private final InternalRerouteController defaultRerouteController;

    @NotNull
    private final DeveloperMetadataAggregator developerMetadataAggregator;

    @NotNull
    private final DirectionsSession directionsSession;

    @NotNull
    private final ElectronicHorizonOptions electronicHorizonOptions;

    @NotNull
    private final EtcGateApi etcGateAPI;

    @NotNull
    private final EVDynamicDataHolder evDynamicDataHolder;

    @NotNull
    private final GraphAccessor graphAccessor;

    @NotNull
    private final MapboxHistoryRecorder historyRecorder;

    @NotNull
    private NavigatorLoader.HistoryRecorderHandles historyRecorderHandles;

    @NotNull
    private final HistoryRecordingStateHandler historyRecordingStateHandler;

    @Nullable
    private final IncidentsOptions incidentsOptions;

    @NotNull
    private final FallbackVersionsObserver internalFallbackVersionsObserver;

    @NotNull
    private final OffRouteObserver internalOffRouteObserver;

    @NotNull
    private final RoutesObserver internalRoutesObserver;
    private volatile boolean isDestroyed;

    @Nullable
    private Integer latestLegIndex;

    @NotNull
    private final JobControl mainJobController;

    /* JADX INFO: renamed from: mapboxReplayer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapboxReplayer;

    @NotNull
    private final NavigationRouterV2 moduleRouter;

    @NotNull
    private final RouterInterface nativeRouter;

    @NotNull
    private final NavigationOptions navigationOptions;

    @NotNull
    private final NavigationSession navigationSession;

    @NotNull
    private final Set<NavigationVersionSwitchObserver> navigationVersionSwitchObservers;

    @NotNull
    private final NavigatorConfig navigatorConfig;

    @Nullable
    private Field notificationChannelField;

    @NotNull
    private final PollingConfig pollingConfig;

    @Nullable
    private Long reachabilityObserverId;

    @Nullable
    private InternalRerouteController rerouteController;

    @NotNull
    private final RoadObjectMatcher roadObjectMatcher;

    @NotNull
    private final RoadObjectsStore roadObjectsStore;

    @NotNull
    private final RouteAlternativesController routeAlternativesController;

    @NotNull
    private final RouteRefreshController routeRefreshController;

    @NotNull
    private final kotlinx.coroutines.sync.b routeUpdateMutex;

    @NotNull
    private final RoutesCacheClearer routesCacheClearer;

    @NotNull
    private final RoutesPreviewController routesPreviewController;

    @NotNull
    private final RoutesProgressDataProvider routesProgressDataProvider;

    @NotNull
    private final TelemetryWrapper telemetryWrapper;

    @NotNull
    private final ThreadController threadController;

    @NotNull
    private final TilesetDescriptorFactory tilesetDescriptorFactory;

    @NotNull
    private final TripNotificationInterceptorOwner tripNotificationInterceptorOwner;

    @NotNull
    private final TripService tripService;

    @NotNull
    private final TripSession tripSession;

    @NotNull
    private final TripSessionLocationEngine tripSessionLocationEngine;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(1, obj, MapboxNavigation.class, "prepareNavigationForRoutesParsing", "prepareNavigationForRoutesParsing(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@NotNull Continuation<? super Unit> continuation) {
            return ((MapboxNavigation) this.receiver).prepareNavigationForRoutesParsing(continuation);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<List<? extends NavigationRoute>> {
        AnonymousClass2(Object obj) {
            super(0, obj, MapboxNavigation.class, "getNavigationRoutes", "getNavigationRoutes()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<NavigationRoute> invoke() {
            return ((MapboxNavigation) this.receiver).getNavigationRoutes();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/MapboxNavigation$Companion;", "", "()V", "LOG_CATEGORY", "", "ONE_SECOND_IN_MILLIS", "", "hasInstance", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$internalSetNavigationRoutes$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$internalSetNavigationRoutes$2", f = "MapboxNavigation.kt", i = {0, 1}, l = {2268, 1130}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C07472 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RoutesSetCallback $callback;
        final /* synthetic */ List<NavigationRoute> $routes;
        final /* synthetic */ SetRoutes $setRoutesInfo;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07472(SetRoutes setRoutes, List<NavigationRoute> list, RoutesSetCallback routesSetCallback, Continuation<? super C07472> continuation) {
            super(2, continuation);
            this.$setRoutesInfo = setRoutes;
            this.$routes = list;
            this.$callback = routesSetCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxNavigation.this.new C07472(this.$setRoutesInfo, this.$routes, this.$callback, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x014a A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:7:0x0025, B:41:0x0144, B:43:0x014a, B:44:0x0176, B:46:0x017c, B:47:0x01a1, B:59:0x0214, B:58:0x0211, B:49:0x01b2, B:51:0x01b6, B:52:0x01cf, B:54:0x01d5, B:55:0x01e3, B:62:0x021c, B:63:0x0221), top: B:67:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x017c A[Catch: all -> 0x002a, LOOP:0: B:44:0x0176->B:46:0x017c, LOOP_END, TryCatch #1 {all -> 0x002a, blocks: (B:7:0x0025, B:41:0x0144, B:43:0x014a, B:44:0x0176, B:46:0x017c, B:47:0x01a1, B:59:0x0214, B:58:0x0211, B:49:0x01b2, B:51:0x01b6, B:52:0x01cf, B:54:0x01d5, B:55:0x01e3, B:62:0x021c, B:63:0x0221), top: B:67:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01b2 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:7:0x0025, B:41:0x0144, B:43:0x014a, B:44:0x0176, B:46:0x017c, B:47:0x01a1, B:59:0x0214, B:58:0x0211, B:49:0x01b2, B:51:0x01b6, B:52:0x01cf, B:54:0x01d5, B:55:0x01e3, B:62:0x021c, B:63:0x0221), top: B:67:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01b6 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:7:0x0025, B:41:0x0144, B:43:0x014a, B:44:0x0176, B:46:0x017c, B:47:0x01a1, B:59:0x0214, B:58:0x0211, B:49:0x01b2, B:51:0x01b6, B:52:0x01cf, B:54:0x01d5, B:55:0x01e3, B:62:0x021c, B:63:0x0221), top: B:67:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x01d5 A[Catch: all -> 0x002a, LOOP:1: B:52:0x01cf->B:54:0x01d5, LOOP_END, TryCatch #1 {all -> 0x002a, blocks: (B:7:0x0025, B:41:0x0144, B:43:0x014a, B:44:0x0176, B:46:0x017c, B:47:0x01a1, B:59:0x0214, B:58:0x0211, B:49:0x01b2, B:51:0x01b6, B:52:0x01cf, B:54:0x01d5, B:55:0x01e3, B:62:0x021c, B:63:0x0221), top: B:67:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0210  */
        /* JADX WARN: Code duplicated, block: B:58:0x0211 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:7:0x0025, B:41:0x0144, B:43:0x014a, B:44:0x0176, B:46:0x017c, B:47:0x01a1, B:59:0x0214, B:58:0x0211, B:49:0x01b2, B:51:0x01b6, B:52:0x01cf, B:54:0x01d5, B:55:0x01e3, B:62:0x021c, B:63:0x0221), top: B:67:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x021c A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #1 {all -> 0x002a, blocks: (B:7:0x0025, B:41:0x0144, B:43:0x014a, B:44:0x0176, B:46:0x017c, B:47:0x01a1, B:59:0x0214, B:58:0x0211, B:49:0x01b2, B:51:0x01b6, B:52:0x01cf, B:54:0x01d5, B:55:0x01e3, B:62:0x021c, B:63:0x0221), top: B:67:0x0025 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlinx.coroutines.sync.b bVar;
            SetRoutes setRoutes;
            RoutesSetCallback routesSetCallback;
            List<NavigationRoute> list;
            MapboxNavigation mapboxNavigation;
            kotlinx.coroutines.sync.b bVar2;
            Throwable th;
            RoutesSetCallback routesSetCallback2;
            MapboxNavigation mapboxNavigation2;
            SetRoutes setRoutes2;
            List<NavigationRoute> list2;
            Expected<RoutesSetError, RoutesSetSuccess> expectedCreateError;
            NativeSetRouteResult nativeSetRouteResult;
            ArrayList arrayList;
            Iterator<T> it;
            Expected<RoutesSetError, RoutesSetSuccess> expectedCreateError2;
            LinkedHashMap linkedHashMap;
            Iterator<T> it2;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    bVar = MapboxNavigation.this.routeUpdateMutex;
                    SetRoutes setRoutes3 = this.$setRoutesInfo;
                    List<NavigationRoute> list3 = this.$routes;
                    MapboxNavigation mapboxNavigation3 = MapboxNavigation.this;
                    RoutesSetCallback routesSetCallback3 = this.$callback;
                    this.L$0 = bVar;
                    this.L$1 = setRoutes3;
                    this.L$2 = list3;
                    this.L$3 = mapboxNavigation3;
                    this.L$4 = routesSetCallback3;
                    this.label = 1;
                    if (bVar.b(null, this) == objC) {
                        return objC;
                    }
                    setRoutes = setRoutes3;
                    routesSetCallback = routesSetCallback3;
                    list = list3;
                    mapboxNavigation = mapboxNavigation3;
                } else {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        routesSetCallback2 = (RoutesSetCallback) this.L$4;
                        mapboxNavigation2 = (MapboxNavigation) this.L$3;
                        list2 = (List) this.L$2;
                        setRoutes2 = (SetRoutes) this.L$1;
                        bVar2 = (kotlinx.coroutines.sync.b) this.L$0;
                        try {
                            ResultKt.b(obj);
                            nativeSetRouteResult = (NativeSetRouteResult) obj;
                            if (nativeSetRouteResult instanceof NativeSetRouteValue) {
                                DirectionsSessionRoutes directionsSessionRoutesCreateDirectionsSessionRoutes = Utils.INSTANCE.createDirectionsSessionRoutes(list2, (NativeSetRouteValue) nativeSetRouteResult, setRoutes2);
                                mapboxNavigation2.directionsSession.setNavigationRoutesFinished(directionsSessionRoutesCreateDirectionsSessionRoutes);
                                List<IgnoredRoute> ignoredRoutes = directionsSessionRoutesCreateDirectionsSessionRoutes.getIgnoredRoutes();
                                linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(s.e(g.v(ignoredRoutes, 10)), 16));
                                it2 = ignoredRoutes.iterator();
                                while (it2.hasNext()) {
                                    Pair pairA = TuplesKt.a(((IgnoredRoute) it2.next()).getNavigationRoute().getId(), new RoutesSetError("invalid alternative"));
                                    linkedHashMap.put(pairA.h(), pairA.i());
                                }
                                expectedCreateError2 = ExpectedFactory.createValue(new RoutesSetSuccess(linkedHashMap));
                                Intrinsics.i(expectedCreateError2, "createValue(\n           …                        )");
                            } else {
                                if (nativeSetRouteResult instanceof NativeSetRouteError) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append("Routes with IDs ");
                                List<NavigationRoute> list4 = list2;
                                arrayList = new ArrayList(g.v(list4, 10));
                                it = list4.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((NavigationRoute) it.next()).getId());
                                }
                                sb.append(arrayList);
                                sb.append(" will be ignored as they are not valid");
                                LoggerProviderKt.logE$default(sb.toString(), (String) null, 2, (Object) null);
                                expectedCreateError2 = ExpectedFactory.createError(new RoutesSetError(((NativeSetRouteError) nativeSetRouteResult).getError()));
                                Intrinsics.i(expectedCreateError2, "createError(\n           …                        )");
                                mapboxNavigation2.getHistoryRecordingStateHandler().lastSetRoutesFailed();
                            }
                            routesSetCallback = routesSetCallback2;
                            expectedCreateError = expectedCreateError2;
                            if (routesSetCallback != null) {
                                routesSetCallback.onRoutesSet(expectedCreateError);
                            }
                            Unit unit = Unit.f48771a;
                            bVar2.c(null);
                            return Unit.f48771a;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar2.c(null);
                            throw th;
                        }
                    }
                    routesSetCallback = (RoutesSetCallback) this.L$4;
                    mapboxNavigation = (MapboxNavigation) this.L$3;
                    list = (List) this.L$2;
                    setRoutes = (SetRoutes) this.L$1;
                    kotlinx.coroutines.sync.b bVar3 = (kotlinx.coroutines.sync.b) this.L$0;
                    ResultKt.b(obj);
                    bVar = bVar3;
                }
                if (setRoutes instanceof SetRoutes.Alternatives) {
                    String id = ((NavigationRoute) CollectionsKt___CollectionsKt.g0(list)).getId();
                    NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0(mapboxNavigation.directionsSession.getRoutes());
                    if (!Intrinsics.e(id, navigationRoute == null ? null : navigationRoute.getId())) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Alternatives ");
                        List listA0 = CollectionsKt___CollectionsKt.a0(list, 1);
                        ArrayList arrayList2 = new ArrayList(g.v(listA0, 10));
                        Iterator it3 = listA0.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((NavigationRoute) it3.next()).getId());
                        }
                        sb2.append(arrayList2);
                        sb2.append(" are outdated. Primary route has changed from ");
                        sb2.append(((NavigationRoute) CollectionsKt___CollectionsKt.g0(list)).getId());
                        sb2.append(" to ");
                        NavigationRoute navigationRoute2 = (NavigationRoute) CollectionsKt___CollectionsKt.i0(mapboxNavigation.directionsSession.getRoutes());
                        sb2.append((Object) (navigationRoute2 == null ? null : navigationRoute2.getId()));
                        expectedCreateError = ExpectedFactory.createError(new RoutesSetError(sb2.toString()));
                        Intrinsics.i(expectedCreateError, "createError(\n           …  )\n                    )");
                        bVar2 = bVar;
                    }
                    if (routesSetCallback != null) {
                        routesSetCallback.onRoutesSet(expectedCreateError);
                    }
                    Unit unit2 = Unit.f48771a;
                    bVar2.c(null);
                    return Unit.f48771a;
                }
                mapboxNavigation.getHistoryRecordingStateHandler().setRoutes(list);
                this.L$0 = bVar;
                this.L$1 = setRoutes;
                this.L$2 = list;
                this.L$3 = mapboxNavigation;
                this.L$4 = routesSetCallback;
                this.label = 2;
                Object routesToTripSession = mapboxNavigation.setRoutesToTripSession(list, setRoutes, this);
                if (routesToTripSession == objC) {
                    return objC;
                }
                routesSetCallback2 = routesSetCallback;
                mapboxNavigation2 = mapboxNavigation;
                setRoutes2 = setRoutes;
                List<NavigationRoute> list5 = list;
                bVar2 = bVar;
                obj = routesToTripSession;
                list2 = list5;
                nativeSetRouteResult = (NativeSetRouteResult) obj;
                if (nativeSetRouteResult instanceof NativeSetRouteValue) {
                    DirectionsSessionRoutes directionsSessionRoutesCreateDirectionsSessionRoutes2 = Utils.INSTANCE.createDirectionsSessionRoutes(list2, (NativeSetRouteValue) nativeSetRouteResult, setRoutes2);
                    mapboxNavigation2.directionsSession.setNavigationRoutesFinished(directionsSessionRoutesCreateDirectionsSessionRoutes2);
                    List<IgnoredRoute> ignoredRoutes2 = directionsSessionRoutesCreateDirectionsSessionRoutes2.getIgnoredRoutes();
                    linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(s.e(g.v(ignoredRoutes2, 10)), 16));
                    it2 = ignoredRoutes2.iterator();
                    while (it2.hasNext()) {
                        Pair pairA2 = TuplesKt.a(((IgnoredRoute) it2.next()).getNavigationRoute().getId(), new RoutesSetError("invalid alternative"));
                        linkedHashMap.put(pairA2.h(), pairA2.i());
                    }
                    expectedCreateError2 = ExpectedFactory.createValue(new RoutesSetSuccess(linkedHashMap));
                    Intrinsics.i(expectedCreateError2, "createValue(\n           …                        )");
                } else {
                    if (nativeSetRouteResult instanceof NativeSetRouteError) {
                        throw new NoWhenBranchMatchedException();
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Routes with IDs ");
                    List<NavigationRoute> list6 = list2;
                    arrayList = new ArrayList(g.v(list6, 10));
                    it = list6.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((NavigationRoute) it.next()).getId());
                    }
                    sb3.append(arrayList);
                    sb3.append(" will be ignored as they are not valid");
                    LoggerProviderKt.logE$default(sb3.toString(), (String) null, 2, (Object) null);
                    expectedCreateError2 = ExpectedFactory.createError(new RoutesSetError(((NativeSetRouteError) nativeSetRouteResult).getError()));
                    Intrinsics.i(expectedCreateError2, "createError(\n           …                        )");
                    mapboxNavigation2.getHistoryRecordingStateHandler().lastSetRoutesFailed();
                }
                routesSetCallback = routesSetCallback2;
                expectedCreateError = expectedCreateError2;
                if (routesSetCallback != null) {
                    routesSetCallback.onRoutesSet(expectedCreateError);
                }
                Unit unit3 = Unit.f48771a;
                bVar2.c(null);
                return Unit.f48771a;
            } catch (Throwable th3) {
                bVar2 = bVar;
                th = th3;
                bVar2.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07472) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$monitorNotificationActionButton$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "notificationAction", "Lcom/mapbox/navigation/base/trip/notification/NotificationAction;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$monitorNotificationActionButton$1", f = "MapboxNavigation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C07481 extends SuspendLambda implements Function2<NotificationAction, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$monitorNotificationActionButton$1$WhenMappings */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[NotificationAction.values().length];
                iArr[NotificationAction.END_NAVIGATION.ordinal()] = 1;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C07481(Continuation<? super C07481> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07481 c07481 = MapboxNavigation.this.new C07481(continuation);
            c07481.L$0 = obj;
            return c07481;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull NotificationAction notificationAction, @Nullable Continuation<? super Unit> continuation) {
            return ((C07481) create(notificationAction, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (WhenMappings.$EnumSwitchMapping$0[((NotificationAction) this.L$0).ordinal()] == 1) {
                MapboxNavigation.this.tripSession.stop();
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$prepareNavigationForRoutesParsing$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$prepareNavigationForRoutesParsing$2", f = "MapboxNavigation.kt", i = {1}, l = {2232, 2241}, m = "invokeSuspend", n = {"preview"}, s = {"L$0"})
    static final class C07492 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C07492(Continuation<? super C07492> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxNavigation.this.new C07492(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 != 0) {
                if (i7 == 1) {
                    ResultKt.b(obj);
                } else {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.f48771a;
            }
            ResultKt.b(obj);
            if (MapboxNavigation.this.directionsSession.getRoutes().size() > 1) {
                MapboxNavigation mapboxNavigation = MapboxNavigation.this;
                this.L$0 = mapboxNavigation;
                this.label = 1;
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.b(this));
                mapboxNavigation.setNavigationRoutes(CollectionsKt___CollectionsKt.M0(mapboxNavigation.directionsSession.getRoutes(), 1), mapboxNavigation.currentLegIndex(), new RoutesSetCallback() { // from class: com.mapbox.navigation.core.MapboxNavigation$prepareNavigationForRoutesParsing$2$1$1
                    @Override // com.mapbox.navigation.core.RoutesSetCallback
                    public final void onRoutesSet(@NotNull Expected<RoutesSetError, RoutesSetSuccess> it) {
                        Intrinsics.j(it, "it");
                        safeContinuation.resumeWith(Result.b(Unit.f48771a));
                    }
                });
                Object objA = safeContinuation.a();
                if (objA == kotlin.coroutines.intrinsics.a.c()) {
                    DebugProbesKt.c(this);
                }
                if (objA == objC) {
                    return objC;
                }
            }
            RoutesPreview routesPreview = MapboxNavigation.this.getRoutesPreview();
            if (routesPreview != null && routesPreview.getRoutesList().size() > 1) {
                MapboxNavigation mapboxNavigation2 = MapboxNavigation.this;
                this.L$0 = routesPreview;
                this.L$1 = mapboxNavigation2;
                this.label = 2;
                final SafeContinuation safeContinuation2 = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.b(this));
                RoutesPreviewController.previewNavigationRoutes$default(mapboxNavigation2.routesPreviewController, kotlin.collections.e.e(routesPreview.getOriginalRoutesList().get(routesPreview.getPrimaryRouteIndex())), 0, new Function0<Unit>() { // from class: com.mapbox.navigation.core.MapboxNavigation$prepareNavigationForRoutesParsing$2$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1988invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1988invoke() {
                        safeContinuation2.resumeWith(Result.b(Unit.f48771a));
                    }
                }, 2, null);
                Object objA2 = safeContinuation2.a();
                if (objA2 == kotlin.coroutines.intrinsics.a.c()) {
                    DebugProbesKt.c(this);
                }
                if (objA2 == objC) {
                    return objC;
                }
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07492) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$recreateNavigatorInstance$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$recreateNavigatorInstance$1", f = "MapboxNavigation.kt", i = {}, l = {2141}, m = "invokeSuspend", n = {}, s = {})
    static final class C07501 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ConfigHandle $config;
        final /* synthetic */ boolean $isFallback;
        final /* synthetic */ String $tilesVersion;
        int label;
        final /* synthetic */ MapboxNavigation this$0;

        /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$recreateNavigatorInstance$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        /* synthetic */ class C01591 extends FunctionReferenceImpl implements Function0<List<? extends NavigationRoute>> {
            C01591(Object obj) {
                super(0, obj, MapboxNavigation.class, "getNavigationRoutes", "getNavigationRoutes()Ljava/util/List;", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<NavigationRoute> invoke() {
                return ((MapboxNavigation) this.receiver).getNavigationRoutes();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07501(ConfigHandle configHandle, MapboxNavigation mapboxNavigation, boolean z6, String str, Continuation<? super C07501> continuation) {
            super(2, continuation);
            this.$config = configHandle;
            this.this$0 = mapboxNavigation;
            this.$isFallback = z6;
            this.$tilesVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07501(this.$config, this.this$0, this.$isFallback, this.$tilesVersion, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            RouteLegProgress currentLegProgress;
            SetRoutesReason setRoutesReason;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                CacheHandle cacheHandleCreateCacheHandle = NavigatorLoader.INSTANCE.createCacheHandle(this.$config, this.this$0.createTilesConfig(this.$isFallback, this.$tilesVersion), this.this$0.historyRecorderHandles.getComposite());
                MapboxNativeNavigator navigator$libnavigation_core_release = this.this$0.getNavigator$libnavigation_core_release();
                ConfigHandle configHandle = this.$config;
                HistoryRecorderHandle composite = this.this$0.historyRecorderHandles.getComposite();
                String accessToken = this.this$0.getNavigationOptions().getAccessToken();
                if (accessToken == null) {
                    accessToken = "";
                }
                navigator$libnavigation_core_release.recreate(cacheHandleCreateCacheHandle, configHandle, composite, accessToken, RouterExKt.isInternalImplementation(this.this$0.moduleRouter) ? this.this$0.nativeRouter : new RouterInterfaceAdapter(this.this$0.moduleRouter, new C01591(this.this$0)));
                this.this$0.getEtcGateAPI().setExperimental$libnavigation_core_release(this.this$0.getNavigator$libnavigation_core_release().getExperimental());
                this.this$0.assignHistoryRecorders();
                List<NavigationRoute> routes = this.this$0.directionsSession.getRoutes();
                if (!routes.isEmpty()) {
                    MapboxNativeNavigator navigator$libnavigation_core_release2 = this.this$0.getNavigator$libnavigation_core_release();
                    int legIndex = 0;
                    NavigationRoute navigationRoute = routes.get(0);
                    RouteProgress routeProgress = this.this$0.tripSession.getRouteProgress();
                    if (routeProgress != null && (currentLegProgress = routeProgress.getCurrentLegProgress()) != null) {
                        legIndex = currentLegProgress.getLegIndex();
                    }
                    int i8 = legIndex;
                    List<NavigationRoute> listA0 = CollectionsKt___CollectionsKt.a0(routes, 1);
                    boolean z6 = this.$isFallback;
                    if (z6) {
                        setRoutesReason = SetRoutesReason.FALLBACK_TO_OFFLINE;
                    } else {
                        if (z6) {
                            throw new NoWhenBranchMatchedException();
                        }
                        setRoutesReason = SetRoutesReason.RESTORE_TO_ONLINE;
                    }
                    SetRoutesReason setRoutesReason2 = setRoutesReason;
                    this.label = 1;
                    if (navigator$libnavigation_core_release2.setRoutes(navigationRoute, i8, listA0, setRoutesReason2, this) == objC) {
                        return objC;
                    }
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07501) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$registerRoutesObserver$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$registerRoutesObserver$1", f = "MapboxNavigation.kt", i = {0}, l = {2268}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C07511 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RoutesObserver $routesObserver;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07511(RoutesObserver routesObserver, Continuation<? super C07511> continuation) {
            super(2, continuation);
            this.$routesObserver = routesObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxNavigation.this.new C07511(this.$routesObserver, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            MapboxNavigation mapboxNavigation;
            kotlinx.coroutines.sync.b bVar;
            RoutesObserver routesObserver;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                kotlinx.coroutines.sync.b bVar2 = MapboxNavigation.this.routeUpdateMutex;
                mapboxNavigation = MapboxNavigation.this;
                RoutesObserver routesObserver2 = this.$routesObserver;
                this.L$0 = bVar2;
                this.L$1 = mapboxNavigation;
                this.L$2 = routesObserver2;
                this.label = 1;
                if (bVar2.b(null, this) == objC) {
                    return objC;
                }
                bVar = bVar2;
                routesObserver = routesObserver2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                routesObserver = (RoutesObserver) this.L$2;
                mapboxNavigation = (MapboxNavigation) this.L$1;
                bVar = (kotlinx.coroutines.sync.b) this.L$0;
                ResultKt.b(obj);
            }
            try {
                mapboxNavigation.directionsSession.registerSetNavigationRoutesFinishedObserver(routesObserver);
                Unit unit = Unit.f48771a;
                return Unit.f48771a;
            } finally {
                bVar.c(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07511) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$resetTripSession$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$resetTripSession$1", f = "MapboxNavigation.kt", i = {}, l = {722}, m = "invokeSuspend", n = {}, s = {})
    static final class C07541 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        C07541(Continuation<? super C07541> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxNavigation.this.new C07541(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                    LoggerProviderKt.logD("Resetting trip session", MapboxNavigation.LOG_CATEGORY);
                }
                MapboxNativeNavigator navigator$libnavigation_core_release = MapboxNavigation.this.getNavigator$libnavigation_core_release();
                this.label = 1;
                if (navigator$libnavigation_core_release.resetRideSession(this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                LoggerProviderKt.logI("Trip session reset", MapboxNavigation.LOG_CATEGORY);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07541) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$resetTripSession$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$resetTripSession$3", f = "MapboxNavigation.kt", i = {}, l = {742}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripSessionResetCallback $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(TripSessionResetCallback tripSessionResetCallback, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$callback = tripSessionResetCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxNavigation.this.new AnonymousClass3(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                MapboxNativeNavigator navigator$libnavigation_core_release = MapboxNavigation.this.getNavigator$libnavigation_core_release();
                this.label = 1;
                if (navigator$libnavigation_core_release.resetRideSession(this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                LoggerProviderKt.logI("Trip session reset", MapboxNavigation.LOG_CATEGORY);
            }
            this.$callback.onTripSessionReset();
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$resetTripSessionRoutes$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation$resetTripSessionRoutes$1", f = "MapboxNavigation.kt", i = {0, 1}, l = {2268, 1169}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C07551 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C07551(Continuation<? super C07551> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxNavigation.this.new C07551(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlinx.coroutines.sync.b bVar;
            MapboxNavigation mapboxNavigation;
            kotlinx.coroutines.sync.b bVar2;
            Throwable th;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    bVar = MapboxNavigation.this.routeUpdateMutex;
                    mapboxNavigation = MapboxNavigation.this;
                    this.L$0 = bVar;
                    this.L$1 = mapboxNavigation;
                    this.label = 1;
                    if (bVar.b(null, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar2 = (kotlinx.coroutines.sync.b) this.L$0;
                        try {
                            ResultKt.b(obj);
                            Unit unit = Unit.f48771a;
                            bVar2.c(null);
                            return Unit.f48771a;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar2.c(null);
                            throw th;
                        }
                    }
                    mapboxNavigation = (MapboxNavigation) this.L$1;
                    kotlinx.coroutines.sync.b bVar3 = (kotlinx.coroutines.sync.b) this.L$0;
                    ResultKt.b(obj);
                    bVar = bVar3;
                }
                List<NavigationRoute> routes = mapboxNavigation.directionsSession.getRoutes();
                Integer num = mapboxNavigation.latestLegIndex;
                SetRoutes.NewRoutes newRoutes = new SetRoutes.NewRoutes(num == null ? mapboxNavigation.directionsSession.getInitialLegIndex() : num.intValue());
                this.L$0 = bVar;
                this.L$1 = null;
                this.label = 2;
                if (mapboxNavigation.setRoutesToTripSession(routes, newRoutes, this) == objC) {
                    return objC;
                }
                bVar2 = bVar;
                Unit unit2 = Unit.f48771a;
                bVar2.c(null);
                return Unit.f48771a;
            } catch (Throwable th3) {
                bVar2 = bVar;
                th = th3;
                bVar2.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07551) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.MapboxNavigation$setRoutesToTripSession$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.MapboxNavigation", f = "MapboxNavigation.kt", i = {0}, l = {1182}, m = "setRoutesToTripSession", n = {"this"}, s = {"L$0"})
    static final class C07561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C07561(Continuation<? super C07561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxNavigation.this.setRoutesToTripSession(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public MapboxNavigation(@NotNull NavigationOptions navigationOptions, @NotNull ThreadController threadController, @NotNull TelemetryWrapper telemetryWrapper) throws NoSuchFieldException {
        NavigationRouterV2 legacyNavigationRouterAdapter;
        Intrinsics.j(navigationOptions, "navigationOptions");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(telemetryWrapper, "telemetryWrapper");
        this.navigationOptions = navigationOptions;
        this.threadController = threadController;
        this.telemetryWrapper = telemetryWrapper;
        this.mainJobController = threadController.getMainScopeAndRootJob();
        ConnectivityHandler connectivityHandler = new ConnectivityHandler(i.b(-1, null, null, 6, null));
        this.connectivityHandler = connectivityHandler;
        this.tripNotificationInterceptorOwner = new TripNotificationInterceptorOwner();
        NavigationComponentProvider navigationComponentProvider = NavigationComponentProvider.INSTANCE;
        this.routesCacheClearer = navigationComponentProvider.createRoutesCacheClearer();
        ElectronicHorizonOptions electronicHorizonOptions = new ElectronicHorizonOptions(navigationOptions.getEHorizonOptions().getLength(), (byte) navigationOptions.getEHorizonOptions().getExpansion(), navigationOptions.getEHorizonOptions().getBranchLength(), true, navigationOptions.getEHorizonOptions().getMinTimeDeltaBetweenUpdates(), new AlertsServiceOptions(Boolean.valueOf(navigationOptions.getEHorizonOptions().getAlertServiceOptions().getCollectTunnels()), Boolean.valueOf(navigationOptions.getEHorizonOptions().getAlertServiceOptions().getCollectBridges()), Boolean.valueOf(navigationOptions.getEHorizonOptions().getAlertServiceOptions().getCollectRestrictedAreas()), Boolean.valueOf(navigationOptions.getEHorizonOptions().getAlertServiceOptions().getCollectMergingAreas())));
        this.electronicHorizonOptions = electronicHorizonOptions;
        this.routesPreviewController = navigationComponentProvider.createRoutesPreviewController(threadController.getMainScopeAndRootJob().getScope());
        this.routeUpdateMutex = kotlinx.coroutines.sync.d.b(false, 1, null);
        RoutesProgressDataProvider routesProgressDataProviderCreateRouteRefreshRequestDataProvider = navigationComponentProvider.createRouteRefreshRequestDataProvider();
        this.routesProgressDataProvider = routesProgressDataProviderCreateRouteRefreshRequestDataProvider;
        EVDynamicDataHolder eVDynamicDataHolderCreateEVDynamicDataHolder = navigationComponentProvider.createEVDynamicDataHolder();
        this.evDynamicDataHolder = eVDynamicDataHolderCreateEVDynamicDataHolder;
        com.mapbox.navigation.base.options.IncidentsOptions incidentsOptions = navigationOptions.getIncidentsOptions();
        IncidentsOptions incidentsOptions2 = (incidentsOptions.getGraph().length() <= 0 && incidentsOptions.getApiUrl().length() <= 0) ? null : new IncidentsOptions(incidentsOptions.getGraph(), incidentsOptions.getApiUrl());
        this.incidentsOptions = incidentsOptions2;
        Double dValueOf = Double.valueOf(navigationOptions.getNavigatorPredictionMillis() / 1000.0d);
        InternalUtils internalUtils = InternalUtils.INSTANCE;
        PollingConfig pollingConfig = new PollingConfig(dValueOf, Double.valueOf(internalUtils.getUNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS$libnavigation_core_release() / 1000.0d), Double.valueOf(internalUtils.getUNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS$libnavigation_core_release() / 1000.0d));
        this.pollingConfig = pollingConfig;
        NavigatorConfig navigatorConfig = new NavigatorConfig(null, electronicHorizonOptions, pollingConfig, incidentsOptions2, null, null, Boolean.valueOf(navigationOptions.getEnableSensors()));
        this.navigatorConfig = navigatorConfig;
        this.navigationVersionSwitchObservers = new LinkedHashSet();
        int i7 = 2;
        this.historyRecorder = new MapboxHistoryRecorder(navigationOptions, null, i7, 0 == true ? 1 : 0);
        this.copilotHistoryRecorder = new MapboxHistoryRecorder(navigationOptions, 0 == true ? 1 : 0, i7, 0 == true ? 1 : 0);
        BaseMapboxInitializer.INSTANCE.init(MapboxNavigationSDKInitializerImpl.class);
        if (hasInstance) {
            throw new IllegalStateException("A different MapboxNavigation instance already exists.\nMake sure to destroy it with #onDestroy before creating a new one.\nAlso see MapboxNavigationApp for instance management assistance.");
        }
        hasInstance = true;
        NavigatorLoader navigatorLoader = NavigatorLoader.INSTANCE;
        ConfigHandle configHandleCreateConfig = navigatorLoader.createConfig(navigationOptions.getDeviceProfile(), navigatorConfig);
        TilesConfig tilesConfigCreateTilesConfig = createTilesConfig(false, navigationOptions.getRoutingTilesOptions().getTilesVersion());
        NavigatorLoader.HistoryRecorderHandles historyRecorderHandlesCreateHistoryRecorderHandles = createHistoryRecorderHandles(configHandleCreateConfig);
        this.historyRecorderHandles = historyRecorderHandlesCreateHistoryRecorderHandles;
        CacheHandle cacheHandleCreateCacheHandle = navigatorLoader.createCacheHandle(configHandleCreateConfig, tilesConfigCreateTilesConfig, historyRecorderHandlesCreateHistoryRecorderHandles.getComposite());
        this.nativeRouter = navigatorLoader.createNativeRouterInterface(cacheHandleCreateCacheHandle, configHandleCreateConfig, this.historyRecorderHandles.getComposite());
        final RouteParsingManager routeParsingManagerCreateRouteParsingManager = RoutesParsingManagerKt.createRouteParsingManager(navigationOptions.getLongRoutesOptimisationOptions());
        routeParsingManagerCreateRouteParsingManager.setPrepareForParsingAction(new AnonymousClass1(this));
        MapboxModuleProvider mapboxModuleProvider = MapboxModuleProvider.INSTANCE;
        Router router = (Router) mapboxModuleProvider.createModule(MapboxModuleType.NavigationRouter, new Function1<MapboxModuleType, ModuleProviderArgument[]>() { // from class: com.mapbox.navigation.core.MapboxNavigation$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType it) {
                Intrinsics.j(it, "it");
                String accessToken = this.this$0.getNavigationOptions().getAccessToken();
                if (accessToken != null) {
                    return ModulesUtilsKt.paramsProvider(new ModuleParams.NavigationRouter(accessToken, this.this$0.nativeRouter, this.this$0.threadController, routeParsingManagerCreateRouteParsingManager));
                }
                throw new RuntimeException("You need to provide an access token in NavigationOptions in order to use the default Router.");
            }
        });
        if (router instanceof NavigationRouterV2) {
            legacyNavigationRouterAdapter = (NavigationRouterV2) router;
        } else {
            legacyNavigationRouterAdapter = router instanceof NavigationRouter ? new LegacyNavigationRouterAdapter((NavigationRouter) router) : new LegacyNavigationRouterAdapter(new LegacyRouterAdapter(router));
        }
        this.moduleRouter = legacyNavigationRouterAdapter;
        HistoryRecorderHandle composite = this.historyRecorderHandles.getComposite();
        String accessToken = navigationOptions.getAccessToken();
        this._navigator = navigationComponentProvider.createNativeNavigator(cacheHandleCreateCacheHandle, configHandleCreateConfig, composite, accessToken == null ? "" : accessToken, RouterExKt.isInternalImplementation(legacyNavigationRouterAdapter) ? null : new RouterInterfaceAdapter(legacyNavigationRouterAdapter, new AnonymousClass2(this)));
        this.etcGateAPI = new EtcGateApi(getNavigator$libnavigation_core_release().getExperimental());
        assignHistoryRecorders();
        NavigationSession navigationSessionCreateNavigationSession = navigationComponentProvider.createNavigationSession();
        this.navigationSession = navigationSessionCreateNavigationSession;
        HistoryRecordingStateHandler historyRecordingStateHandlerCreateHistoryRecordingStateHandler = navigationComponentProvider.createHistoryRecordingStateHandler();
        this.historyRecordingStateHandler = historyRecordingStateHandlerCreateHistoryRecordingStateHandler;
        this.developerMetadataAggregator = navigationComponentProvider.createDeveloperMetadataAggregator(historyRecordingStateHandlerCreateHistoryRecordingStateHandler);
        TripNotification tripNotification = (TripNotification) mapboxModuleProvider.createModule(MapboxModuleType.NavigationTripNotification, new Function1<MapboxModuleType, ModuleProviderArgument[]>() { // from class: com.mapbox.navigation.core.MapboxNavigation$notification$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType it) {
                Intrinsics.j(it, "it");
                return ModulesUtilsKt.paramsProvider(new ModuleParams.NavigationTripNotification(this.this$0.getNavigationOptions(), this.this$0.tripNotificationInterceptorOwner, this.this$0.getNavigationOptions().getDistanceFormatterOptions()));
            }
        });
        if (Intrinsics.e(tripNotification.getClass().getName(), "com.mapbox.navigation.trip.notification.internal.MapboxTripNotification")) {
            Field declaredField = tripNotification.getClass().getDeclaredField("notificationActionButtonChannel");
            declaredField.setAccessible(true);
            Unit unit = Unit.f48771a;
            this.notificationChannelField = declaredField;
        }
        TripService tripServiceCreateTripService = navigationComponentProvider.createTripService(navigationOptions.getApplicationContext(), tripNotification, threadController);
        this.tripService = tripServiceCreateTripService;
        TripSessionLocationEngine tripSessionLocationEngineCreateTripSessionLocationEngine = navigationComponentProvider.createTripSessionLocationEngine(navigationOptions);
        this.tripSessionLocationEngine = tripSessionLocationEngineCreateTripSessionLocationEngine;
        TripSession tripSessionCreateTripSession = navigationComponentProvider.createTripSession(tripServiceCreateTripService, tripSessionLocationEngineCreateTripSessionLocationEngine, getNavigator$libnavigation_core_release(), threadController);
        this.tripSession = tripSessionCreateTripSession;
        tripSessionCreateTripSession.registerRouteProgressObserver(routesProgressDataProviderCreateRouteRefreshRequestDataProvider);
        tripSessionCreateTripSession.registerStateObserver(navigationSessionCreateNavigationSession);
        tripSessionCreateTripSession.registerStateObserver(historyRecordingStateHandlerCreateHistoryRecordingStateHandler);
        DirectionsSession directionsSessionCreateDirectionsSession = navigationComponentProvider.createDirectionsSession(legacyNavigationRouterAdapter);
        this.directionsSession = directionsSessionCreateDirectionsSession;
        directionsSessionCreateDirectionsSession.registerSetNavigationRoutesFinishedObserver(navigationSessionCreateNavigationSession);
        if (this.reachabilityObserverId == null) {
            this.reachabilityObserverId = Long.valueOf(ReachabilityService.INSTANCE.addReachabilityObserver(connectivityHandler));
        }
        ArrivalProgressObserver arrivalProgressObserverCreateArrivalProgressObserver = navigationComponentProvider.createArrivalProgressObserver(tripSessionCreateTripSession);
        this.arrivalProgressObserver = arrivalProgressObserverCreateArrivalProgressObserver;
        setArrivalController$default(this, null, 1, null);
        this.billingController = navigationComponentProvider.createBillingController(navigationOptions.getAccessToken(), navigationSessionCreateNavigationSession, tripSessionCreateTripSession, arrivalProgressObserverCreateArrivalProgressObserver);
        telemetryWrapper.initialize(this, navigationOptions, obtainUserAgent());
        RouteOptionsUpdater routeOptionsUpdater = new RouteOptionsUpdater();
        this.routeAlternativesController = RouteAlternativesControllerProvider.INSTANCE.create(navigationOptions.getRouteAlternativesOptions(), getNavigator$libnavigation_core_release(), tripSessionCreateTripSession, threadController, routeParsingManagerCreateRouteParsingManager);
        RouteRefreshController routeRefreshControllerCreateRouteRefreshController = RouteRefreshControllerProvider.INSTANCE.createRouteRefreshController(d1.c(), d1.c().p(), navigationOptions.getRouteRefreshOptions(), directionsSessionCreateDirectionsSession, routesProgressDataProviderCreateRouteRefreshRequestDataProvider, eVDynamicDataHolderCreateEVDynamicDataHolder, Time.SystemClockImpl.INSTANCE);
        this.routeRefreshController = routeRefreshControllerCreateRouteRefreshController;
        routeRefreshControllerCreateRouteRefreshController.registerRouteRefreshObserver$libnavigation_core_release(new RouteRefreshObserver() { // from class: com.mapbox.navigation.core.e
            @Override // com.mapbox.navigation.core.routerefresh.RouteRefreshObserver
            public final void onRoutesRefreshed(RoutesRefresherResult routesRefresherResult) {
                MapboxNavigation.m1982_init_$lambda3(this.f45205a, routesRefresherResult);
            }
        });
        InternalRerouteController internalRerouteControllerCreateRerouteController = navigationComponentProvider.createRerouteController(directionsSessionCreateDirectionsSession, tripSessionCreateTripSession, routeOptionsUpdater, navigationOptions.getRerouteOptions(), threadController, eVDynamicDataHolderCreateEVDynamicDataHolder);
        this.defaultRerouteController = internalRerouteControllerCreateRerouteController;
        this.rerouteController = internalRerouteControllerCreateRerouteController;
        RoutesObserver routesObserverCreateInternalRoutesObserver = createInternalRoutesObserver();
        this.internalRoutesObserver = routesObserverCreateInternalRoutesObserver;
        OffRouteObserver offRouteObserverCreateInternalOffRouteObserver = createInternalOffRouteObserver();
        this.internalOffRouteObserver = offRouteObserverCreateInternalOffRouteObserver;
        FallbackVersionsObserver fallbackVersionsObserverCreateInternalFallbackVersionsObserver = createInternalFallbackVersionsObserver();
        this.internalFallbackVersionsObserver = fallbackVersionsObserverCreateInternalFallbackVersionsObserver;
        tripSessionCreateTripSession.registerOffRouteObserver(offRouteObserverCreateInternalOffRouteObserver);
        tripSessionCreateTripSession.registerFallbackVersionsObserver(fallbackVersionsObserverCreateInternalFallbackVersionsObserver);
        registerRoutesObserver(routesObserverCreateInternalRoutesObserver);
        registerRoutesObserver(routeRefreshControllerCreateRouteRefreshController);
        setUpRouteCacheClearer();
        this.roadObjectsStore = new RoadObjectsStore(getNavigator$libnavigation_core_release());
        this.graphAccessor = new GraphAccessor(getNavigator$libnavigation_core_release());
        this.tilesetDescriptorFactory = new TilesetDescriptorFactory(navigationOptions.getRoutingTilesOptions(), getNavigator$libnavigation_core_release().getCache(), null, 4, null);
        this.roadObjectMatcher = new RoadObjectMatcher(getNavigator$libnavigation_core_release());
        this.mapboxReplayer = LazyKt__LazyJVMKt.b(new Function0<MapboxReplayer>() { // from class: com.mapbox.navigation.core.MapboxNavigation$mapboxReplayer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxReplayer invoke() {
                return this.this$0.tripSessionLocationEngine.getMapboxReplayer();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    public static final void m1982_init_$lambda3(MapboxNavigation this$0, RoutesRefresherResult it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        List listE = kotlin.collections.e.e(it.getPrimaryRouteRefresherResult().getRoute());
        List<RouteRefresherResult<RouteProgressData>> alternativesRouteRefresherResults = it.getAlternativesRouteRefresherResults();
        ArrayList arrayList = new ArrayList(g.v(alternativesRouteRefresherResults, 10));
        Iterator<T> it2 = alternativesRouteRefresherResults.iterator();
        while (it2.hasNext()) {
            arrayList.add(((RouteRefresherResult) it2.next()).getRoute());
        }
        internalSetNavigationRoutes$default(this$0, CollectionsKt___CollectionsKt.A0(listE, arrayList), new SetRoutes.RefreshRoutes(it.getPrimaryRouteRefresherResult().getRouteProgressData()), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void assignHistoryRecorders() {
        this.historyRecorder.setHistoryRecorderHandle$libnavigation_core_release(this.historyRecorderHandles.getGeneral());
        this.copilotHistoryRecorder.setHistoryRecorderHandle$libnavigation_core_release(this.historyRecorderHandles.getCopilot());
    }

    private final NavigatorLoader.HistoryRecorderHandles createHistoryRecorderHandles(ConfigHandle config) {
        return NavigatorLoader.INSTANCE.createHistoryRecorderHandles(config, this.historyRecorder.fileDirectory(), this.copilotHistoryRecorder.copilotFileDirectory$libnavigation_core_release());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.mapbox.navigation.core.MapboxNavigation$createInternalFallbackVersionsObserver$1] */
    private final C07461 createInternalFallbackVersionsObserver() {
        return new FallbackVersionsObserver() { // from class: com.mapbox.navigation.core.MapboxNavigation.createInternalFallbackVersionsObserver.1
            @Override // com.mapbox.navigator.FallbackVersionsObserver
            public void onCanReturnToLatest(@NotNull String version) {
                Intrinsics.j(version, "version");
                MapboxNavigation mapboxNavigation = MapboxNavigation.this;
                mapboxNavigation.recreateNavigatorInstance(false, mapboxNavigation.getNavigationOptions().getRoutingTilesOptions().getTilesVersion());
                Set<NavigationVersionSwitchObserver> set = MapboxNavigation.this.navigationVersionSwitchObservers;
                MapboxNavigation mapboxNavigation2 = MapboxNavigation.this;
                for (NavigationVersionSwitchObserver navigationVersionSwitchObserver : set) {
                    String tilesVersion = mapboxNavigation2.getNavigationOptions().getRoutingTilesOptions().getTilesVersion();
                    if (tilesVersion.length() <= 0) {
                        tilesVersion = null;
                    }
                    navigationVersionSwitchObserver.onSwitchToTargetVersion(tilesVersion);
                }
            }

            @Override // com.mapbox.navigator.FallbackVersionsObserver
            public void onFallbackVersionsFound(@NotNull List<String> versions) {
                Intrinsics.j(versions, "versions");
                if (!(!versions.isEmpty())) {
                    LoggerProviderKt.logD("FallbackVersionsObserver.onFallbackVersionsFound called with an empty versions list, navigator can't be recreated.", MapboxNavigation.LOG_CATEGORY);
                    return;
                }
                String str = (String) CollectionsKt___CollectionsKt.r0(versions);
                MapboxNavigation.this.recreateNavigatorInstance(true, str);
                Iterator it = MapboxNavigation.this.navigationVersionSwitchObservers.iterator();
                while (it.hasNext()) {
                    ((NavigationVersionSwitchObserver) it.next()).onSwitchToFallbackVersion(str);
                }
            }
        };
    }

    private final OffRouteObserver createInternalOffRouteObserver() {
        return new OffRouteObserver() { // from class: com.mapbox.navigation.core.a
            @Override // com.mapbox.navigation.core.trip.session.OffRouteObserver
            public final void onOffRouteStateChanged(boolean z6) {
                MapboxNavigation.m1983createInternalOffRouteObserver$lambda17(this.f45194a, z6);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createInternalOffRouteObserver$lambda-17, reason: not valid java name */
    public static final void m1983createInternalOffRouteObserver$lambda17(MapboxNavigation this$0, boolean z6) {
        Intrinsics.j(this$0, "this$0");
        if (z6) {
            this$0.reroute();
            return;
        }
        InternalRerouteController internalRerouteController = this$0.rerouteController;
        if (internalRerouteController == null) {
            return;
        }
        internalRerouteController.interrupt();
    }

    private final RoutesObserver createInternalRoutesObserver() {
        return new RoutesObserver() { // from class: com.mapbox.navigation.core.b
            @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
            public final void onRoutesChanged(RoutesUpdatedResult routesUpdatedResult) {
                MapboxNavigation.m1984createInternalRoutesObserver$lambda16(this.f45202a, routesUpdatedResult);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createInternalRoutesObserver$lambda-16, reason: not valid java name */
    public static final void m1984createInternalRoutesObserver$lambda16(MapboxNavigation this$0, RoutesUpdatedResult noName_0) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        this$0.latestLegIndex = null;
        this$0.routesProgressDataProvider.onNewRoutes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TilesConfig createTilesConfig(boolean isFallback, String tilesVersion) {
        String strAbsolutePath = new RoutingTilesFiles(this.navigationOptions.getApplicationContext()).absolutePath(this.navigationOptions.getRoutingTilesOptions());
        String str = getNavigationOptions().getRoutingTilesOptions().getTilesDataset() + "/" + getNavigationOptions().getRoutingTilesOptions().getTilesProfile();
        Intrinsics.i(str, "StringBuilder().apply {\n…ile)\n        }.toString()");
        TileStore tileStore = this.navigationOptions.getRoutingTilesOptions().getTileStore();
        String string = this.navigationOptions.getRoutingTilesOptions().getTilesBaseUri().toString();
        String accessToken = this.navigationOptions.getAccessToken();
        if (accessToken == null) {
            accessToken = "";
        }
        return new TilesConfig(strAbsolutePath, tileStore, null, null, new TileEndpointConfiguration(string, str, tilesVersion, accessToken, isFallback, this.navigationOptions.getRoutingTilesOptions().getTilesVersion(), Integer.valueOf(this.navigationOptions.getRoutingTilesOptions().getMinDaysBetweenServerAndLocalTilesVersion())));
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getEtcGateAPI$annotations() {
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getExperimental$annotations() {
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getMapboxReplayer$annotations() {
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getRouteRefreshController$annotations() {
    }

    private final void internalSetNavigationRoutes(List<NavigationRoute> routes, SetRoutes setRoutesInfo, RoutesSetCallback callback) {
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            StringBuilder sb = new StringBuilder();
            sb.append("setting routes; reason: ");
            sb.append(SetRoutesExKt.mapToReason(setRoutesInfo));
            sb.append("; IDs: ");
            List<NavigationRoute> list = routes;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((NavigationRoute) it.next()).getId());
            }
            sb.append(arrayList);
            LoggerProviderKt.logD(sb.toString(), LOG_CATEGORY);
        }
        this.directionsSession.setNavigationRoutesStarted(new RoutesSetStartedParams(routes));
        if (Intrinsics.e(setRoutesInfo, SetRoutes.CleanUp.INSTANCE) || (setRoutesInfo instanceof SetRoutes.NewRoutes) || (setRoutesInfo instanceof SetRoutes.Reroute) || (setRoutesInfo instanceof SetRoutes.Reorder)) {
            InternalRerouteController internalRerouteController = this.rerouteController;
            if (internalRerouteController != null) {
                internalRerouteController.interrupt();
            }
        } else if (!(setRoutesInfo instanceof SetRoutes.RefreshRoutes)) {
            boolean z6 = setRoutesInfo instanceof SetRoutes.Alternatives;
        }
        l.d(this.threadController.getMainScopeAndRootJob().getScope(), d1.c().p(), null, new C07472(setRoutesInfo, routes, callback, null), 2, null);
    }

    static /* synthetic */ void internalSetNavigationRoutes$default(MapboxNavigation mapboxNavigation, List list, SetRoutes setRoutes, RoutesSetCallback routesSetCallback, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            routesSetCallback = null;
        }
        mapboxNavigation.internalSetNavigationRoutes(list, setRoutes, routesSetCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void monitorNotificationActionButton(v channel) {
        ThreadControllerKt.monitorChannelWithException$default(this.mainJobController.getScope(), channel, new C07481(null), null, 4, null);
    }

    private final String obtainUserAgent() {
        return "mapbox-navigation-android/2.21.0";
    }

    public static /* synthetic */ void postUserFeedback$default(MapboxNavigation mapboxNavigation, String str, String str2, String str3, String str4, String[] strArr, int i7, Object obj) {
        if ((i7 & 16) != 0) {
            strArr = new String[0];
        }
        mapboxNavigation.postUserFeedback(str, str2, str3, str4, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object prepareNavigationForRoutesParsing(Continuation<? super Unit> continuation) {
        Object objG = j.g(d1.c().p(), new C07492(null), continuation);
        return objG == kotlin.coroutines.intrinsics.a.c() ? objG : Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recreateNavigatorInstance(boolean isFallback, String tilesVersion) {
        LoggerProviderKt.logD("recreateNavigatorInstance(). isFallback = " + isFallback + ", tilesVersion = " + tilesVersion, LOG_CATEGORY);
        ConfigHandle configHandleCreateConfig = NavigatorLoader.INSTANCE.createConfig(this.navigationOptions.getDeviceProfile(), this.navigatorConfig);
        this.historyRecorderHandles = createHistoryRecorderHandles(configHandleCreateConfig);
        l.d(this.mainJobController.getScope(), null, null, new C07501(configHandleCreateConfig, this, isFallback, tilesVersion, null), 3, null);
    }

    public static /* synthetic */ void requestAlternativeRoutes$default(MapboxNavigation mapboxNavigation, NavigationRouteAlternativesRequestCallback navigationRouteAlternativesRequestCallback, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            navigationRouteAlternativesRequestCallback = null;
        }
        mapboxNavigation.requestAlternativeRoutes(navigationRouteAlternativesRequestCallback);
    }

    private final void reroute() {
        InternalRerouteController internalRerouteController = this.rerouteController;
        if (internalRerouteController == null) {
            return;
        }
        internalRerouteController.reroute(new InternalRerouteController.RoutesCallback() { // from class: com.mapbox.navigation.core.c
            @Override // com.mapbox.navigation.core.reroute.InternalRerouteController.RoutesCallback
            public final void onNewRoutes(RerouteResult rerouteResult) {
                MapboxNavigation.m1985reroute$lambda18(this.f45203a, rerouteResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reroute$lambda-18, reason: not valid java name */
    public static final void m1985reroute$lambda18(MapboxNavigation this$0, RerouteResult result) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(result, "result");
        internalSetNavigationRoutes$default(this$0, result.getRoutes(), new SetRoutes.Reroute(result.getInitialLegIndex()), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetTripSessionRoutes() {
        l.d(this.threadController.getMainScopeAndRootJob().getScope(), d1.c().p(), null, new C07551(null), 2, null);
    }

    private final void runIfNotDestroyed(Function0<? extends Object> block) {
        boolean z6 = this.isDestroyed;
        if (!z6) {
            block.invoke();
        } else if (z6) {
            throw new IllegalStateException("This instance of MapboxNavigation is destroyed.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setAdasisMessageObserver$lambda-15, reason: not valid java name */
    public static final void m1986setAdasisMessageObserver$lambda15(AdasisV2MessageObserver observer, List it) {
        Intrinsics.j(observer, "$observer");
        Intrinsics.j(it, "it");
        observer.onMessage(it);
    }

    public static /* synthetic */ void setArrivalController$default(MapboxNavigation mapboxNavigation, ArrivalController arrivalController, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            arrivalController = new AutoArrivalController();
        }
        mapboxNavigation.setArrivalController(arrivalController);
    }

    public static /* synthetic */ void setNavigationRoutes$default(MapboxNavigation mapboxNavigation, List list, int i7, RoutesSetCallback routesSetCallback, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            routesSetCallback = null;
        }
        mapboxNavigation.setNavigationRoutes(list, i7, routesSetCallback);
    }

    public static /* synthetic */ void setRerouteController$default(MapboxNavigation mapboxNavigation, NavigationRerouteController navigationRerouteController, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            navigationRerouteController = mapboxNavigation.defaultRerouteController;
        }
        mapboxNavigation.setRerouteController(navigationRerouteController);
    }

    public static /* synthetic */ void setRoutes$default(MapboxNavigation mapboxNavigation, List list, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        mapboxNavigation.setRoutes(list, i7);
    }

    public static /* synthetic */ void setRoutesPreview$default(MapboxNavigation mapboxNavigation, List list, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        mapboxNavigation.setRoutesPreview(list, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setRoutesToTripSession(List<NavigationRoute> list, SetRoutes setRoutes, Continuation<? super NativeSetRouteResult> continuation) throws Throwable {
        C07561 c07561;
        MapboxNavigation mapboxNavigation;
        if (continuation instanceof C07561) {
            c07561 = (C07561) continuation;
            int i7 = c07561.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c07561.label = i7 - Integer.MIN_VALUE;
            } else {
                c07561 = new C07561(continuation);
            }
        } else {
            c07561 = new C07561(continuation);
        }
        Object routes = c07561.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c07561.label;
        if (i8 == 0) {
            ResultKt.b(routes);
            TripSession tripSession = this.tripSession;
            c07561.L$0 = this;
            c07561.label = 1;
            routes = tripSession.setRoutes(list, setRoutes, c07561);
            if (routes == objC) {
                return objC;
            }
            mapboxNavigation = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mapboxNavigation = (MapboxNavigation) c07561.L$0;
            ResultKt.b(routes);
        }
        NativeSetRouteResult nativeSetRouteResult = (NativeSetRouteResult) routes;
        if (nativeSetRouteResult instanceof NativeSetRouteValue) {
            NativeSetRouteValue nativeSetRouteValue = (NativeSetRouteValue) nativeSetRouteResult;
            mapboxNavigation.routeAlternativesController.processAlternativesMetadata(nativeSetRouteValue.getRoutes(), nativeSetRouteValue.getNativeAlternatives());
        }
        return routes;
    }

    private final void setUpRouteCacheClearer() {
        registerRoutesObserver(this.routesCacheClearer);
        registerRoutesPreviewObserver(this.routesCacheClearer);
    }

    public static /* synthetic */ void startReplayTripSession$default(MapboxNavigation mapboxNavigation, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        mapboxNavigation.startReplayTripSession(z6);
    }

    private final void startSession(final boolean withTripService, final boolean withReplayEnabled) {
        runIfNotDestroyed(new Function0<Object>() { // from class: com.mapbox.navigation.core.MapboxNavigation.startSession.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Object invoke() throws IllegalAccessException {
                TripSessionState state = MapboxNavigation.this.tripSession.getState();
                MapboxNavigation.this.tripSession.start(withTripService, withReplayEnabled);
                if (state == TripSessionState.STOPPED) {
                    MapboxNavigation.this.resetTripSessionRoutes();
                }
                Field field = MapboxNavigation.this.notificationChannelField;
                if (field == null) {
                    return null;
                }
                MapboxNavigation mapboxNavigation = MapboxNavigation.this;
                Object obj = field.get(null);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<com.mapbox.navigation.base.trip.notification.NotificationAction>");
                }
                mapboxNavigation.monitorNotificationActionButton((v) obj);
                return Unit.f48771a;
            }
        });
    }

    public static /* synthetic */ void startTripSession$default(MapboxNavigation mapboxNavigation, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        mapboxNavigation.startTripSession(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateExternalSensorData$lambda-14, reason: not valid java name */
    public static final void m1987updateExternalSensorData$lambda14(UpdateExternalSensorDataCallback callback, boolean z6) {
        Intrinsics.j(callback, "$callback");
        callback.onResult(z6);
    }

    public final void cancelRouteRequest(long requestId) {
        this.directionsSession.cancelRouteRequest(requestId);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void changeRoutesPreviewPrimaryRoute(@NotNull NavigationRoute newPrimaryRoute) throws IllegalArgumentException {
        Intrinsics.j(newPrimaryRoute, "newPrimaryRoute");
        this.routesPreviewController.changeRoutesPreviewPrimaryRoute(newPrimaryRoute);
    }

    public final int currentLegIndex() {
        RouteLegProgress currentLegProgress;
        RouteProgress routeProgress = this.tripSession.getRouteProgress();
        Integer numValueOf = null;
        if (routeProgress != null && (currentLegProgress = routeProgress.getCurrentLegProgress()) != null) {
            numValueOf = Integer.valueOf(currentLegProgress.getLegIndex());
        }
        return numValueOf == null ? this.directionsSession.getInitialLegIndex() : numValueOf.intValue();
    }

    @Nullable
    public final AlternativeRouteMetadata getAlternativeMetadataFor(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "navigationRoute");
        return this.routeAlternativesController.getMetadataFor(navigationRoute);
    }

    @NotNull
    /* JADX INFO: renamed from: getCopilotHistoryRecorder$libnavigation_core_release, reason: from getter */
    public final MapboxHistoryRecorder getCopilotHistoryRecorder() {
        return this.copilotHistoryRecorder;
    }

    @NotNull
    public final EtcGateApi getEtcGateAPI() {
        return this.etcGateAPI;
    }

    @NotNull
    public final Experimental getExperimental() {
        return getNavigator$libnavigation_core_release().getExperimental();
    }

    @NotNull
    public final GraphAccessor getGraphAccessor() {
        return this.graphAccessor;
    }

    @NotNull
    public final MapboxHistoryRecorder getHistoryRecorder() {
        return this.historyRecorder;
    }

    @NotNull
    /* JADX INFO: renamed from: getHistoryRecordingStateHandler$libnavigation_core_release, reason: from getter */
    public final HistoryRecordingStateHandler getHistoryRecordingStateHandler() {
        return this.historyRecordingStateHandler;
    }

    @NotNull
    public final MapboxReplayer getMapboxReplayer() {
        return (MapboxReplayer) this.mapboxReplayer.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public final NavigationOptions getNavigationOptions() {
        return this.navigationOptions;
    }

    @NotNull
    public final List<NavigationRoute> getNavigationRoutes() {
        return this.directionsSession.getRoutes();
    }

    @NotNull
    public final NavigationSessionState getNavigationSessionState() {
        return this.navigationSession.getState();
    }

    @NotNull
    public final MapboxNativeNavigator getNavigator$libnavigation_core_release() {
        MapboxNativeNavigator mapboxNativeNavigator = this._navigator;
        if (mapboxNativeNavigator != null) {
            return mapboxNativeNavigator;
        }
        throw new IllegalStateException("MapboxNavigation is destroyed".toString());
    }

    @Nullable
    public final NavigationRerouteController getRerouteController() {
        return this.rerouteController;
    }

    @NotNull
    public final RoadObjectMatcher getRoadObjectMatcher() {
        return this.roadObjectMatcher;
    }

    @NotNull
    public final RoadObjectsStore getRoadObjectsStore() {
        return this.roadObjectsStore;
    }

    @NotNull
    public final RouteRefreshController getRouteRefreshController() {
        return this.routeRefreshController;
    }

    @Deprecated(message = "use #getNavigationRoutes() instead", replaceWith = @ReplaceWith(expression = "getNavigationRoutes().toDirectionsRoutes()", imports = {"com.mapbox.navigation.base.route.toDirectionsRoutes"}))
    @NotNull
    public final List<DirectionsRoute> getRoutes() {
        return NavigationRouteEx.toDirectionsRoutes(this.directionsSession.getRoutes());
    }

    @ExperimentalPreviewMapboxNavigationAPI
    @Nullable
    public final RoutesPreview getRoutesPreview() {
        return this.routesPreviewController.getRoutesPreview();
    }

    @NotNull
    public final TilesetDescriptorFactory getTilesetDescriptorFactory() {
        return this.tilesetDescriptorFactory;
    }

    @NotNull
    public final TripSessionState getTripSessionState() {
        return this.tripSession.getState();
    }

    @Nullable
    public final Integer getZLevel() {
        return this.tripSession.getZLevel();
    }

    /* JADX INFO: renamed from: isDestroyed, reason: from getter */
    public final boolean getIsDestroyed() {
        return this.isDestroyed;
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final boolean isReplayEnabled() {
        return this.tripSessionLocationEngine.getIsReplayEnabled();
    }

    public final boolean isRerouteEnabled() {
        return this.rerouteController != null;
    }

    public final boolean isRunningForegroundService() {
        return this.tripSession.isRunningWithForegroundService();
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void moveRoutesFromPreviewToNavigator() throws IllegalArgumentException {
        RoutesPreview routesPreview = getRoutesPreview();
        if (routesPreview == null) {
            throw new IllegalArgumentException("Can't move routes from preview to navigator as no previewed routes are available. Make sure you have set routes to preview and received previewed routes in RoutesPreviewObserver before moving them to navigator.".toString());
        }
        setNavigationRoutes$default(this, routesPreview.getRoutesList(), 0, null, 6, null);
        setRoutesPreview$default(this, kotlin.collections.f.k(), 0, 2, null);
    }

    public final void navigateNextRouteLeg(@NotNull LegIndexUpdatedCallback callback) {
        Intrinsics.j(callback, "callback");
        this.arrivalProgressObserver.navigateNextRouteLeg(callback);
    }

    public final void onDestroy() {
        if (this.isDestroyed) {
            return;
        }
        LoggerProviderKt.logD("onDestroy", LOG_CATEGORY);
        this.billingController.onDestroy();
        this.directionsSession.shutdown();
        this.directionsSession.unregisterAllSetNavigationRoutesFinishedObserver();
        this.tripSession.stop();
        this.tripSession.unregisterAllLocationObservers();
        this.tripSession.unregisterAllRouteProgressObservers();
        this.tripSession.unregisterAllOffRouteObservers();
        this.tripSession.unregisterAllStateObservers();
        this.tripSession.unregisterAllBannerInstructionsObservers();
        this.tripSession.unregisterAllVoiceInstructionsObservers();
        this.tripSession.unregisterAllRoadObjectsOnRouteObservers();
        this.tripSession.unregisterAllEHorizonObservers();
        this.tripSession.unregisterAllFallbackVersionsObservers();
        this.routeAlternativesController.unregisterAll();
        internalSetNavigationRoutes$default(this, kotlin.collections.f.k(), SetRoutes.CleanUp.INSTANCE, null, 4, null);
        resetTripSession();
        getNavigator$libnavigation_core_release().unregisterAllObservers();
        this.navigationVersionSwitchObservers.clear();
        this.arrivalProgressObserver.unregisterAllObservers();
        this.navigationSession.unregisterAllNavigationSessionStateObservers$libnavigation_core_release();
        this.historyRecordingStateHandler.unregisterAllStateChangeObservers();
        this.historyRecordingStateHandler.unregisterAllCopilotSessionObservers();
        this.developerMetadataAggregator.unregisterAllObservers();
        this.routeRefreshController.destroy$libnavigation_core_release();
        this.routesPreviewController.unregisterAllRoutesPreviewObservers();
        this.telemetryWrapper.destroy();
        this.threadController.cancelAllNonUICoroutines();
        this.threadController.cancelAllUICoroutines();
        Long l6 = this.reachabilityObserverId;
        if (l6 != null) {
            ReachabilityService.INSTANCE.removeReachabilityObserver(l6.longValue());
            this.reachabilityObserverId = null;
        }
        resetAdasisMessageObserver();
        this._navigator = null;
        this.isDestroyed = true;
        hasInstance = false;
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void onEVDataUpdated(@NotNull Map<String, String> data) {
        Intrinsics.j(data, "data");
        this.evDynamicDataHolder.updateData(data);
        this.routeAlternativesController.onEVDataUpdated(new HashMap(this.evDynamicDataHolder.currentData(t.i())));
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void postCustomEvent$libnavigation_core_release(@NotNull String payload, @CustomEvent.Type @NotNull String customEventType, @NotNull String customEventVersion) {
        Intrinsics.j(payload, "payload");
        Intrinsics.j(customEventType, "customEventType");
        Intrinsics.j(customEventVersion, "customEventVersion");
        this.telemetryWrapper.postCustomEvent(payload, customEventType, customEventVersion);
    }

    @JvmOverloads
    public final void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot) {
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        postUserFeedback$default(this, feedbackType, description, feedbackSource, screenshot, null, 16, null);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void postUserFeedback$libnavigation_core_release(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @Nullable String[] feedbackSubType, @Nullable FeedbackMetadata feedbackMetadata, @Nullable UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        this.telemetryWrapper.postUserFeedback(feedbackType, description, feedbackSource, screenshot, feedbackSubType, feedbackMetadata, userFeedbackCallback);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    @NotNull
    public final FeedbackMetadataWrapper provideFeedbackMetadataWrapper() {
        FeedbackMetadataWrapper feedbackMetadataWrapperProvideFeedbackMetadataWrapper = this.telemetryWrapper.provideFeedbackMetadataWrapper();
        if (feedbackMetadataWrapperProvideFeedbackMetadataWrapper != null) {
            return feedbackMetadataWrapperProvideFeedbackMetadataWrapper;
        }
        throw new IllegalStateException("To get FeedbackMetadataWrapper Telemetry must be enabled");
    }

    public final void registerArrivalObserver(@NotNull ArrivalObserver arrivalObserver) {
        Intrinsics.j(arrivalObserver, "arrivalObserver");
        this.arrivalProgressObserver.registerObserver(arrivalObserver);
    }

    public final void registerBannerInstructionsObserver(@NotNull BannerInstructionsObserver bannerInstructionsObserver) {
        Intrinsics.j(bannerInstructionsObserver, "bannerInstructionsObserver");
        this.tripSession.registerBannerInstructionsObserver(bannerInstructionsObserver);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void registerDeveloperMetadataObserver(@NotNull DeveloperMetadataObserver developerMetadataObserver) {
        Intrinsics.j(developerMetadataObserver, "developerMetadataObserver");
        this.developerMetadataAggregator.registerObserver(developerMetadataObserver);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void registerEHorizonObserver(@NotNull EHorizonObserver eHorizonObserver) {
        Intrinsics.j(eHorizonObserver, "eHorizonObserver");
        this.tripSession.registerEHorizonObserver(eHorizonObserver);
    }

    public final void registerLocationObserver(@NotNull LocationObserver locationObserver) {
        Intrinsics.j(locationObserver, "locationObserver");
        this.tripSession.registerLocationObserver(locationObserver);
    }

    public final void registerNavigationSessionStateObserver(@NotNull NavigationSessionStateObserver navigationSessionStateObserver) {
        Intrinsics.j(navigationSessionStateObserver, "navigationSessionStateObserver");
        this.navigationSession.registerNavigationSessionStateObserver$libnavigation_core_release(navigationSessionStateObserver);
    }

    public final void registerNavigationVersionSwitchObserver(@NotNull NavigationVersionSwitchObserver observer) {
        Intrinsics.j(observer, "observer");
        this.navigationVersionSwitchObservers.add(observer);
    }

    public final void registerOffRouteObserver(@NotNull OffRouteObserver offRouteObserver) {
        Intrinsics.j(offRouteObserver, "offRouteObserver");
        this.tripSession.registerOffRouteObserver(offRouteObserver);
    }

    public final void registerOnRoutesSetStartedObserver$libnavigation_core_release(@NotNull SetNavigationRoutesStartedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.directionsSession.registerSetNavigationRoutesStartedObserver(observer);
    }

    public final void registerRoadObjectsOnRouteObserver(@NotNull RoadObjectsOnRouteObserver roadObjectsOnRouteObserver) {
        Intrinsics.j(roadObjectsOnRouteObserver, "roadObjectsOnRouteObserver");
        this.tripSession.registerRoadObjectsOnRouteObserver(roadObjectsOnRouteObserver);
    }

    public final void registerRouteAlternativesObserver(@NotNull RouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        this.routeAlternativesController.register(routeAlternativesObserver);
    }

    public final void registerRouteProgressObserver(@NotNull RouteProgressObserver routeProgressObserver) {
        Intrinsics.j(routeProgressObserver, "routeProgressObserver");
        this.tripSession.registerRouteProgressObserver(routeProgressObserver);
    }

    public final void registerRoutesInvalidatedObserver(@NotNull RoutesInvalidatedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.routeRefreshController.registerRoutesInvalidatedObserver$libnavigation_core_release(observer);
    }

    public final void registerRoutesObserver(@NotNull RoutesObserver routesObserver) {
        Intrinsics.j(routesObserver, "routesObserver");
        l.d(this.threadController.getMainScopeAndRootJob().getScope(), d1.c().p(), null, new C07511(routesObserver, null), 2, null);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void registerRoutesPreviewObserver(@NotNull RoutesPreviewObserver observer) {
        Intrinsics.j(observer, "observer");
        this.routesPreviewController.registerRoutesPreviewObserver(observer);
    }

    public final void registerTripSessionStateObserver(@NotNull TripSessionStateObserver tripSessionStateObserver) {
        Intrinsics.j(tripSessionStateObserver, "tripSessionStateObserver");
        this.tripSession.registerStateObserver(tripSessionStateObserver);
    }

    public final void registerVoiceInstructionsObserver(@NotNull VoiceInstructionsObserver voiceInstructionsObserver) {
        Intrinsics.j(voiceInstructionsObserver, "voiceInstructionsObserver");
        this.tripSession.registerVoiceInstructionsObserver(voiceInstructionsObserver);
    }

    public final void requestAlternativeRoutes() {
        this.routeAlternativesController.triggerAlternativeRequest(null);
    }

    public final void requestRoadGraphDataUpdate(@NotNull RoadGraphDataUpdateCallback callback) {
        Intrinsics.j(callback, "callback");
        CacheHandleWrapper.INSTANCE.requestRoadGraphDataUpdate(getNavigator$libnavigation_core_release().getCache(), callback);
    }

    @Deprecated(message = "use #requestRoutes(RouteOptions, NavigationRouterCallback) instead")
    public final long requestRoutes(@NotNull RouteOptions routeOptions, @NotNull final RouterCallback routesRequestCallback) {
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(routesRequestCallback, "routesRequestCallback");
        return requestRoutes(routeOptions, new NavigationRouterCallback() { // from class: com.mapbox.navigation.core.MapboxNavigation.requestRoutes.1
            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onCanceled(@NotNull RouteOptions routeOptions2, @NotNull RouterOrigin routerOrigin) {
                Intrinsics.j(routeOptions2, "routeOptions");
                Intrinsics.j(routerOrigin, "routerOrigin");
                routesRequestCallback.onCanceled(routeOptions2, routerOrigin);
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onFailure(@NotNull List<RouterFailure> reasons, @NotNull RouteOptions routeOptions2) {
                Intrinsics.j(reasons, "reasons");
                Intrinsics.j(routeOptions2, "routeOptions");
                routesRequestCallback.onFailure(reasons, routeOptions2);
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onRoutesReady(@NotNull List<NavigationRoute> routes, @NotNull RouterOrigin routerOrigin) {
                Intrinsics.j(routes, "routes");
                Intrinsics.j(routerOrigin, "routerOrigin");
                routesRequestCallback.onRoutesReady(NavigationRouteEx.toDirectionsRoutes(routes), routerOrigin);
            }
        });
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void resetAdasisMessageObserver() {
        getNavigator$libnavigation_core_release().resetAdasisMessageCallback();
    }

    @Deprecated(message = "use the overload with the callback instead")
    public final void resetTripSession() {
        k.b(null, new C07541(null), 1, null);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void setAdasisMessageObserver(@NotNull AdasisConfig adasisConfig, @NotNull final AdasisV2MessageObserver observer) {
        Intrinsics.j(adasisConfig, "adasisConfig");
        Intrinsics.j(observer, "observer");
        getNavigator$libnavigation_core_release().setAdasisMessageCallback(new ADASISv2MessageCallback() { // from class: com.mapbox.navigation.core.f
            @Override // com.mapbox.navigator.ADASISv2MessageCallback
            public final void run(List list) {
                MapboxNavigation.m1986setAdasisMessageObserver$lambda15(observer, list);
            }
        }, adasisConfig.toNativeAdasisConfig$libnavigation_core_release());
    }

    @JvmOverloads
    public final void setArrivalController() {
        setArrivalController$default(this, null, 1, null);
    }

    @JvmOverloads
    public final void setNavigationRoutes(@NotNull List<NavigationRoute> routes) {
        Intrinsics.j(routes, "routes");
        setNavigationRoutes$default(this, routes, 0, null, 6, null);
    }

    @Deprecated(message = "Custom rerouting logic is deprecated. Use setRerouteEnabled to enable/disable reroutes.")
    @JvmOverloads
    public final void setRerouteController() {
        setRerouteController$default(this, null, 1, null);
    }

    public final void setRerouteEnabled(boolean enabled) {
        if (!enabled) {
            setRerouteController((NavigationRerouteController) null);
        } else if (this.rerouteController == null) {
            setRerouteController((NavigationRerouteController) this.defaultRerouteController);
        }
    }

    public final void setRerouteOptionsAdapter(@Nullable RerouteOptionsAdapter rerouteOptionsAdapter) {
        InternalRerouteController internalRerouteController = this.rerouteController;
        MapboxRerouteController mapboxRerouteController = internalRerouteController instanceof MapboxRerouteController ? (MapboxRerouteController) internalRerouteController : null;
        if (mapboxRerouteController == null) {
            return;
        }
        mapboxRerouteController.setRerouteOptionsAdapter$libnavigation_core_release(rerouteOptionsAdapter);
    }

    @Deprecated(message = "use #setNavigationRoutes(List<NavigationRoute>) instead", replaceWith = @ReplaceWith(expression = "setNavigationRoutes(routes.toNavigationRoutes(), initialLegIndex)", imports = {"com.mapbox.navigation.base.route.toNavigationRoutes"}))
    @JvmOverloads
    public final void setRoutes(@NotNull List<? extends DirectionsRoute> routes) {
        Intrinsics.j(routes, "routes");
        setRoutes$default(this, routes, 0, 2, null);
    }

    @JvmOverloads
    @ExperimentalPreviewMapboxNavigationAPI
    public final void setRoutesPreview(@NotNull List<NavigationRoute> routes) {
        Intrinsics.j(routes, "routes");
        setRoutesPreview$default(this, routes, 0, 2, null);
    }

    public final void setTripNotificationInterceptor(@Nullable TripNotificationInterceptor interceptor) {
        this.tripNotificationInterceptorOwner.setInterceptor(interceptor);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void startReplayTripSession(boolean withForegroundService) {
        startSession(withForegroundService, true);
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @JvmOverloads
    public final void startTripSession() {
        startTripSession$default(this, false, 1, null);
    }

    public final void stopTripSession() {
        runIfNotDestroyed(new Function0<Unit>() { // from class: com.mapbox.navigation.core.MapboxNavigation.stopTripSession.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1989invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1989invoke() {
                RouteLegProgress currentLegProgress;
                MapboxNavigation mapboxNavigation = MapboxNavigation.this;
                RouteProgress routeProgress = mapboxNavigation.tripSession.getRouteProgress();
                Integer numValueOf = null;
                if (routeProgress != null && (currentLegProgress = routeProgress.getCurrentLegProgress()) != null) {
                    numValueOf = Integer.valueOf(currentLegProgress.getLegIndex());
                }
                mapboxNavigation.latestLegIndex = numValueOf;
                MapboxNavigation.this.tripSession.stop();
            }
        });
    }

    public final void unregisterArrivalObserver(@NotNull ArrivalObserver arrivalObserver) {
        Intrinsics.j(arrivalObserver, "arrivalObserver");
        this.arrivalProgressObserver.unregisterObserver(arrivalObserver);
    }

    public final void unregisterBannerInstructionsObserver(@NotNull BannerInstructionsObserver bannerInstructionsObserver) {
        Intrinsics.j(bannerInstructionsObserver, "bannerInstructionsObserver");
        this.tripSession.unregisterBannerInstructionsObserver(bannerInstructionsObserver);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void unregisterDeveloperMetadataObserver(@NotNull DeveloperMetadataObserver developerMetadataObserver) {
        Intrinsics.j(developerMetadataObserver, "developerMetadataObserver");
        this.developerMetadataAggregator.unregisterObserver(developerMetadataObserver);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void unregisterEHorizonObserver(@NotNull EHorizonObserver eHorizonObserver) {
        Intrinsics.j(eHorizonObserver, "eHorizonObserver");
        this.tripSession.unregisterEHorizonObserver(eHorizonObserver);
    }

    public final void unregisterLocationObserver(@NotNull LocationObserver locationObserver) {
        Intrinsics.j(locationObserver, "locationObserver");
        this.tripSession.unregisterLocationObserver(locationObserver);
    }

    public final void unregisterNavigationSessionStateObserver(@NotNull NavigationSessionStateObserver navigationSessionStateObserver) {
        Intrinsics.j(navigationSessionStateObserver, "navigationSessionStateObserver");
        this.navigationSession.unregisterNavigationSessionStateObserver$libnavigation_core_release(navigationSessionStateObserver);
    }

    public final void unregisterNavigationVersionSwitchObserver(@NotNull NavigationVersionSwitchObserver observer) {
        Intrinsics.j(observer, "observer");
        this.navigationVersionSwitchObservers.remove(observer);
    }

    public final void unregisterOffRouteObserver(@NotNull OffRouteObserver offRouteObserver) {
        Intrinsics.j(offRouteObserver, "offRouteObserver");
        this.tripSession.unregisterOffRouteObserver(offRouteObserver);
    }

    public final void unregisterOnRoutesSetStartedObserver$libnavigation_core_release(@NotNull SetNavigationRoutesStartedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.directionsSession.unregisterSetNavigationRoutesStartedObserver(observer);
    }

    public final void unregisterRoadObjectsOnRouteObserver(@NotNull RoadObjectsOnRouteObserver roadObjectsOnRouteObserver) {
        Intrinsics.j(roadObjectsOnRouteObserver, "roadObjectsOnRouteObserver");
        this.tripSession.unregisterRoadObjectsOnRouteObserver(roadObjectsOnRouteObserver);
    }

    public final void unregisterRouteAlternativesObserver(@NotNull RouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        this.routeAlternativesController.unregister(routeAlternativesObserver);
    }

    public final void unregisterRouteProgressObserver(@NotNull RouteProgressObserver routeProgressObserver) {
        Intrinsics.j(routeProgressObserver, "routeProgressObserver");
        this.tripSession.unregisterRouteProgressObserver(routeProgressObserver);
    }

    public final void unregisterRoutesInvalidatedObserver(@NotNull RoutesInvalidatedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.routeRefreshController.unregisterRoutesInvalidatedObserver$libnavigation_core_release(observer);
    }

    public final void unregisterRoutesObserver(@NotNull RoutesObserver routesObserver) {
        Intrinsics.j(routesObserver, "routesObserver");
        this.directionsSession.unregisterSetNavigationRoutesFinishedObserver(routesObserver);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void unregisterRoutesPreviewObserver(@NotNull RoutesPreviewObserver observer) {
        Intrinsics.j(observer, "observer");
        this.routesPreviewController.unregisterRoutesPreviewObserver(observer);
    }

    public final void unregisterTripSessionStateObserver(@NotNull TripSessionStateObserver tripSessionStateObserver) {
        Intrinsics.j(tripSessionStateObserver, "tripSessionStateObserver");
        this.tripSession.unregisterStateObserver(tripSessionStateObserver);
    }

    public final void unregisterVoiceInstructionsObserver(@NotNull VoiceInstructionsObserver voiceInstructionsObserver) {
        Intrinsics.j(voiceInstructionsObserver, "voiceInstructionsObserver");
        this.tripSession.unregisterVoiceInstructionsObserver(voiceInstructionsObserver);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void updateExternalSensorData(@NotNull SensorData data, @NotNull final UpdateExternalSensorDataCallback callback) {
        Intrinsics.j(data, "data");
        Intrinsics.j(callback, "callback");
        getNavigator$libnavigation_core_release().updateExternalSensorData(data.toNativeSensorData$libnavigation_core_release(), new com.mapbox.navigator.UpdateExternalSensorDataCallback() { // from class: com.mapbox.navigation.core.d
            @Override // com.mapbox.navigator.UpdateExternalSensorDataCallback
            public final void run(boolean z6) {
                MapboxNavigation.m1987updateExternalSensorData$lambda14(callback, z6);
            }
        });
    }

    @NotNull
    public final List<AlternativeRouteMetadata> getAlternativeMetadataFor(@NotNull List<NavigationRoute> navigationRoutes) {
        Intrinsics.j(navigationRoutes, "navigationRoutes");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = navigationRoutes.iterator();
        while (it.hasNext()) {
            AlternativeRouteMetadata alternativeMetadataFor = getAlternativeMetadataFor((NavigationRoute) it.next());
            if (alternativeMetadataFor != null) {
                arrayList.add(alternativeMetadataFor);
            }
        }
        return arrayList;
    }

    @JvmOverloads
    @ExperimentalPreviewMapboxNavigationAPI
    public final void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @NotNull FeedbackMetadata feedbackMetadata) {
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        Intrinsics.j(feedbackMetadata, "feedbackMetadata");
        postUserFeedback$default(this, feedbackType, description, feedbackSource, screenshot, null, feedbackMetadata, 16, null);
    }

    public final void registerRouteAlternativesObserver(@NotNull NavigationRouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        this.routeAlternativesController.register(routeAlternativesObserver);
    }

    public final void requestAlternativeRoutes(@Nullable NavigationRouteAlternativesRequestCallback callback) {
        this.routeAlternativesController.triggerAlternativeRequest(callback);
    }

    public final void resetTripSession(@NotNull TripSessionResetCallback callback) {
        Intrinsics.j(callback, "callback");
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD("Resetting trip session", LOG_CATEGORY);
        }
        l.d(this.mainJobController.getScope(), d1.c().p(), null, new AnonymousClass3(callback, null), 2, null);
    }

    @JvmOverloads
    public final void setArrivalController(@Nullable ArrivalController arrivalController) {
        if (arrivalController == null) {
            this.tripSession.unregisterRouteProgressObserver(this.arrivalProgressObserver);
        } else {
            this.arrivalProgressObserver.attach(arrivalController);
            this.tripSession.registerRouteProgressObserver(this.arrivalProgressObserver);
        }
    }

    @JvmOverloads
    public final void setNavigationRoutes(@NotNull List<NavigationRoute> routes, int i7) {
        Intrinsics.j(routes, "routes");
        setNavigationRoutes$default(this, routes, i7, null, 4, null);
    }

    @Deprecated(message = "Custom rerouting logic is deprecated. Use setRerouteEnabled to enable/disable reroutes")
    public final void setRerouteController(@Nullable RerouteController rerouteController) {
        setRerouteController((NavigationRerouteController) (rerouteController == null ? null : new LegacyRerouteControllerAdapter(rerouteController)));
    }

    @Deprecated(message = "use #setNavigationRoutes(List<NavigationRoute>) instead", replaceWith = @ReplaceWith(expression = "setNavigationRoutes(routes.toNavigationRoutes(), initialLegIndex)", imports = {"com.mapbox.navigation.base.route.toNavigationRoutes"}))
    @JvmOverloads
    public final void setRoutes(@NotNull List<? extends DirectionsRoute> routes, int initialLegIndex) {
        Intrinsics.j(routes, "routes");
        setNavigationRoutes$default(this, NavigationRouteEx.toNavigationRoutes(routes), initialLegIndex, null, 4, null);
    }

    @JvmOverloads
    @ExperimentalPreviewMapboxNavigationAPI
    public final void setRoutesPreview(@NotNull List<NavigationRoute> routes, int primaryRouteIndex) {
        Intrinsics.j(routes, "routes");
        RoutesPreviewController.previewNavigationRoutes$default(this.routesPreviewController, routes, primaryRouteIndex, null, 4, null);
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @JvmOverloads
    public final void startTripSession(boolean withForegroundService) {
        startSession(withForegroundService, false);
    }

    public final void unregisterRouteAlternativesObserver(@NotNull NavigationRouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        this.routeAlternativesController.unregister(routeAlternativesObserver);
    }

    public static /* synthetic */ void postUserFeedback$default(MapboxNavigation mapboxNavigation, String str, String str2, String str3, String str4, String[] strArr, FeedbackMetadata feedbackMetadata, int i7, Object obj) {
        if ((i7 & 16) != 0) {
            strArr = new String[0];
        }
        mapboxNavigation.postUserFeedback(str, str2, str3, str4, strArr, feedbackMetadata);
    }

    @JvmOverloads
    public final void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @Nullable String[] feedbackSubType) {
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        postUserFeedback$libnavigation_core_release(feedbackType, description, feedbackSource, screenshot, feedbackSubType, null, null);
    }

    public final void requestAlternativeRoutes(@NotNull final RouteAlternativesRequestCallback callback) {
        Intrinsics.j(callback, "callback");
        this.routeAlternativesController.triggerAlternativeRequest(new NavigationRouteAlternativesRequestCallback() { // from class: com.mapbox.navigation.core.MapboxNavigation.requestAlternativeRoutes.1
            @Override // com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesRequestCallback
            public void onRouteAlternativeRequestFinished(@NotNull RouteProgress routeProgress, @NotNull List<NavigationRoute> alternatives, @NotNull RouterOrigin routerOrigin) {
                Intrinsics.j(routeProgress, "routeProgress");
                Intrinsics.j(alternatives, "alternatives");
                Intrinsics.j(routerOrigin, "routerOrigin");
                callback.onRouteAlternativeRequestFinished(routeProgress, NavigationRouteEx.toDirectionsRoutes(alternatives), routerOrigin);
            }

            @Override // com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesRequestCallback
            public void onRouteAlternativesRequestError(@NotNull RouteAlternativesError error) {
                Intrinsics.j(error, "error");
                callback.onRouteAlternativesAborted(error.getMessage());
            }
        });
    }

    public final long requestRoutes(@NotNull RouteOptions routeOptions, @NotNull NavigationRouterCallback callback) {
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(callback, "callback");
        return this.directionsSession.requestRoutes(routeOptions, callback);
    }

    @JvmOverloads
    public final void setNavigationRoutes(@NotNull List<NavigationRoute> routes, int initialLegIndex, @Nullable RoutesSetCallback callback) {
        SetRoutes newRoutes;
        SetRoutes setRoutes;
        Intrinsics.j(routes, "routes");
        if (!routes.isEmpty()) {
            this.billingController.onExternalRouteSet((NavigationRoute) CollectionsKt___CollectionsKt.g0(routes), initialLegIndex);
        }
        if (routes.isEmpty()) {
            setRoutes = SetRoutes.CleanUp.INSTANCE;
        } else {
            if (Intrinsics.e(CollectionsKt___CollectionsKt.g0(routes), CollectionsKt___CollectionsKt.i0(this.directionsSession.getRoutes()))) {
                newRoutes = new SetRoutes.Alternatives(initialLegIndex);
            } else {
                List<NavigationRoute> routes2 = this.directionsSession.getRoutes();
                ArrayList arrayList = new ArrayList(g.v(routes2, 10));
                Iterator<T> it = routes2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((NavigationRoute) it.next()).getId());
                }
                if (arrayList.contains(((NavigationRoute) CollectionsKt___CollectionsKt.g0(routes)).getId())) {
                    newRoutes = new SetRoutes.Reorder(initialLegIndex);
                } else {
                    newRoutes = new SetRoutes.NewRoutes(initialLegIndex);
                }
            }
            setRoutes = newRoutes;
        }
        internalSetNavigationRoutes(routes, setRoutes, callback);
    }

    @JvmOverloads
    @ExperimentalPreviewMapboxNavigationAPI
    public final void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @Nullable String[] feedbackSubType, @NotNull FeedbackMetadata feedbackMetadata) {
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        Intrinsics.j(feedbackMetadata, "feedbackMetadata");
        postUserFeedback$libnavigation_core_release(feedbackType, description, feedbackSource, screenshot, feedbackSubType, feedbackMetadata, null);
    }

    @Deprecated(message = "Custom rerouting logic is deprecated. Use setRerouteEnabled to enable/disable reroutes.")
    @JvmOverloads
    public final void setRerouteController(@Nullable NavigationRerouteController rerouteController) {
        InternalRerouteController internalRerouteControllerAdapter;
        InternalRerouteController internalRerouteController = this.rerouteController;
        if (rerouteController instanceof InternalRerouteController) {
            internalRerouteControllerAdapter = (InternalRerouteController) rerouteController;
        } else {
            internalRerouteControllerAdapter = rerouteController == null ? null : new InternalRerouteControllerAdapter(rerouteController);
        }
        this.rerouteController = internalRerouteControllerAdapter;
        if (Intrinsics.e(internalRerouteController != null ? internalRerouteController.getState() : null, RerouteState.FetchingRoute.INSTANCE)) {
            internalRerouteController.interrupt();
            reroute();
        }
    }

    public /* synthetic */ MapboxNavigation(NavigationOptions navigationOptions, ThreadController threadController, TelemetryWrapper telemetryWrapper, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationOptions, threadController, (i7 & 4) != 0 ? new TelemetryWrapper() : telemetryWrapper);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxNavigation(@NotNull NavigationOptions navigationOptions) {
        this(navigationOptions, new ThreadController(), new TelemetryWrapper());
        Intrinsics.j(navigationOptions, "navigationOptions");
    }
}
