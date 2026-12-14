package com.mapbox.navigation.core.telemetry;

import android.app.Application;
import android.content.Context;
import android.location.Location;
import androidx.core.app.NotificationCompat;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.common.TelemetrySystemUtils;
import com.mapbox.common.TurnstileEvent;
import com.mapbox.common.UserSKUIdentifier;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.metrics.MetricEvent;
import com.mapbox.navigation.base.metrics.MetricsReporter;
import com.mapbox.navigation.base.options.EventsAppMetadata;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.arrival.ArrivalObserver;
import com.mapbox.navigation.core.directions.session.RoutesExtra;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.internal.telemetry.TelemetryExKt;
import com.mapbox.navigation.core.internal.telemetry.UserFeedback;
import com.mapbox.navigation.core.internal.telemetry.UserFeedbackCallback;
import com.mapbox.navigation.core.telemetry.events.AppMetadata;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadata;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadataWrapper;
import com.mapbox.navigation.core.telemetry.events.FreeDriveEventType;
import com.mapbox.navigation.core.telemetry.events.MetricsDirectionsRoute;
import com.mapbox.navigation.core.telemetry.events.MetricsRouteProgress;
import com.mapbox.navigation.core.telemetry.events.NavigationAppUserTurnstileEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationArriveEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationCancelEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationCustomEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationDepartEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationFeedbackEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationFreeDriveEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationRerouteEvent;
import com.mapbox.navigation.core.telemetry.events.NavigationStepData;
import com.mapbox.navigation.core.telemetry.events.PhoneState;
import com.mapbox.navigation.core.trip.session.NavigationSessionState;
import com.mapbox.navigation.core.trip.session.NavigationSessionStateObserver;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import com.mapbox.navigation.metrics.MapboxMetricsReporter;
import com.mapbox.navigation.utils.internal.ConversionUtilsKt;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.Time;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0091\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0011\bÀ\u0002\u0018\u00002\u00020\u0001:\u0004\u008c\u0001\u008d\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u00107\u001a\u0004\u0018\u000108H\u0002J>\u00109\u001a\u00020(2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020>2\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020(\u0018\u00010@H\u0002J\u0018\u0010B\u001a\u00020(2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0002Jk\u0010G\u001a\u00020(2\u0006\u0010H\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\b\b\u0001\u0010J\u001a\u00020\u00062\b\u0010K\u001a\u0004\u0018\u00010\u00062\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010O2\b\u0010P\u001a\u0004\u0018\u0001062\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020(\u0018\u00010@H\u0003¢\u0006\u0002\u0010QJ\u0010\u0010R\u001a\u00020(2\u0006\u0010S\u001a\u00020TH\u0016J\u001a\u0010U\u001a\u0004\u0018\u00010D2\u0006\u0010V\u001a\u0002012\u0006\u0010W\u001a\u000201H\u0002J\n\u0010X\u001a\u0004\u0018\u00010FH\u0002J\b\u0010Y\u001a\u00020(H\u0002J\u0010\u0010Z\u001a\u00020(2\u0006\u0010[\u001a\u00020\\H\u0002J\b\u0010]\u001a\u00020(H\u0002J(\u0010^\u001a\u00020(2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u00062\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020(0@H\u0002J(\u0010a\u001a\u00020(2\u0006\u0010S\u001a\u00020T2\u0006\u0010b\u001a\u00020#2\u0006\u0010c\u001a\u00020!2\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010d\u001a\u00020(2\u0006\u0010e\u001a\u00020\u0006H\u0002J \u0010f\u001a\u00020(2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0016J\b\u0010g\u001a\u00020(H\u0002JU\u0010h\u001a\u00020(2\u0006\u0010H\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\b\b\u0001\u0010J\u001a\u00020\u00062\b\u0010K\u001a\u0004\u0018\u00010\u00062\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010O2\b\u0010i\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0002\u0010jJ\b\u0010k\u001a\u00020(H\u0002J\b\u0010l\u001a\u00020(H\u0002J\b\u0010m\u001a\u00020nH\u0017J\u0010\u0010o\u001a\u00020(2\u0006\u0010S\u001a\u00020TH\u0002J\u000e\u0010p\u001a\u00020(2\u0006\u0010i\u001a\u000206J\b\u0010q\u001a\u00020(H\u0002J\b\u0010r\u001a\u00020(H\u0002J\b\u0010s\u001a\u00020(H\u0002J\b\u0010t\u001a\u00020(H\u0002J\u0010\u0010u\u001a\u00020(2\u0006\u0010v\u001a\u00020wH\u0002J\u0010\u0010x\u001a\u00020(2\u0006\u0010y\u001a\u00020wH\u0002J\u000e\u0010z\u001a\u00020(2\u0006\u0010{\u001a\u00020\nJ\b\u0010|\u001a\u00020(H\u0002J\b\u0010}\u001a\u00020(H\u0002J\u0010\u0010~\u001a\u00020(2\u0006\u0010C\u001a\u00020DH\u0002J\u000e\u0010\u007f\u001a\u00020(2\u0006\u0010i\u001a\u000206J\u000e\u0010\u0080\u0001\u001a\u00020\u0006*\u00030\u0081\u0001H\u0002J2\u0010\u0082\u0001\u001a\u00020(*\u00030\u0083\u00012\u0006\u0010C\u001a\u00020D2\u0007\u0010\u0084\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\u00062\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0002J\u0018\u0010\u0088\u0001\u001a\u00020(*\u00030\u0089\u00012\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J\u0010\u0010\u008a\u0001\u001a\u00020\u0004*\u0005\u0018\u00010\u008b\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u0014j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020605X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008e\u0001"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry;", "Lcom/mapbox/navigation/core/telemetry/SdkTelemetry;", "()V", "EVENT_VERSION", "", "LOG_CATEGORY", "", "MOCK_PROVIDER", "ONE_SECOND", EasyDriveProp.VALUE, "Landroid/app/Application;", "appInstance", "setAppInstance", "(Landroid/app/Application;)V", "applicationContext", "Landroid/content/Context;", "arrivalObserver", "com/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$arrivalObserver$1", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$arrivalObserver$1;", "feedbackEventCacheMap", "Ljava/util/LinkedHashMap;", "Lcom/mapbox/navigation/core/telemetry/events/NavigationFeedbackEvent;", "Lkotlin/collections/LinkedHashMap;", "isTelemetryOnPause", "", "()Z", "isTelemetryRunning", "lifecycleMonitor", "Lcom/mapbox/navigation/core/telemetry/ApplicationLifecycleMonitor;", "locationEngineNameExternal", "locationsCollector", "Lcom/mapbox/navigation/core/telemetry/LocationsCollector;", "metricsReporter", "Lcom/mapbox/navigation/base/metrics/MetricsReporter;", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "navigationSessionStateObserver", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionStateObserver;", "onRouteDataChanged", "Lkotlin/Function0;", "", "routeData", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$RouteData;", "routeProgressObserver", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "routesObserver", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "sdkIdentifier", "sessionState", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "telemetryState", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState;", "userFeedbackCallbacks", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;", "createAppMetadata", "Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "createCustomEvent", "payload", "customEventType", "customEventVersion", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "onEventUpdated", "Lkotlin/Function1;", "Lcom/mapbox/navigation/core/telemetry/events/NavigationCustomEvent;", "createFreeDriveEvent", "type", "Lcom/mapbox/navigation/core/telemetry/events/FreeDriveEventType;", "sessionMetadata", "Lcom/mapbox/navigation/core/telemetry/SessionMetadata;", "createUserFeedback", "feedbackType", "description", "feedbackSource", "screenshot", "feedbackSubType", "", "feedbackMetadata", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;", "localUserFeedbackCallback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;Lkotlin/jvm/functions/Function1;)V", "destroy", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "getFreeDriveEvent", "oldState", "newState", "getSessionMetadataIfTelemetryRunning", "handleCancelNavigation", "handleReroute", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "handleTelemetryState", "ifTelemetryRunning", "elseLog", "func", "initialize", "options", "reporter", "log", CrashHianalyticsData.MESSAGE, "postCustomEvent", "postTurnstileEvent", "postUserFeedback", "userFeedbackCallback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;)V", "processArrival", "processDeparture", "provideFeedbackMetadataWrapper", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadataWrapper;", "registerListeners", "registerUserFeedbackCallback", "resetDynamicValues", "resetLocalVariables", "resetOriginalRoute", "resetRouteProgress", "sendEvent", "metricEvent", "Lcom/mapbox/navigation/base/metrics/MetricEvent;", "sendMetricEvent", NotificationCompat.CATEGORY_EVENT, "setApplicationInstance", "app", "telemetryStart", "telemetryStop", "trackFreeDrive", "unregisterUserFeedbackCallback", "getModeName", "Lcom/mapbox/navigation/core/telemetry/TelemetryNavSessionState;", "populate", "Lcom/mapbox/navigation/core/telemetry/events/NavigationFreeDriveEvent;", "navSessionIdentifier", "modeId", "modeStartTime", "Ljava/util/Date;", "populateWithLocalVars", "Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;", "retrieveDistanceTraveled", "Lcom/mapbox/navigation/core/telemetry/DynamicSessionValues;", "NavTelemetryState", "RouteData", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationTelemetry implements SdkTelemetry {
    private static final int EVENT_VERSION = 7;

    @NotNull
    public static final String LOG_CATEGORY = "MapboxNavigationTelemetry";

    @NotNull
    public static final String MOCK_PROVIDER = "com.mapbox.navigation.core.replay.ReplayLocationEngine";
    private static final int ONE_SECOND = 1000;

    @Nullable
    private static Application appInstance;
    private static Context applicationContext;

    @Nullable
    private static ApplicationLifecycleMonitor lifecycleMonitor;
    private static LocationsCollector locationsCollector;
    private static MetricsReporter metricsReporter;
    private static NavigationOptions navigationOptions;
    private static String sdkIdentifier;

    @NotNull
    public static final MapboxNavigationTelemetry INSTANCE = new MapboxNavigationTelemetry();

    @NotNull
    private static String locationEngineNameExternal = "javaClass";

    @NotNull
    private static final LinkedHashMap<String, NavigationFeedbackEvent> feedbackEventCacheMap = new LinkedHashMap<>();

    @NotNull
    private static NavigationSessionState sessionState = NavigationSessionState.Idle.INSTANCE;

    @NotNull
    private static final RouteData routeData = new RouteData();

    @NotNull
    private static NavTelemetryState telemetryState = NavTelemetryState.Stopped.INSTANCE;

    @NotNull
    private static final RoutesObserver routesObserver = new RoutesObserver() { // from class: com.mapbox.navigation.core.telemetry.a
        @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
        public final void onRoutesChanged(RoutesUpdatedResult routesUpdatedResult) {
            MapboxNavigationTelemetry.m2040routesObserver$lambda1(routesUpdatedResult);
        }
    };

    @NotNull
    private static final MapboxNavigationTelemetry$arrivalObserver$1 arrivalObserver = new ArrivalObserver() { // from class: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry$arrivalObserver$1
        @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
        public void onFinalDestinationArrival(@NotNull RouteProgress routeProgress) {
            Intrinsics.j(routeProgress, "routeProgress");
            MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
            mapboxNavigationTelemetry.log("onFinalDestinationArrival");
            MapboxNavigationTelemetry.routeData.setRouteProgress(routeProgress);
            mapboxNavigationTelemetry.processArrival();
        }

        @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
        public void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress) {
            Intrinsics.j(routeLegProgress, "routeLegProgress");
            MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
            mapboxNavigationTelemetry.log("onNextRouteLegStart");
            mapboxNavigationTelemetry.processArrival();
            mapboxNavigationTelemetry.handleCancelNavigation();
            mapboxNavigationTelemetry.resetDynamicValues();
            mapboxNavigationTelemetry.resetRouteProgress();
            MapboxNavigationTelemetry.routeData.setNeedHandleDeparture(true);
        }

        @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
        public void onWaypointArrival(@NotNull RouteProgress routeProgress) {
            Intrinsics.j(routeProgress, "routeProgress");
            MapboxNavigationTelemetry.INSTANCE.log("onWaypointDestinationArrival");
        }
    };

    @NotNull
    private static final NavigationSessionStateObserver navigationSessionStateObserver = new NavigationSessionStateObserver() { // from class: com.mapbox.navigation.core.telemetry.b
        @Override // com.mapbox.navigation.core.trip.session.NavigationSessionStateObserver
        public final void onNavigationSessionStateChanged(NavigationSessionState navigationSessionState) {
            MapboxNavigationTelemetry.m2038navigationSessionStateObserver$lambda2(navigationSessionState);
        }
    };

    @NotNull
    private static final RouteProgressObserver routeProgressObserver = new RouteProgressObserver() { // from class: com.mapbox.navigation.core.telemetry.c
        @Override // com.mapbox.navigation.core.trip.session.RouteProgressObserver
        public final void onRouteProgressChanged(RouteProgress routeProgress) {
            MapboxNavigationTelemetry.m2039routeProgressObserver$lambda3(routeProgress);
        }
    };

    @NotNull
    private static final Function0<Unit> onRouteDataChanged = new Function0<Unit>() { // from class: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry$onRouteDataChanged$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2043invoke();
            return Unit.f48771a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2043invoke() {
            if (MapboxNavigationTelemetry.routeData.getNeedHandleDeparture() && MapboxNavigationTelemetry.routeData.hasRouteAndRouteProgress()) {
                MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
                if (mapboxNavigationTelemetry.isTelemetryRunning()) {
                    MapboxNavigationTelemetry.routeData.setNeedHandleDeparture(false);
                    mapboxNavigationTelemetry.processDeparture();
                }
            }
        }
    };

    @NotNull
    private static final CopyOnWriteArraySet<UserFeedbackCallback> userFeedbackCallbacks = new CopyOnWriteArraySet<>();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState;", "", "()V", "Paused", "Running", "Stopped", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState$Running;", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState$Paused;", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState$Stopped;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static abstract class NavTelemetryState {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState$Paused;", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState;", "sessionMetadataOnPaused", "Lcom/mapbox/navigation/core/telemetry/SessionMetadataOnPause;", "(Lcom/mapbox/navigation/core/telemetry/SessionMetadataOnPause;)V", "getSessionMetadataOnPaused", "()Lcom/mapbox/navigation/core/telemetry/SessionMetadataOnPause;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Paused extends NavTelemetryState {

            @NotNull
            private final SessionMetadataOnPause sessionMetadataOnPaused;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Paused(@NotNull SessionMetadataOnPause sessionMetadataOnPaused) {
                super(null);
                Intrinsics.j(sessionMetadataOnPaused, "sessionMetadataOnPaused");
                this.sessionMetadataOnPaused = sessionMetadataOnPaused;
            }

            @NotNull
            public final SessionMetadataOnPause getSessionMetadataOnPaused() {
                return this.sessionMetadataOnPaused;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState$Running;", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState;", "sessionMetadata", "Lcom/mapbox/navigation/core/telemetry/SessionMetadata;", "(Lcom/mapbox/navigation/core/telemetry/SessionMetadata;)V", "getSessionMetadata", "()Lcom/mapbox/navigation/core/telemetry/SessionMetadata;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Running extends NavTelemetryState {

            @NotNull
            private final SessionMetadata sessionMetadata;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Running(@NotNull SessionMetadata sessionMetadata) {
                super(null);
                Intrinsics.j(sessionMetadata, "sessionMetadata");
                this.sessionMetadata = sessionMetadata;
            }

            @NotNull
            public final SessionMetadata getSessionMetadata() {
                return this.sessionMetadata;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState$Stopped;", "Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$NavTelemetryState;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Stopped extends NavTelemetryState {

            @NotNull
            public static final Stopped INSTANCE = new Stopped();

            private Stopped() {
                super(null);
            }
        }

        public /* synthetic */ NavTelemetryState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private NavTelemetryState() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0004R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/MapboxNavigationTelemetry$RouteData;", "", "()V", EasyDriveProp.VALUE, "", "needHandleDeparture", "getNeedHandleDeparture", "()Z", "setNeedHandleDeparture", "(Z)V", "Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;", "originalRouteMetrics", "getOriginalRouteMetrics", "()Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;", "setOriginalRouteMetrics", "(Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;)V", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "routeProgress", "getRouteProgress", "()Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "setRouteProgress", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;)V", "hasRouteAndRouteProgress", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class RouteData {
        private boolean needHandleDeparture;

        @Nullable
        private MetricsDirectionsRoute originalRouteMetrics;

        @Nullable
        private RouteProgress routeProgress;

        public final boolean getNeedHandleDeparture() {
            return this.needHandleDeparture;
        }

        @Nullable
        public final MetricsDirectionsRoute getOriginalRouteMetrics() {
            return this.originalRouteMetrics;
        }

        @Nullable
        public final RouteProgress getRouteProgress() {
            return this.routeProgress;
        }

        public final boolean hasRouteAndRouteProgress() {
            return (MapboxNavigationTelemetry.routeData.originalRouteMetrics == null || MapboxNavigationTelemetry.routeData.routeProgress == null) ? false : true;
        }

        public final void setNeedHandleDeparture(boolean z6) {
            this.needHandleDeparture = z6;
            MapboxNavigationTelemetry.onRouteDataChanged.invoke();
        }

        public final void setOriginalRouteMetrics(@Nullable MetricsDirectionsRoute metricsDirectionsRoute) {
            this.originalRouteMetrics = metricsDirectionsRoute;
            MapboxNavigationTelemetry.onRouteDataChanged.invoke();
        }

        public final void setRouteProgress(@Nullable RouteProgress routeProgress) {
            this.routeProgress = routeProgress;
            MapboxNavigationTelemetry.onRouteDataChanged.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FreeDriveEventType.values().length];
            iArr[FreeDriveEventType.START.ordinal()] = 1;
            iArr[FreeDriveEventType.STOP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TelemetryNavSessionState.values().length];
            iArr2[TelemetryNavSessionState.TRIP.ordinal()] = 1;
            iArr2[TelemetryNavSessionState.FREE_DRIVE.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry$createUserFeedback$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mapbox/navigation/core/telemetry/SessionMetadata;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<SessionMetadata, Unit> {
        final /* synthetic */ String $description;
        final /* synthetic */ String $feedbackSource;
        final /* synthetic */ String[] $feedbackSubType;
        final /* synthetic */ String $feedbackType;
        final /* synthetic */ UserFeedbackCallback $localUserFeedbackCallback;
        final /* synthetic */ Function1<NavigationFeedbackEvent, Unit> $onEventUpdated;
        final /* synthetic */ String $screenshot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, String str2, String str3, String str4, String[] strArr, UserFeedbackCallback userFeedbackCallback, Function1<? super NavigationFeedbackEvent, Unit> function1) {
            super(1);
            this.$feedbackType = str;
            this.$feedbackSource = str2;
            this.$description = str3;
            this.$screenshot = str4;
            this.$feedbackSubType = strArr;
            this.$localUserFeedbackCallback = userFeedbackCallback;
            this.$onEventUpdated = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-2, reason: not valid java name */
        public static final void m2041invoke$lambda2(NavigationFeedbackEvent feedbackEvent, Function1 function1, List preEventBuffer, List postEventBuffer) {
            Intrinsics.j(feedbackEvent, "$feedbackEvent");
            Intrinsics.j(preEventBuffer, "preEventBuffer");
            Intrinsics.j(postEventBuffer, "postEventBuffer");
            MapboxNavigationTelemetry.INSTANCE.log("locations ready");
            feedbackEvent.setLocationsBefore(TelemetryExKt.toTelemetryLocations(preEventBuffer));
            feedbackEvent.setLocationsAfter(TelemetryExKt.toTelemetryLocations(postEventBuffer));
            if (function1 == null) {
                return;
            }
            function1.invoke(feedbackEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SessionMetadata) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull SessionMetadata it) {
            Intrinsics.j(it, "it");
            PhoneState.Companion companion = PhoneState.INSTANCE;
            Context context = MapboxNavigationTelemetry.applicationContext;
            LocationsCollector locationsCollector = null;
            if (context == null) {
                Intrinsics.B("applicationContext");
                context = null;
            }
            final NavigationFeedbackEvent navigationFeedbackEvent = new NavigationFeedbackEvent(companion.newInstance$libnavigation_core_release(context), new NavigationStepData(new MetricsRouteProgress(MapboxNavigationTelemetry.routeData.getRouteProgress())));
            String str = this.$feedbackType;
            String str2 = this.$feedbackSource;
            String str3 = this.$description;
            String str4 = this.$screenshot;
            String[] strArr = this.$feedbackSubType;
            navigationFeedbackEvent.setFeedbackType(str);
            navigationFeedbackEvent.setSource(str2);
            navigationFeedbackEvent.setDescription(str3);
            navigationFeedbackEvent.setScreenshot(str4);
            navigationFeedbackEvent.setFeedbackSubType(strArr);
            MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
            mapboxNavigationTelemetry.populateWithLocalVars(navigationFeedbackEvent, it);
            MapboxNavigationTelemetry.createUserFeedback$notifyUserFeedbackCallbacks(this.$feedbackType, this.$feedbackSource, this.$description, this.$screenshot, this.$feedbackSubType, this.$localUserFeedbackCallback, navigationFeedbackEvent);
            mapboxNavigationTelemetry.log("collect post event locations for user feedback");
            LocationsCollector locationsCollector2 = MapboxNavigationTelemetry.locationsCollector;
            if (locationsCollector2 == null) {
                Intrinsics.B("locationsCollector");
            } else {
                locationsCollector = locationsCollector2;
            }
            final Function1<NavigationFeedbackEvent, Unit> function1 = this.$onEventUpdated;
            locationsCollector.collectLocations(new LocationsCollector.LocationsCollectorListener() { // from class: com.mapbox.navigation.core.telemetry.d
                @Override // com.mapbox.navigation.core.telemetry.LocationsCollector.LocationsCollectorListener
                public final void onBufferFull(List list, List list2) {
                    MapboxNavigationTelemetry.AnonymousClass1.m2041invoke$lambda2(navigationFeedbackEvent, function1, list, list2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry$handleReroute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "sessionMetadata", "Lcom/mapbox/navigation/core/telemetry/SessionMetadata;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C07801 extends Lambda implements Function1<SessionMetadata, Unit> {
        final /* synthetic */ DirectionsRoute $route;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07801(DirectionsRoute directionsRoute) {
            super(1);
            this.$route = directionsRoute;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-3, reason: not valid java name */
        public static final void m2042invoke$lambda3(NavigationRerouteEvent navigationRerouteEvent, List preEventBuffer, List postEventBuffer) {
            Intrinsics.j(navigationRerouteEvent, "$navigationRerouteEvent");
            Intrinsics.j(preEventBuffer, "preEventBuffer");
            Intrinsics.j(postEventBuffer, "postEventBuffer");
            navigationRerouteEvent.setLocationsBefore(TelemetryExKt.toTelemetryLocations(preEventBuffer));
            navigationRerouteEvent.setLocationsAfter(TelemetryExKt.toTelemetryLocations(postEventBuffer));
            MapboxNavigationTelemetry.INSTANCE.sendMetricEvent(navigationRerouteEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SessionMetadata) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull SessionMetadata sessionMetadata) {
            Intrinsics.j(sessionMetadata, "sessionMetadata");
            MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
            mapboxNavigationTelemetry.log("handleReroute");
            DynamicSessionValues dynamicValues = sessionMetadata.getDynamicValues();
            long jMillis = Time.SystemImpl.INSTANCE.millis();
            dynamicValues.setTimeSinceLastReroute((int) (jMillis - dynamicValues.getTimeOfReroute()));
            dynamicValues.setTimeOfReroute(jMillis);
            dynamicValues.setRerouteCount(dynamicValues.getRerouteCount() + 1);
            PhoneState.Companion companion = PhoneState.INSTANCE;
            Context context = MapboxNavigationTelemetry.applicationContext;
            LocationsCollector locationsCollector = null;
            if (context == null) {
                Intrinsics.B("applicationContext");
                context = null;
            }
            final NavigationRerouteEvent navigationRerouteEvent = new NavigationRerouteEvent(companion.newInstance$libnavigation_core_release(context), new NavigationStepData(new MetricsRouteProgress(MapboxNavigationTelemetry.routeData.getRouteProgress())));
            DirectionsRoute directionsRoute = this.$route;
            navigationRerouteEvent.setSecondsSinceLastReroute(sessionMetadata.getDynamicValues().getTimeSinceLastReroute() / 1000);
            navigationRerouteEvent.setNewDistanceRemaining((int) directionsRoute.distance().doubleValue());
            navigationRerouteEvent.setNewDurationRemaining((int) directionsRoute.duration().doubleValue());
            navigationRerouteEvent.setNewGeometry(NavTelemetryUtilsKt.obtainGeometry(directionsRoute));
            mapboxNavigationTelemetry.populateWithLocalVars(navigationRerouteEvent, sessionMetadata);
            LocationsCollector locationsCollector2 = MapboxNavigationTelemetry.locationsCollector;
            if (locationsCollector2 == null) {
                Intrinsics.B("locationsCollector");
            } else {
                locationsCollector = locationsCollector2;
            }
            locationsCollector.collectLocations(new LocationsCollector.LocationsCollectorListener() { // from class: com.mapbox.navigation.core.telemetry.e
                @Override // com.mapbox.navigation.core.telemetry.LocationsCollector.LocationsCollectorListener
                public final void onBufferFull(List list, List list2) {
                    MapboxNavigationTelemetry.C07801.m2042invoke$lambda3(navigationRerouteEvent, list, list2);
                }
            });
        }
    }

    private MapboxNavigationTelemetry() {
    }

    private final AppMetadata createAppMetadata() {
        NavigationOptions navigationOptions2 = navigationOptions;
        if (navigationOptions2 == null) {
            Intrinsics.B("navigationOptions");
            navigationOptions2 = null;
        }
        EventsAppMetadata eventsAppMetadata = navigationOptions2.getEventsAppMetadata();
        if (eventsAppMetadata == null) {
            return null;
        }
        return new AppMetadata(eventsAppMetadata.getName(), eventsAppMetadata.getVersion(), eventsAppMetadata.getUserId(), eventsAppMetadata.getSessionId());
    }

    private final void createCustomEvent(String payload, String customEventType, String customEventVersion, PhoneState phoneState, Function1<? super NavigationCustomEvent, Unit> onEventUpdated) {
        log(Intrinsics.s("customEventType: ", customEventType));
        NavigationCustomEvent navigationCustomEvent = new NavigationCustomEvent();
        navigationCustomEvent.setPayload(payload + ", userId = " + phoneState.getUserId());
        navigationCustomEvent.setType(customEventType);
        navigationCustomEvent.setDriverMode(FeedbackEvent.DRIVER_MODE_FREE_DRIVE);
        navigationCustomEvent.setEventVersion(7);
        navigationCustomEvent.setCustomEventVersion(customEventVersion);
        LocationsCollector locationsCollector2 = locationsCollector;
        String str = null;
        if (locationsCollector2 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        }
        Location lastLocation = locationsCollector2.getLastLocation();
        navigationCustomEvent.setLat(lastLocation == null ? 0.0d : lastLocation.getLatitude());
        LocationsCollector locationsCollector3 = locationsCollector;
        if (locationsCollector3 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector3 = null;
        }
        Location lastLocation2 = locationsCollector3.getLastLocation();
        navigationCustomEvent.setLng(lastLocation2 != null ? lastLocation2.getLongitude() : 0.0d);
        String str2 = sdkIdentifier;
        if (str2 == null) {
            Intrinsics.B("sdkIdentifier");
        } else {
            str = str2;
        }
        navigationCustomEvent.setSdkIdentifier(str);
        navigationCustomEvent.setLocationEngine(locationEngineNameExternal);
        if (onEventUpdated == null) {
            return;
        }
        onEventUpdated.invoke(navigationCustomEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createFreeDriveEvent(FreeDriveEventType type, SessionMetadata sessionMetadata) {
        log(Intrinsics.s("createFreeDriveEvent ", type));
        PhoneState.Companion companion = PhoneState.INSTANCE;
        Context context = applicationContext;
        if (context == null) {
            Intrinsics.B("applicationContext");
            context = null;
        }
        NavigationFreeDriveEvent navigationFreeDriveEvent = new NavigationFreeDriveEvent(companion.newInstance$libnavigation_core_release(context));
        INSTANCE.populate(navigationFreeDriveEvent, type, sessionMetadata.getNavigatorSessionIdentifier(), sessionMetadata.getDriverModeId(), sessionMetadata.getDriverModeStartTime());
        sendEvent(navigationFreeDriveEvent);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    private final void createUserFeedback(String feedbackType, String description, @FeedbackEvent.Source String feedbackSource, String screenshot, String[] feedbackSubType, FeedbackMetadata feedbackMetadata, UserFeedbackCallback localUserFeedbackCallback, Function1<? super NavigationFeedbackEvent, Unit> onEventUpdated) {
        if (feedbackMetadata == null) {
            ifTelemetryRunning("User Feedback event creation failed: Telemetry is not running", new AnonymousClass1(feedbackType, feedbackSource, description, screenshot, feedbackSubType, localUserFeedbackCallback, onEventUpdated));
            return;
        }
        log("post user feedback with feedback metadata");
        NavigationFeedbackEvent navigationFeedbackEvent = new NavigationFeedbackEvent(feedbackMetadata.getPhoneState(), new NavigationStepData(feedbackMetadata.getMetricsRouteProgress()));
        navigationFeedbackEvent.setFeedbackType(feedbackType);
        navigationFeedbackEvent.setSource(feedbackSource);
        navigationFeedbackEvent.setDescription(description);
        navigationFeedbackEvent.setScreenshot(screenshot);
        navigationFeedbackEvent.setFeedbackSubType(feedbackSubType);
        navigationFeedbackEvent.setLocationsBefore(feedbackMetadata.getLocationsBeforeEvent());
        navigationFeedbackEvent.setLocationsAfter(feedbackMetadata.getLocationsAfterEvent());
        MapboxNavigationTelemetry mapboxNavigationTelemetry = INSTANCE;
        SessionMetadata sessionMetadataIfTelemetryRunning = mapboxNavigationTelemetry.getSessionMetadataIfTelemetryRunning();
        String str = null;
        int iRetrieveDistanceTraveled = mapboxNavigationTelemetry.retrieveDistanceTraveled(sessionMetadataIfTelemetryRunning == null ? null : sessionMetadataIfTelemetryRunning.getDynamicValues());
        String str2 = sdkIdentifier;
        if (str2 == null) {
            Intrinsics.B("sdkIdentifier");
        } else {
            str = str2;
        }
        NavEventsPopulateUtilKt.populate(navigationFeedbackEvent, str, feedbackMetadata.getMetricsDirectionsRoute(), feedbackMetadata.getMetricsRouteProgress(), feedbackMetadata.getLastLocation(), feedbackMetadata.getLocationEngineNameExternal(), feedbackMetadata.getPercentTimeInPortrait(), feedbackMetadata.getPercentTimeInForeground(), feedbackMetadata.getSessionIdentifier(), feedbackMetadata.getDriverModeIdentifier(), feedbackMetadata.getDriverMode(), feedbackMetadata.getDriverModeStartTime(), Integer.valueOf(feedbackMetadata.getRerouteCount()), iRetrieveDistanceTraveled, feedbackMetadata.getEventVersion(), feedbackMetadata.getAppMetadata());
        createUserFeedback$notifyUserFeedbackCallbacks(feedbackType, feedbackSource, description, screenshot, feedbackSubType, localUserFeedbackCallback, navigationFeedbackEvent);
        if (onEventUpdated == null) {
            return;
        }
        onEventUpdated.invoke(navigationFeedbackEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createUserFeedback$notifyUserFeedbackCallbacks(String str, String str2, String str3, String str4, String[] strArr, UserFeedbackCallback userFeedbackCallback, NavigationFeedbackEvent navigationFeedbackEvent) {
        String feedbackId = navigationFeedbackEvent.getFeedbackId();
        Point pointFromLngLat = Point.fromLngLat(navigationFeedbackEvent.getLng(), navigationFeedbackEvent.getLat());
        Intrinsics.i(pointFromLngLat, "fromLngLat(feedbackEvent.lng, feedbackEvent.lat)");
        UserFeedback userFeedback = new UserFeedback(feedbackId, str, str2, str3, str4, strArr, pointFromLngLat);
        if (userFeedbackCallback != null) {
            userFeedbackCallback.onNewUserFeedback(userFeedback);
        }
        Iterator<UserFeedbackCallback> it = userFeedbackCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onNewUserFeedback(userFeedback);
        }
    }

    private final FreeDriveEventType getFreeDriveEvent(NavigationSessionState oldState, NavigationSessionState newState) {
        boolean z6 = oldState instanceof NavigationSessionState.FreeDrive;
        if (z6 && !(newState instanceof NavigationSessionState.FreeDrive)) {
            return FreeDriveEventType.STOP;
        }
        if (z6 || !(newState instanceof NavigationSessionState.FreeDrive)) {
            return null;
        }
        return FreeDriveEventType.START;
    }

    private final String getModeName(TelemetryNavSessionState telemetryNavSessionState) {
        int i7 = WhenMappings.$EnumSwitchMapping$1[telemetryNavSessionState.ordinal()];
        if (i7 == 1) {
            return FeedbackEvent.DRIVER_MODE_TRIP;
        }
        if (i7 == 2) {
            return FeedbackEvent.DRIVER_MODE_FREE_DRIVE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final SessionMetadata getSessionMetadataIfTelemetryRunning() {
        NavTelemetryState navTelemetryState = telemetryState;
        NavTelemetryState.Running running = navTelemetryState instanceof NavTelemetryState.Running ? (NavTelemetryState.Running) navTelemetryState : null;
        if (running == null) {
            return null;
        }
        return running.getSessionMetadata();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCancelNavigation() {
        log("handleSessionCanceled");
        LocationsCollector locationsCollector2 = locationsCollector;
        Context context = null;
        if (locationsCollector2 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        }
        locationsCollector2.flushBuffers();
        PhoneState.Companion companion = PhoneState.INSTANCE;
        Context context2 = applicationContext;
        if (context2 == null) {
            Intrinsics.B("applicationContext");
        } else {
            context = context2;
        }
        NavigationCancelEvent navigationCancelEvent = new NavigationCancelEvent(companion.newInstance$libnavigation_core_release(context));
        MapboxNavigationTelemetry mapboxNavigationTelemetry = INSTANCE;
        mapboxNavigationTelemetry.populateWithLocalVars(navigationCancelEvent, mapboxNavigationTelemetry.getSessionMetadataIfTelemetryRunning());
        navigationCancelEvent.setArrivalTimestamp(TelemetrySystemUtils.generateCreateDateFormatted(new Date()));
        sendMetricEvent(navigationCancelEvent);
    }

    private final void handleReroute(DirectionsRoute route) {
        if (routeData.hasRouteAndRouteProgress()) {
            ifTelemetryRunning("cannot handle reroute: Telemetry is not running", new C07801(route));
        } else {
            log("cannot handle reroute: no route or route progress");
        }
    }

    private final void handleTelemetryState() {
        NavTelemetryState navTelemetryState = telemetryState;
        NavigationSessionState navigationSessionState = sessionState;
        if (navigationSessionState instanceof NavigationSessionState.Idle) {
            if (navTelemetryState instanceof NavTelemetryState.Running) {
                telemetryState = new NavTelemetryState.Paused(new SessionMetadataOnPause(((NavTelemetryState.Running) navTelemetryState).getSessionMetadata().getNavigatorSessionIdentifier()));
                return;
            }
            return;
        }
        if (navigationSessionState instanceof NavigationSessionState.FreeDrive) {
            if (navTelemetryState instanceof NavTelemetryState.Paused) {
                telemetryState = new NavTelemetryState.Running(new SessionMetadata(((NavTelemetryState.Paused) navTelemetryState).getSessionMetadataOnPaused().getNavigatorSessionIdentifier(), NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationModeId(), null, TelemetryNavSessionState.FREE_DRIVE, null, 20, null));
                return;
            } else if (navTelemetryState instanceof NavTelemetryState.Running) {
                telemetryState = new NavTelemetryState.Running(new SessionMetadata(((NavTelemetryState.Running) navTelemetryState).getSessionMetadata().getNavigatorSessionIdentifier(), NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationModeId(), new Date(), TelemetryNavSessionState.FREE_DRIVE, null, 16, null));
                return;
            } else {
                Intrinsics.e(navTelemetryState, NavTelemetryState.Stopped.INSTANCE);
                return;
            }
        }
        if (navigationSessionState instanceof NavigationSessionState.ActiveGuidance) {
            if (navTelemetryState instanceof NavTelemetryState.Paused) {
                telemetryState = new NavTelemetryState.Running(new SessionMetadata(((NavTelemetryState.Paused) navTelemetryState).getSessionMetadataOnPaused().getNavigatorSessionIdentifier(), NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationModeId(), null, TelemetryNavSessionState.TRIP, null, 20, null));
            } else if (navTelemetryState instanceof NavTelemetryState.Running) {
                telemetryState = new NavTelemetryState.Running(new SessionMetadata(((NavTelemetryState.Running) navTelemetryState).getSessionMetadata().getNavigatorSessionIdentifier(), NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationModeId(), new Date(), TelemetryNavSessionState.TRIP, null, 16, null));
            } else {
                Intrinsics.e(navTelemetryState, NavTelemetryState.Stopped.INSTANCE);
            }
        }
    }

    private final void ifTelemetryRunning(String elseLog, Function1<? super SessionMetadata, Unit> func) {
        NavTelemetryState navTelemetryState = telemetryState;
        if (navTelemetryState instanceof NavTelemetryState.Running) {
            func.invoke(((NavTelemetryState.Running) navTelemetryState).getSessionMetadata());
            return;
        }
        if (navTelemetryState instanceof NavTelemetryState.Paused) {
            if (elseLog == null) {
                return;
            }
            INSTANCE.log(Intrinsics.s("Telemetry Paused; ", elseLog));
        } else {
            if (!Intrinsics.e(navTelemetryState, NavTelemetryState.Stopped.INSTANCE) || elseLog == null) {
                return;
            }
            INSTANCE.log(Intrinsics.s("Telemetry Stopped; ", elseLog));
        }
    }

    static /* synthetic */ void ifTelemetryRunning$default(MapboxNavigationTelemetry mapboxNavigationTelemetry, String str, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        mapboxNavigationTelemetry.ifTelemetryRunning(str, function1);
    }

    public static /* synthetic */ void initialize$default(MapboxNavigationTelemetry mapboxNavigationTelemetry, MapboxNavigation mapboxNavigation, NavigationOptions navigationOptions2, MetricsReporter metricsReporter2, LocationsCollector locationsCollector2, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            locationsCollector2 = new LocationsCollectorImpl();
        }
        mapboxNavigationTelemetry.initialize(mapboxNavigation, navigationOptions2, metricsReporter2, locationsCollector2);
    }

    private final boolean isTelemetryOnPause() {
        return telemetryState instanceof NavTelemetryState.Paused;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTelemetryRunning() {
        return telemetryState instanceof NavTelemetryState.Running;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String message) {
        LoggerProviderKt.logD(message, LOG_CATEGORY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navigationSessionStateObserver$lambda-2, reason: not valid java name */
    public static final void m2038navigationSessionStateObserver$lambda2(NavigationSessionState sessionState2) {
        Intrinsics.j(sessionState2, "sessionState");
        MapboxNavigationTelemetry mapboxNavigationTelemetry = INSTANCE;
        mapboxNavigationTelemetry.log(Intrinsics.s("session state is ", sessionState2));
        NavigationSessionState navigationSessionState = sessionState;
        sessionState = sessionState2;
        if ((sessionState2 instanceof NavigationSessionState.Idle) || (sessionState2 instanceof NavigationSessionState.FreeDrive)) {
            if (navigationSessionState instanceof NavigationSessionState.ActiveGuidance) {
                mapboxNavigationTelemetry.handleCancelNavigation();
            }
            mapboxNavigationTelemetry.resetLocalVariables();
            mapboxNavigationTelemetry.resetDynamicValues();
        } else {
            boolean z6 = sessionState2 instanceof NavigationSessionState.ActiveGuidance;
        }
        FreeDriveEventType freeDriveEvent = mapboxNavigationTelemetry.getFreeDriveEvent(navigationSessionState, sessionState);
        int i7 = freeDriveEvent == null ? -1 : WhenMappings.$EnumSwitchMapping$0[freeDriveEvent.ordinal()];
        if (i7 == -1) {
            mapboxNavigationTelemetry.handleTelemetryState();
            return;
        }
        if (i7 == 1) {
            mapboxNavigationTelemetry.handleTelemetryState();
            mapboxNavigationTelemetry.trackFreeDrive(freeDriveEvent);
        } else {
            if (i7 != 2) {
                return;
            }
            mapboxNavigationTelemetry.trackFreeDrive(freeDriveEvent);
            mapboxNavigationTelemetry.handleTelemetryState();
        }
    }

    private final void populate(NavigationFreeDriveEvent navigationFreeDriveEvent, FreeDriveEventType freeDriveEventType, String str, String str2, Date date) {
        log("populateFreeDriveEvent");
        navigationFreeDriveEvent.setEventType(freeDriveEventType.getType());
        LocationsCollector locationsCollector2 = locationsCollector;
        if (locationsCollector2 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        }
        Location lastLocation = locationsCollector2.getLastLocation();
        navigationFreeDriveEvent.setLocation(lastLocation != null ? TelemetryExKt.toTelemetryLocation(lastLocation) : null);
        navigationFreeDriveEvent.setEventVersion(7);
        navigationFreeDriveEvent.setLocationEngine(locationEngineNameExternal);
        ApplicationLifecycleMonitor applicationLifecycleMonitor = lifecycleMonitor;
        navigationFreeDriveEvent.setPercentTimeInPortrait(applicationLifecycleMonitor == null ? 100 : applicationLifecycleMonitor.obtainPortraitPercentage());
        ApplicationLifecycleMonitor applicationLifecycleMonitor2 = lifecycleMonitor;
        navigationFreeDriveEvent.setPercentTimeInForeground(applicationLifecycleMonitor2 != null ? applicationLifecycleMonitor2.obtainForegroundPercentage() : 100);
        navigationFreeDriveEvent.setSimulation(Intrinsics.e(locationEngineNameExternal, MOCK_PROVIDER));
        navigationFreeDriveEvent.setNavigatorSessionIdentifier(str);
        navigationFreeDriveEvent.setSessionIdentifier(str2);
        navigationFreeDriveEvent.setStartTimestamp(TelemetrySystemUtils.generateCreateDateFormatted(date));
        navigationFreeDriveEvent.setAppMetadata(INSTANCE.createAppMetadata());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateWithLocalVars(NavigationEvent navigationEvent, SessionMetadata sessionMetadata) {
        String str;
        int iRetrieveDistanceTraveled = retrieveDistanceTraveled(sessionMetadata == null ? null : sessionMetadata.getDynamicValues());
        String str2 = sdkIdentifier;
        if (str2 == null) {
            Intrinsics.B("sdkIdentifier");
            str = null;
        } else {
            str = str2;
        }
        RouteData routeData2 = routeData;
        MetricsDirectionsRoute originalRouteMetrics = routeData2.getOriginalRouteMetrics();
        if (originalRouteMetrics == null) {
            originalRouteMetrics = new MetricsDirectionsRoute(null);
        }
        MetricsDirectionsRoute metricsDirectionsRoute = originalRouteMetrics;
        MetricsRouteProgress metricsRouteProgress = new MetricsRouteProgress(routeData2.getRouteProgress());
        LocationsCollector locationsCollector2 = locationsCollector;
        if (locationsCollector2 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        }
        Location lastLocation = locationsCollector2.getLastLocation();
        Point point = lastLocation == null ? null : ConversionUtilsKt.toPoint(lastLocation);
        String str3 = locationEngineNameExternal;
        ApplicationLifecycleMonitor applicationLifecycleMonitor = lifecycleMonitor;
        Integer numValueOf = applicationLifecycleMonitor == null ? null : Integer.valueOf(applicationLifecycleMonitor.obtainPortraitPercentage());
        ApplicationLifecycleMonitor applicationLifecycleMonitor2 = lifecycleMonitor;
        NavEventsPopulateUtilKt.populate(navigationEvent, str, metricsDirectionsRoute, metricsRouteProgress, point, str3, numValueOf, applicationLifecycleMonitor2 == null ? null : Integer.valueOf(applicationLifecycleMonitor2.obtainForegroundPercentage()), sessionMetadata == null ? null : sessionMetadata.getNavigatorSessionIdentifier(), sessionMetadata == null ? null : sessionMetadata.getDriverModeId(), sessionMetadata == null ? null : getModeName(sessionMetadata.getTelemetryNavSessionState()), sessionMetadata == null ? null : TelemetrySystemUtils.generateCreateDateFormatted(sessionMetadata.getDriverModeStartTime()), sessionMetadata != null ? Integer.valueOf(sessionMetadata.getDynamicValues().getRerouteCount()) : null, iRetrieveDistanceTraveled, 7, createAppMetadata());
    }

    private final void postTurnstileEvent() {
        UserSKUIdentifier userSKUIdentifier = UserSKUIdentifier.NAV2_SES_MAU;
        String str = sdkIdentifier;
        MetricsReporter metricsReporter2 = null;
        if (str == null) {
            Intrinsics.B("sdkIdentifier");
            str = null;
        }
        NavigationAppUserTurnstileEvent navigationAppUserTurnstileEvent = new NavigationAppUserTurnstileEvent(new TurnstileEvent(userSKUIdentifier, str, "2.21.0"));
        log("TurnstileEvent sent");
        MetricsReporter metricsReporter3 = metricsReporter;
        if (metricsReporter3 == null) {
            Intrinsics.B("metricsReporter");
        } else {
            metricsReporter2 = metricsReporter3;
        }
        metricsReporter2.sendTurnstileEvent(navigationAppUserTurnstileEvent.getEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processArrival() {
        if (routeData.hasRouteAndRouteProgress()) {
            ifTelemetryRunning("cannot handle process arrival: Telemetry is not running", new Function1<SessionMetadata, Unit>() { // from class: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry.processArrival.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SessionMetadata) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull SessionMetadata sessionMetadata) {
                    Intrinsics.j(sessionMetadata, "sessionMetadata");
                    MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
                    mapboxNavigationTelemetry.log("you have arrived");
                    sessionMetadata.getDynamicValues().setDriverModeArrivalTime(new Date());
                    PhoneState.Companion companion = PhoneState.INSTANCE;
                    Context context = MapboxNavigationTelemetry.applicationContext;
                    if (context == null) {
                        Intrinsics.B("applicationContext");
                        context = null;
                    }
                    NavigationArriveEvent navigationArriveEvent = new NavigationArriveEvent(companion.newInstance$libnavigation_core_release(context));
                    mapboxNavigationTelemetry.populateWithLocalVars(navigationArriveEvent, sessionMetadata);
                    mapboxNavigationTelemetry.sendMetricEvent(navigationArriveEvent);
                }
            });
        } else {
            log("cannot handle process arrival: no route or route progress");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processDeparture() {
        PhoneState.Companion companion = PhoneState.INSTANCE;
        Context context = applicationContext;
        if (context == null) {
            Intrinsics.B("applicationContext");
            context = null;
        }
        NavigationDepartEvent navigationDepartEvent = new NavigationDepartEvent(companion.newInstance$libnavigation_core_release(context));
        MapboxNavigationTelemetry mapboxNavigationTelemetry = INSTANCE;
        mapboxNavigationTelemetry.populateWithLocalVars(navigationDepartEvent, mapboxNavigationTelemetry.getSessionMetadataIfTelemetryRunning());
        Unit unit = Unit.f48771a;
        sendMetricEvent(navigationDepartEvent);
    }

    private final void registerListeners(MapboxNavigation mapboxNavigation) {
        LocationsCollector locationsCollector2 = locationsCollector;
        if (locationsCollector2 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        }
        mapboxNavigation.registerLocationObserver(locationsCollector2);
        mapboxNavigation.registerRouteProgressObserver(routeProgressObserver);
        mapboxNavigation.registerRoutesObserver(routesObserver);
        mapboxNavigation.registerNavigationSessionStateObserver(navigationSessionStateObserver);
        mapboxNavigation.registerArrivalObserver(arrivalObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetDynamicValues() {
        SessionMetadata sessionMetadataIfTelemetryRunning = getSessionMetadataIfTelemetryRunning();
        if (sessionMetadataIfTelemetryRunning == null) {
            return;
        }
        sessionMetadataIfTelemetryRunning.getDynamicValues().reset();
    }

    private final void resetLocalVariables() {
        resetOriginalRoute();
        resetRouteProgress();
        routeData.setNeedHandleDeparture(false);
    }

    private final void resetOriginalRoute() {
        log("resetOriginalRoute");
        routeData.setOriginalRouteMetrics(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetRouteProgress() {
        log("resetRouteProgress");
        routeData.setRouteProgress(null);
    }

    private final int retrieveDistanceTraveled(DynamicSessionValues dynamicSessionValues) {
        return (dynamicSessionValues == null ? 0 : dynamicSessionValues.getCurrentDistanceTraveled()) + (dynamicSessionValues != null ? dynamicSessionValues.getAccumulatedDistanceTraveled() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: routeProgressObserver$lambda-3, reason: not valid java name */
    public static final void m2039routeProgressObserver$lambda3(RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        routeData.setRouteProgress(routeProgress);
        SessionMetadata sessionMetadataIfTelemetryRunning = INSTANCE.getSessionMetadataIfTelemetryRunning();
        DynamicSessionValues dynamicValues = sessionMetadataIfTelemetryRunning == null ? null : sessionMetadataIfTelemetryRunning.getDynamicValues();
        if (routeProgress.getCurrentState() != RouteProgressState.OFF_ROUTE) {
            if (dynamicValues == null) {
                return;
            }
            dynamicValues.setCurrentDistanceTraveled((int) routeProgress.getDistanceTraveled());
        } else {
            if (dynamicValues != null) {
                dynamicValues.accumulateDistanceTraveled((int) routeProgress.getDistanceTraveled());
            }
            if (dynamicValues == null) {
                return;
            }
            dynamicValues.resetCurrentDistanceTraveled();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: routesObserver$lambda-1, reason: not valid java name */
    public static final void m2040routesObserver$lambda1(RoutesUpdatedResult result) {
        Intrinsics.j(result, "result");
        List<NavigationRoute> navigationRoutes = result.getNavigationRoutes();
        String reason = result.getReason();
        MapboxNavigationTelemetry mapboxNavigationTelemetry = INSTANCE;
        mapboxNavigationTelemetry.log("onRoutesChanged. Number of routes = " + navigationRoutes.size() + "; reason = " + reason);
        if (Intrinsics.e(reason, RoutesExtra.ROUTES_UPDATE_REASON_CLEAN_UP) || navigationRoutes.isEmpty()) {
            return;
        }
        if (Intrinsics.e(reason, RoutesExtra.ROUTES_UPDATE_REASON_NEW)) {
            mapboxNavigationTelemetry.log("handle a new route");
            RouteData routeData2 = routeData;
            if (routeData2.getOriginalRouteMetrics() != null && (sessionState instanceof NavigationSessionState.ActiveGuidance)) {
                mapboxNavigationTelemetry.handleCancelNavigation();
            }
            mapboxNavigationTelemetry.resetLocalVariables();
            mapboxNavigationTelemetry.resetDynamicValues();
            routeData2.setOriginalRouteMetrics(new MetricsDirectionsRoute(((NavigationRoute) CollectionsKt___CollectionsKt.g0(navigationRoutes)).getDirectionsRoute()));
            routeData2.setNeedHandleDeparture(true);
            return;
        }
        if (Intrinsics.e(reason, RoutesExtra.ROUTES_UPDATE_REASON_ALTERNATIVE)) {
            mapboxNavigationTelemetry.log("alternative routes received");
            return;
        }
        if (Intrinsics.e(reason, RoutesExtra.ROUTES_UPDATE_REASON_REROUTE)) {
            mapboxNavigationTelemetry.handleReroute(((NavigationRoute) CollectionsKt___CollectionsKt.g0(navigationRoutes)).getDirectionsRoute());
            return;
        }
        if (Intrinsics.e(reason, RoutesExtra.ROUTES_UPDATE_REASON_REFRESH)) {
            routeData.setOriginalRouteMetrics(new MetricsDirectionsRoute(((NavigationRoute) CollectionsKt___CollectionsKt.g0(navigationRoutes)).getDirectionsRoute()));
            return;
        }
        LoggerProviderKt.logW("Unknown route update reason: [" + reason + ']', LOG_CATEGORY);
    }

    private final void sendEvent(MetricEvent metricEvent) {
        log(metricEvent.getClass() + " event sent");
        MetricsReporter metricsReporter2 = metricsReporter;
        if (metricsReporter2 == null) {
            Intrinsics.B("metricsReporter");
            metricsReporter2 = null;
        }
        metricsReporter2.addEvent(metricEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendMetricEvent(MetricEvent event) {
        if (isTelemetryRunning() || isTelemetryOnPause()) {
            sendEvent(event);
            return;
        }
        log(event.getClass() + " is not sent. Caused by: Telemetry Session started: " + isTelemetryRunning() + '.');
    }

    private final void setAppInstance(Application application) {
        if (Intrinsics.e(appInstance, application)) {
            return;
        }
        appInstance = application;
        if (application != null) {
            LoggerProviderKt.logD("Lifecycle monitor created", LOG_CATEGORY);
            lifecycleMonitor = new ApplicationLifecycleMonitor(application);
        }
    }

    private final void telemetryStart() {
        NavTelemetryState running;
        log("sessionStart");
        NavigationSessionState navigationSessionState = sessionState;
        if (navigationSessionState instanceof NavigationSessionState.Idle) {
            running = new NavTelemetryState.Paused(new SessionMetadataOnPause(NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationSessionId()));
        } else if (navigationSessionState instanceof NavigationSessionState.FreeDrive) {
            running = new NavTelemetryState.Running(new SessionMetadata(NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationSessionId(), NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationModeId(), null, TelemetryNavSessionState.FREE_DRIVE, null, 20, null));
        } else {
            if (!(navigationSessionState instanceof NavigationSessionState.ActiveGuidance)) {
                throw new NoWhenBranchMatchedException();
            }
            running = new NavTelemetryState.Running(new SessionMetadata(NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationSessionId(), NavTelemetryUtilsKt.navObtainUniversalTelemetryNavigationModeId(), null, TelemetryNavSessionState.TRIP, null, 20, null));
        }
        telemetryState = running;
    }

    private final void telemetryStop() {
        log("sessionStop");
        LocationsCollector locationsCollector2 = locationsCollector;
        if (locationsCollector2 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        }
        locationsCollector2.flushBuffers();
        telemetryState = NavTelemetryState.Stopped.INSTANCE;
        resetLocalVariables();
    }

    private final void trackFreeDrive(final FreeDriveEventType type) {
        log(Intrinsics.s("trackFreeDrive ", type));
        ifTelemetryRunning("cannot handle free drive change: Telemetry is not running", new Function1<SessionMetadata, Unit>() { // from class: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry.trackFreeDrive.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SessionMetadata) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SessionMetadata sessionMetadata) {
                Intrinsics.j(sessionMetadata, "sessionMetadata");
                MapboxNavigationTelemetry.INSTANCE.createFreeDriveEvent(type, sessionMetadata);
            }
        });
    }

    @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
    public void destroy(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        telemetryStop();
        log("MapboxMetricsReporter disable");
        MapboxMetricsReporter.disable();
        LocationsCollector locationsCollector2 = locationsCollector;
        if (locationsCollector2 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        }
        mapboxNavigation.unregisterLocationObserver(locationsCollector2);
        mapboxNavigation.unregisterRouteProgressObserver(routeProgressObserver);
        mapboxNavigation.unregisterRoutesObserver(routesObserver);
        mapboxNavigation.unregisterNavigationSessionStateObserver(navigationSessionStateObserver);
        mapboxNavigation.unregisterArrivalObserver(arrivalObserver);
        userFeedbackCallbacks.clear();
    }

    public final void initialize(@NotNull MapboxNavigation mapboxNavigation, @NotNull NavigationOptions options, @NotNull MetricsReporter reporter, @NotNull LocationsCollector locationsCollector2) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(options, "options");
        Intrinsics.j(reporter, "reporter");
        Intrinsics.j(locationsCollector2, "locationsCollector");
        resetLocalVariables();
        sessionState = NavigationSessionState.Idle.INSTANCE;
        locationsCollector = locationsCollector2;
        navigationOptions = options;
        applicationContext = options.getApplicationContext();
        String name = options.getLocationEngine().getClass().getName();
        Intrinsics.i(name, "options.locationEngine.javaClass.name");
        locationEngineNameExternal = name;
        sdkIdentifier = "mapbox-navigation-android";
        metricsReporter = reporter;
        feedbackEventCacheMap.clear();
        postTurnstileEvent();
        telemetryStart();
        registerListeners(mapboxNavigation);
        log("Valid initialization");
    }

    @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
    public void postCustomEvent(@NotNull String payload, @NotNull String customEventType, @NotNull String customEventVersion) {
        Intrinsics.j(payload, "payload");
        Intrinsics.j(customEventType, "customEventType");
        Intrinsics.j(customEventVersion, "customEventVersion");
        PhoneState.Companion companion = PhoneState.INSTANCE;
        Context context = applicationContext;
        if (context == null) {
            Intrinsics.B("applicationContext");
            context = null;
        }
        createCustomEvent(payload, customEventType, customEventVersion, companion.newInstance$libnavigation_core_release(context), new Function1<NavigationCustomEvent, Unit>() { // from class: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry.postCustomEvent.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((NavigationCustomEvent) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull NavigationCustomEvent it) {
                Intrinsics.j(it, "it");
                MapboxNavigationTelemetry.INSTANCE.sendMetricEvent(it);
            }
        });
    }

    @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
    public void postUserFeedback(@NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @Nullable String screenshot, @Nullable String[] feedbackSubType, @Nullable FeedbackMetadata feedbackMetadata, @Nullable UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        createUserFeedback(feedbackType, description, feedbackSource, screenshot, feedbackSubType, feedbackMetadata, userFeedbackCallback, new Function1<NavigationFeedbackEvent, Unit>() { // from class: com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry.postUserFeedback.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((NavigationFeedbackEvent) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull NavigationFeedbackEvent it) {
                Intrinsics.j(it, "it");
                MapboxNavigationTelemetry.INSTANCE.sendMetricEvent(it);
            }
        });
    }

    @Override // com.mapbox.navigation.core.telemetry.SdkTelemetry
    @ExperimentalPreviewMapboxNavigationAPI
    @NotNull
    public FeedbackMetadataWrapper provideFeedbackMetadataWrapper() {
        LocationsCollector locationsCollector2;
        NavTelemetryState navTelemetryState = telemetryState;
        NavTelemetryState.Running running = navTelemetryState instanceof NavTelemetryState.Running ? (NavTelemetryState.Running) navTelemetryState : null;
        if (running == null) {
            throw new IllegalStateException("Feedback Metadata might be provided when trip session is started only");
        }
        SessionMetadata sessionMetadata = running.getSessionMetadata();
        String navigatorSessionIdentifier = sessionMetadata.getNavigatorSessionIdentifier();
        String driverModeId = sessionMetadata.getDriverModeId();
        MapboxNavigationTelemetry mapboxNavigationTelemetry = INSTANCE;
        String modeName = mapboxNavigationTelemetry.getModeName(sessionMetadata.getTelemetryNavSessionState());
        String strGenerateCreateDateFormatted = TelemetrySystemUtils.generateCreateDateFormatted(sessionMetadata.getDriverModeStartTime());
        Intrinsics.i(strGenerateCreateDateFormatted, "generateCreateDateFormat…data.driverModeStartTime)");
        int rerouteCount = sessionMetadata.getDynamicValues().getRerouteCount();
        LocationsCollector locationsCollector3 = locationsCollector;
        if (locationsCollector3 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector3 = null;
        }
        Location lastLocation = locationsCollector3.getLastLocation();
        Point point = lastLocation == null ? null : ConversionUtilsKt.toPoint(lastLocation);
        String str = locationEngineNameExternal;
        ApplicationLifecycleMonitor applicationLifecycleMonitor = lifecycleMonitor;
        Integer numValueOf = applicationLifecycleMonitor == null ? null : Integer.valueOf(applicationLifecycleMonitor.obtainPortraitPercentage());
        ApplicationLifecycleMonitor applicationLifecycleMonitor2 = lifecycleMonitor;
        Integer numValueOf2 = applicationLifecycleMonitor2 == null ? null : Integer.valueOf(applicationLifecycleMonitor2.obtainForegroundPercentage());
        PhoneState.Companion companion = PhoneState.INSTANCE;
        Context context = applicationContext;
        if (context == null) {
            Intrinsics.B("applicationContext");
            context = null;
        }
        PhoneState phoneStateNewInstance$libnavigation_core_release = companion.newInstance$libnavigation_core_release(context);
        RouteData routeData2 = routeData;
        MetricsDirectionsRoute originalRouteMetrics = routeData2.getOriginalRouteMetrics();
        if (originalRouteMetrics == null) {
            originalRouteMetrics = new MetricsDirectionsRoute(null);
        }
        MetricsRouteProgress metricsRouteProgress = new MetricsRouteProgress(routeData2.getRouteProgress());
        AppMetadata appMetadataCreateAppMetadata = mapboxNavigationTelemetry.createAppMetadata();
        LocationsCollector locationsCollector4 = locationsCollector;
        if (locationsCollector4 == null) {
            Intrinsics.B("locationsCollector");
            locationsCollector2 = null;
        } else {
            locationsCollector2 = locationsCollector4;
        }
        return new FeedbackMetadataWrapper(navigatorSessionIdentifier, driverModeId, modeName, strGenerateCreateDateFormatted, rerouteCount, point, str, numValueOf, numValueOf2, 7, phoneStateNewInstance$libnavigation_core_release, originalRouteMetrics, metricsRouteProgress, appMetadataCreateAppMetadata, locationsCollector2);
    }

    public final void registerUserFeedbackCallback(@NotNull UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(userFeedbackCallback, "userFeedbackCallback");
        userFeedbackCallbacks.add(userFeedbackCallback);
    }

    public final void setApplicationInstance(@NotNull Application app) {
        Intrinsics.j(app, "app");
        setAppInstance(app);
    }

    public final void unregisterUserFeedbackCallback(@NotNull UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(userFeedbackCallback, "userFeedbackCallback");
        userFeedbackCallbacks.remove(userFeedbackCallback);
    }
}
