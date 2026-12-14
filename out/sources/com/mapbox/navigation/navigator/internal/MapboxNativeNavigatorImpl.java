package com.mapbox.navigation.navigator.internal;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshResponse;
import com.mapbox.api.directionsrefresh.v1.models.DirectionsRouteRefresh;
import com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.TileStore;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.navigation.base.internal.route.NavigationRouteEx;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.base.options.PredictiveCacheLocationOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.ADASISv2MessageCallback;
import com.mapbox.navigator.AdasisConfig;
import com.mapbox.navigator.CacheDataDomain;
import com.mapbox.navigator.CacheHandle;
import com.mapbox.navigator.ChangeLegCallback;
import com.mapbox.navigator.ConfigHandle;
import com.mapbox.navigator.ElectronicHorizonObserver;
import com.mapbox.navigator.Experimental;
import com.mapbox.navigator.FallbackVersionsObserver;
import com.mapbox.navigator.FixLocation;
import com.mapbox.navigator.GraphAccessor;
import com.mapbox.navigator.HistoryRecorderHandle;
import com.mapbox.navigator.NavigationSessionState;
import com.mapbox.navigator.Navigator;
import com.mapbox.navigator.NavigatorObserver;
import com.mapbox.navigator.PredictiveCacheController;
import com.mapbox.navigator.PredictiveCacheControllerOptions;
import com.mapbox.navigator.PredictiveLocationTrackerOptions;
import com.mapbox.navigator.RefreshRouteCallback;
import com.mapbox.navigator.RefreshRouteResult;
import com.mapbox.navigator.ResetCallback;
import com.mapbox.navigator.RoadObjectMatcher;
import com.mapbox.navigator.RoadObjectsStore;
import com.mapbox.navigator.RoadObjectsStoreObserver;
import com.mapbox.navigator.RouteAlternative;
import com.mapbox.navigator.RouteAlternativesControllerInterface;
import com.mapbox.navigator.RouteInterface;
import com.mapbox.navigator.RouterInterface;
import com.mapbox.navigator.SensorData;
import com.mapbox.navigator.SetAlternativeRoutesCallback;
import com.mapbox.navigator.SetRouteCallback;
import com.mapbox.navigator.SetRoutesParams;
import com.mapbox.navigator.SetRoutesReason;
import com.mapbox.navigator.SetRoutesResult;
import com.mapbox.navigator.UpdateExternalSensorDataCallback;
import com.mapbox.navigator.UpdateLocationCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002\u0081\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J\u0010\u00109\u001a\u0002062\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\tH\u0002J \u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0016J \u0010G\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010>\u001a\u00020\t2\u0006\u0010E\u001a\u00020FH\u0017J\u0010\u0010H\u001a\u00020@2\u0006\u0010E\u001a\u00020FH\u0016J4\u0010I\u001a\u0002062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J2\u0010J\u001a\u0002062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J+\u0010K\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L2\u0006\u0010O\u001a\u00020PH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010QJ\u0010\u0010R\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J\u0010\u0010S\u001a\u0002062\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010T\u001a\u000206H\u0016J\u0011\u0010U\u001a\u000206H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010VJ\u0018\u0010W\u001a\u0002062\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[H\u0016J%\u0010\\\u001a\b\u0012\u0004\u0012\u00020N0M2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020P0MH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010^J\u0012\u0010_\u001a\u0002062\b\u0010`\u001a\u0004\u0018\u00010aH\u0016J\u0012\u0010b\u001a\u0002062\b\u0010c\u001a\u0004\u0018\u00010dH\u0016J\u0010\u0010e\u001a\u0002062\u0006\u0010f\u001a\u00020 H\u0016JE\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020h0L2\b\u0010i\u001a\u0004\u0018\u00010P2\u0006\u0010j\u001a\u00020k2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020P0M2\u0006\u0010m\u001a\u00020nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010oJ\b\u0010p\u001a\u000206H\u0016J\b\u0010q\u001a\u000206H\u0016J\b\u0010r\u001a\u000206H\u0016J\u0018\u0010s\u001a\u0002062\u0006\u0010t\u001a\u00020u2\u0006\u0010X\u001a\u00020vH\u0016J\u0019\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020kH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010zJ\u0019\u0010{\u001a\u00020x2\u0006\u0010|\u001a\u00020}H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010~J\r\u0010\u007f\u001a\u00030\u0080\u0001*\u00020FH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u0003X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0082\u0001"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigatorImpl;", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "cacheHandle", "Lcom/mapbox/navigator/CacheHandle;", "config", "Lcom/mapbox/navigator/ConfigHandle;", "historyRecorderComposite", "Lcom/mapbox/navigator/HistoryRecorderHandle;", "accessToken", "", "router", "Lcom/mapbox/navigator/RouterInterface;", "(Lcom/mapbox/navigator/CacheHandle;Lcom/mapbox/navigator/ConfigHandle;Lcom/mapbox/navigator/HistoryRecorderHandle;Ljava/lang/String;Lcom/mapbox/navigator/RouterInterface;)V", "cache", "getCache", "()Lcom/mapbox/navigator/CacheHandle;", "setCache", "(Lcom/mapbox/navigator/CacheHandle;)V", "experimental", "Lcom/mapbox/navigator/Experimental;", "getExperimental", "()Lcom/mapbox/navigator/Experimental;", "setExperimental", "(Lcom/mapbox/navigator/Experimental;)V", "graphAccessor", "Lcom/mapbox/navigator/GraphAccessor;", "getGraphAccessor", "()Lcom/mapbox/navigator/GraphAccessor;", "setGraphAccessor", "(Lcom/mapbox/navigator/GraphAccessor;)V", "nativeNavigatorRecreationObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/navigator/internal/NativeNavigatorRecreationObserver;", "navigator", "Lcom/mapbox/navigator/Navigator;", "roadObjectMatcher", "Lcom/mapbox/navigator/RoadObjectMatcher;", "getRoadObjectMatcher", "()Lcom/mapbox/navigator/RoadObjectMatcher;", "setRoadObjectMatcher", "(Lcom/mapbox/navigator/RoadObjectMatcher;)V", "roadObjectsStore", "Lcom/mapbox/navigator/RoadObjectsStore;", "getRoadObjectsStore", "()Lcom/mapbox/navigator/RoadObjectsStore;", "setRoadObjectsStore", "(Lcom/mapbox/navigator/RoadObjectsStore;)V", "routeAlternativesController", "Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "getRouteAlternativesController", "()Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "setRouteAlternativesController", "(Lcom/mapbox/navigator/RouteAlternativesControllerInterface;)V", "addNavigatorObserver", "", "navigatorObserver", "Lcom/mapbox/navigator/NavigatorObserver;", "addRoadObjectsStoreObserver", "roadObjectsStoreObserver", "Lcom/mapbox/navigator/RoadObjectsStoreObserver;", "createDefaultMapsPredictiveCacheControllerOptions", "Lcom/mapbox/navigator/PredictiveCacheControllerOptions;", "tileVariant", "createMapsPredictiveCacheController", "Lcom/mapbox/navigator/PredictiveCacheController;", "tileStore", "Lcom/mapbox/common/TileStore;", "tilesetDescriptor", "Lcom/mapbox/common/TilesetDescriptor;", "predictiveCacheLocationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "createMapsPredictiveCacheControllerTileVariant", "createNavigationPredictiveCacheController", "init", "recreate", "refreshRoute", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/navigator/RouteAlternative;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeNavigatorObserver", "removeRoadObjectsStoreObserver", "resetAdasisMessageCallback", "resetRideSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAdasisMessageCallback", "callback", "Lcom/mapbox/navigator/ADASISv2MessageCallback;", "adasisConfig", "Lcom/mapbox/navigator/AdasisConfig;", "setAlternativeRoutes", MapExtensionsKt.ROUTES_SOURCE, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setElectronicHorizonObserver", "eHorizonObserver", "Lcom/mapbox/navigator/ElectronicHorizonObserver;", "setFallbackVersionsObserver", "fallbackVersionsObserver", "Lcom/mapbox/navigator/FallbackVersionsObserver;", "setNativeNavigatorRecreationObserver", "nativeNavigatorRecreationObserver", "setRoutes", "Lcom/mapbox/navigator/SetRoutesResult;", "primaryRoute", "startingLeg", "", "alternatives", "reason", "Lcom/mapbox/navigator/SetRoutesReason;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;ILjava/util/List;Lcom/mapbox/navigator/SetRoutesReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startNavigationSession", "stopNavigationSession", "unregisterAllObservers", "updateExternalSensorData", "data", "Lcom/mapbox/navigator/SensorData;", "Lcom/mapbox/navigator/UpdateExternalSensorDataCallback;", "updateLegIndex", "", "legIndex", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLocation", "rawLocation", "Lcom/mapbox/navigator/FixLocation;", "(Lcom/mapbox/navigator/FixLocation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toPredictiveLocationTrackerOptions", "Lcom/mapbox/navigator/PredictiveLocationTrackerOptions;", "Companion", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNativeNavigatorImpl implements MapboxNativeNavigator {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String LOG_CATEGORY = "MapboxNativeNavigatorImpl";

    @Deprecated
    public static final int MAX_NUMBER_TILES_LOAD_PARALLEL_REQUESTS = 2;
    private String accessToken;
    public CacheHandle cache;
    public Experimental experimental;
    public GraphAccessor graphAccessor;

    @NotNull
    private final CopyOnWriteArraySet<NativeNavigatorRecreationObserver> nativeNavigatorRecreationObservers;
    private Navigator navigator;
    public RoadObjectMatcher roadObjectMatcher;
    public RoadObjectsStore roadObjectsStore;
    public RouteAlternativesControllerInterface routeAlternativesController;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigatorImpl$Companion;", "", "()V", "LOG_CATEGORY", "", "MAX_NUMBER_TILES_LOAD_PARALLEL_REQUESTS", "", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$refreshRoute$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl", f = "MapboxNativeNavigatorImpl.kt", i = {0, 0, 1, 1, 1, 1}, l = {247, 454}, m = "refreshRoute", n = {"this", PlaceTypes.ROUTE, "this", PlaceTypes.ROUTE, "refreshResponseJson", "callback"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxNativeNavigatorImpl.this.refreshRoute(null, this);
        }
    }

    public MapboxNativeNavigatorImpl(@NotNull CacheHandle cacheHandle, @NotNull ConfigHandle config, @Nullable HistoryRecorderHandle historyRecorderHandle, @NotNull String accessToken, @Nullable RouterInterface routerInterface) {
        Intrinsics.j(cacheHandle, "cacheHandle");
        Intrinsics.j(config, "config");
        Intrinsics.j(accessToken, "accessToken");
        this.nativeNavigatorRecreationObservers = new CopyOnWriteArraySet<>();
        init(cacheHandle, config, historyRecorderHandle, accessToken, routerInterface);
    }

    private final PredictiveCacheControllerOptions createDefaultMapsPredictiveCacheControllerOptions(String tileVariant) {
        return new PredictiveCacheControllerOptions("", tileVariant, CacheDataDomain.MAPS, 2, 0L);
    }

    private final void init(CacheHandle cacheHandle, ConfigHandle config, HistoryRecorderHandle historyRecorderComposite, String accessToken, RouterInterface router) {
        NavigatorLoader.NativeComponents nativeComponentsCreateNavigator$libnavigator_release = NavigatorLoader.INSTANCE.createNavigator$libnavigator_release(cacheHandle, config, historyRecorderComposite, router);
        this.navigator = nativeComponentsCreateNavigator$libnavigator_release.getNavigator();
        setGraphAccessor(nativeComponentsCreateNavigator$libnavigator_release.getGraphAccessor());
        setRoadObjectMatcher(nativeComponentsCreateNavigator$libnavigator_release.getRoadObjectMatcher());
        RoadObjectsStore roadObjectsStoreRoadObjectStore = nativeComponentsCreateNavigator$libnavigator_release.getNavigator().roadObjectStore();
        Intrinsics.i(roadObjectsStoreRoadObjectStore, "nativeComponents.navigator.roadObjectStore()");
        setRoadObjectsStore(roadObjectsStoreRoadObjectStore);
        Experimental experimental = nativeComponentsCreateNavigator$libnavigator_release.getNavigator().getExperimental();
        Intrinsics.i(experimental, "nativeComponents.navigator.experimental");
        setExperimental(experimental);
        setCache(nativeComponentsCreateNavigator$libnavigator_release.getCache());
        setRouteAlternativesController(nativeComponentsCreateNavigator$libnavigator_release.getRouteAlternativesController());
        this.accessToken = accessToken;
    }

    private final PredictiveLocationTrackerOptions toPredictiveLocationTrackerOptions(PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        return new PredictiveLocationTrackerOptions(predictiveCacheLocationOptions.getCurrentLocationRadiusInMeters(), predictiveCacheLocationOptions.getRouteBufferRadiusInMeters(), predictiveCacheLocationOptions.getDestinationLocationRadiusInMeters());
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void addNavigatorObserver(@NotNull NavigatorObserver navigatorObserver) {
        Intrinsics.j(navigatorObserver, "navigatorObserver");
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.addObserver(navigatorObserver);
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void addRoadObjectsStoreObserver(@NotNull RoadObjectsStoreObserver roadObjectsStoreObserver) {
        Intrinsics.j(roadObjectsStoreObserver, "roadObjectsStoreObserver");
        getRoadObjectsStore().addObserver(roadObjectsStoreObserver);
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public PredictiveCacheController createMapsPredictiveCacheController(@NotNull TileStore tileStore, @NotNull TilesetDescriptor tilesetDescriptor, @NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(tilesetDescriptor, "tilesetDescriptor");
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        PredictiveCacheController predictiveCacheControllerCreatePredictiveCacheController = navigator.createPredictiveCacheController(tileStore, e.e(tilesetDescriptor), toPredictiveLocationTrackerOptions(predictiveCacheLocationOptions));
        Intrinsics.i(predictiveCacheControllerCreatePredictiveCacheController, "navigator.createPredicti…rackerOptions()\n        )");
        return predictiveCacheControllerCreatePredictiveCacheController;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @Deprecated(message = "Use createMapsController(mapboxMap, tileStore, tilesetDescriptor, predictiveCacheLocationOptions) instead.")
    @NotNull
    public PredictiveCacheController createMapsPredictiveCacheControllerTileVariant(@NotNull TileStore tileStore, @NotNull String tileVariant, @NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(tileVariant, "tileVariant");
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        PredictiveCacheController predictiveCacheControllerCreatePredictiveCacheController = navigator.createPredictiveCacheController(tileStore, createDefaultMapsPredictiveCacheControllerOptions(tileVariant), toPredictiveLocationTrackerOptions(predictiveCacheLocationOptions));
        Intrinsics.i(predictiveCacheControllerCreatePredictiveCacheController, "navigator.createPredicti…rackerOptions()\n        )");
        return predictiveCacheControllerCreatePredictiveCacheController;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public PredictiveCacheController createNavigationPredictiveCacheController(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        PredictiveCacheController predictiveCacheControllerCreatePredictiveCacheController = navigator.createPredictiveCacheController(toPredictiveLocationTrackerOptions(predictiveCacheLocationOptions));
        Intrinsics.i(predictiveCacheControllerCreatePredictiveCacheController, "navigator.createPredicti…rackerOptions()\n        )");
        return predictiveCacheControllerCreatePredictiveCacheController;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public CacheHandle getCache() {
        CacheHandle cacheHandle = this.cache;
        if (cacheHandle != null) {
            return cacheHandle;
        }
        Intrinsics.B("cache");
        return null;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public Experimental getExperimental() {
        Experimental experimental = this.experimental;
        if (experimental != null) {
            return experimental;
        }
        Intrinsics.B("experimental");
        return null;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public GraphAccessor getGraphAccessor() {
        GraphAccessor graphAccessor = this.graphAccessor;
        if (graphAccessor != null) {
            return graphAccessor;
        }
        Intrinsics.B("graphAccessor");
        return null;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public RoadObjectMatcher getRoadObjectMatcher() {
        RoadObjectMatcher roadObjectMatcher = this.roadObjectMatcher;
        if (roadObjectMatcher != null) {
            return roadObjectMatcher;
        }
        Intrinsics.B("roadObjectMatcher");
        return null;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public RoadObjectsStore getRoadObjectsStore() {
        RoadObjectsStore roadObjectsStore = this.roadObjectsStore;
        if (roadObjectsStore != null) {
            return roadObjectsStore;
        }
        Intrinsics.B("roadObjectsStore");
        return null;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @NotNull
    public RouteAlternativesControllerInterface getRouteAlternativesController() {
        RouteAlternativesControllerInterface routeAlternativesControllerInterface = this.routeAlternativesController;
        if (routeAlternativesControllerInterface != null) {
            return routeAlternativesControllerInterface;
        }
        Intrinsics.B("routeAlternativesController");
        return null;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void recreate(@NotNull CacheHandle cacheHandle, @NotNull ConfigHandle config, @Nullable HistoryRecorderHandle historyRecorderComposite, @NotNull String accessToken, @NotNull RouterInterface router) {
        Intrinsics.j(cacheHandle, "cacheHandle");
        Intrinsics.j(config, "config");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(router, "router");
        Navigator navigator = this.navigator;
        Navigator navigator2 = null;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        NavigationSessionState navigationSessionStateStoreNavigationSession = navigator.storeNavigationSession();
        Intrinsics.i(navigationSessionStateStoreNavigationSession, "navigator.storeNavigationSession()");
        Navigator navigator3 = this.navigator;
        if (navigator3 == null) {
            Intrinsics.B("navigator");
            navigator3 = null;
        }
        navigator3.shutdown();
        init(cacheHandle, config, historyRecorderComposite, accessToken, router);
        Navigator navigator4 = this.navigator;
        if (navigator4 == null) {
            Intrinsics.B("navigator");
        } else {
            navigator2 = navigator4;
        }
        navigator2.restoreNavigationSession(navigationSessionStateStoreNavigationSession);
        Iterator<T> it = this.nativeNavigatorRecreationObservers.iterator();
        while (it.hasNext()) {
            ((NativeNavigatorRecreationObserver) it.next()).onNativeNavigatorRecreated();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @Nullable
    public Object refreshRoute(@NotNull NavigationRoute navigationRoute, @NotNull Continuation<? super Expected<String, List<RouteAlternative>>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ArrayList arrayList;
        Map mapF;
        MapboxNativeNavigatorImpl mapboxNativeNavigatorImpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objG = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        Navigator navigator = null;
        if (i8 != 0) {
            if (i8 == 1) {
                navigationRoute = (NavigationRoute) anonymousClass1.L$1;
                mapboxNativeNavigatorImpl = (MapboxNativeNavigatorImpl) anonymousClass1.L$0;
                ResultKt.b(objG);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(objG);
            }
        }
        ResultKt.b(objG);
        List<RouteLeg> listLegs = navigationRoute.getDirectionsRoute().legs();
        if (listLegs == null) {
            arrayList = null;
        } else {
            List<RouteLeg> list = listLegs;
            arrayList = new ArrayList(g.v(list, 10));
            for (RouteLeg routeLeg : list) {
                arrayList.add(RouteLegRefresh.builder().annotation(routeLeg.annotation()).incidents(routeLeg.incidents()).build());
            }
        }
        List<DirectionsWaypoint> waypoints = navigationRoute.getWaypoints();
        DirectionsRouteRefresh.Builder builderLegs = DirectionsRouteRefresh.builder().legs(arrayList);
        if (waypoints == null) {
            mapF = null;
        } else {
            JsonArray jsonArray = new JsonArray();
            Iterator<T> it = waypoints.iterator();
            while (it.hasNext()) {
                jsonArray.add(JsonParser.parseString(((DirectionsWaypoint) it.next()).toJson()));
            }
            Unit unit = Unit.f48771a;
            mapF = s.f(TuplesKt.a(Constants.RouteResponse.KEY_WAYPOINTS, jsonArray));
        }
        DirectionsRefreshResponse directionsRefreshResponseBuild = DirectionsRefreshResponse.builder().code("200").route(((DirectionsRouteRefresh.Builder) builderLegs.unrecognizedJsonProperties(mapF)).build()).build();
        j0 defaultDispatcher = ThreadController.INSTANCE.getDefaultDispatcher();
        MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1 mapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1 = new MapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1(directionsRefreshResponseBuild, null);
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = navigationRoute;
        anonymousClass1.label = 1;
        objG = j.g(defaultDispatcher, mapboxNativeNavigatorImpl$refreshRoute$refreshResponseJson$1, anonymousClass1);
        if (objG == objC) {
            return objC;
        }
        mapboxNativeNavigatorImpl = this;
        String str = (String) objG;
        final MapboxNativeNavigatorImpl$refreshRoute$callback$1 mapboxNativeNavigatorImpl$refreshRoute$callback$1 = new MapboxNativeNavigatorImpl$refreshRoute$callback$1(navigationRoute);
        anonymousClass1.L$0 = mapboxNativeNavigatorImpl;
        anonymousClass1.L$1 = navigationRoute;
        anonymousClass1.L$2 = str;
        anonymousClass1.L$3 = mapboxNativeNavigatorImpl$refreshRoute$callback$1;
        anonymousClass1.label = 2;
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(anonymousClass1), 1);
        qVar.z();
        LoggerProviderKt.logD("Refreshing native route " + NavigationRouteEx.nativeRoute(navigationRoute).getRouteId() + " with generated refresh response: " + ((Object) str), LOG_CATEGORY);
        Navigator navigator2 = mapboxNativeNavigatorImpl.navigator;
        if (navigator2 == null) {
            Intrinsics.B("navigator");
        } else {
            navigator = navigator2;
        }
        navigator.refreshRoute(str, NavigationRouteEx.nativeRoute(navigationRoute).getRouteId(), new RefreshRouteCallback() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$refreshRoute$2$1
            @Override // com.mapbox.navigator.RefreshRouteCallback
            public final void run(@NotNull Expected<String, RefreshRouteResult> it2) {
                Intrinsics.j(it2, "it");
                mapboxNativeNavigatorImpl$refreshRoute$callback$1.invoke(qVar, it2);
            }
        });
        objG = qVar.u();
        if (objG == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(anonymousClass1);
        }
        return objG == objC ? objC : objG;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void removeNavigatorObserver(@NotNull NavigatorObserver navigatorObserver) {
        Intrinsics.j(navigatorObserver, "navigatorObserver");
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.removeObserver(navigatorObserver);
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void removeRoadObjectsStoreObserver(@NotNull RoadObjectsStoreObserver roadObjectsStoreObserver) {
        Intrinsics.j(roadObjectsStoreObserver, "roadObjectsStoreObserver");
        getRoadObjectsStore().removeObserver(roadObjectsStoreObserver);
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void resetAdasisMessageCallback() {
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.resetAdasisMessageCallback();
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @Nullable
    public Object resetRideSession(@NotNull Continuation<? super Unit> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.reset(new ResetCallback() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$resetRideSession$2$1
            @Override // com.mapbox.navigator.ResetCallback
            public final void run() {
                qVar.resumeWith(Result.b(Unit.f48771a));
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU == kotlin.coroutines.intrinsics.a.c() ? objU : Unit.f48771a;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void setAdasisMessageCallback(@NotNull ADASISv2MessageCallback callback, @NotNull AdasisConfig adasisConfig) {
        Intrinsics.j(callback, "callback");
        Intrinsics.j(adasisConfig, "adasisConfig");
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.setAdasisMessageCallback(callback, adasisConfig);
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @Nullable
    public Object setAlternativeRoutes(@NotNull List<NavigationRoute> list, @NotNull Continuation<? super List<? extends RouteAlternative>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        List<NavigationRoute> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(NavigationRouteEx.nativeRoute((NavigationRoute) it.next()));
        }
        navigator.setAlternativeRoutes(arrayList, new SetAlternativeRoutesCallback() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$setAlternativeRoutes$2$2
            @Override // com.mapbox.navigator.SetAlternativeRoutesCallback
            public final void run(@NotNull Expected<String, List<RouteAlternative>> result) {
                Intrinsics.j(result, "result");
                result.onError(new Expected.Action() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$setAlternativeRoutes$2$2.1
                    @Override // com.mapbox.bindgen.Expected.Action
                    public final void run(@NotNull String it2) {
                        Intrinsics.j(it2, "it");
                        LoggerProviderKt.logE(Intrinsics.s("Failed to set alternative routes, alternatives will be ignored. Reason: ", it2), MapboxNativeNavigatorImpl.LOG_CATEGORY);
                    }
                });
                p pVar = qVar;
                List<RouteAlternative> value = result.getValue();
                if (value == null) {
                    value = f.k();
                }
                pVar.resumeWith(Result.b(value));
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    public void setCache(@NotNull CacheHandle cacheHandle) {
        Intrinsics.j(cacheHandle, "<set-?>");
        this.cache = cacheHandle;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void setElectronicHorizonObserver(@Nullable ElectronicHorizonObserver eHorizonObserver) {
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.setElectronicHorizonObserver(eHorizonObserver);
    }

    public void setExperimental(@NotNull Experimental experimental) {
        Intrinsics.j(experimental, "<set-?>");
        this.experimental = experimental;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void setFallbackVersionsObserver(@Nullable FallbackVersionsObserver fallbackVersionsObserver) {
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.setFallbackVersionsObserver(fallbackVersionsObserver);
    }

    public void setGraphAccessor(@NotNull GraphAccessor graphAccessor) {
        Intrinsics.j(graphAccessor, "<set-?>");
        this.graphAccessor = graphAccessor;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void setNativeNavigatorRecreationObserver(@NotNull NativeNavigatorRecreationObserver nativeNavigatorRecreationObserver) {
        Intrinsics.j(nativeNavigatorRecreationObserver, "nativeNavigatorRecreationObserver");
        this.nativeNavigatorRecreationObservers.add(nativeNavigatorRecreationObserver);
    }

    public void setRoadObjectMatcher(@NotNull RoadObjectMatcher roadObjectMatcher) {
        Intrinsics.j(roadObjectMatcher, "<set-?>");
        this.roadObjectMatcher = roadObjectMatcher;
    }

    public void setRoadObjectsStore(@NotNull RoadObjectsStore roadObjectsStore) {
        Intrinsics.j(roadObjectsStore, "<set-?>");
        this.roadObjectsStore = roadObjectsStore;
    }

    public void setRouteAlternativesController(@NotNull RouteAlternativesControllerInterface routeAlternativesControllerInterface) {
        Intrinsics.j(routeAlternativesControllerInterface, "<set-?>");
        this.routeAlternativesController = routeAlternativesControllerInterface;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @Nullable
    public Object setRoutes(@Nullable NavigationRoute navigationRoute, int i7, @NotNull List<NavigationRoute> list, @NotNull SetRoutesReason setRoutesReason, @NotNull Continuation<? super Expected<String, SetRoutesResult>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        Navigator navigator = this.navigator;
        SetRoutesParams setRoutesParams = null;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        if (navigationRoute != null) {
            RouteInterface routeInterfaceNativeRoute = NavigationRouteEx.nativeRoute(navigationRoute);
            List<NavigationRoute> list2 = list;
            ArrayList arrayList = new ArrayList(g.v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(NavigationRouteEx.nativeRoute((NavigationRoute) it.next()));
            }
            setRoutesParams = new SetRoutesParams(routeInterfaceNativeRoute, i7, arrayList);
        }
        navigator.setRoutes(setRoutesParams, setRoutesReason, new SetRouteCallback() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$setRoutes$2$2
            @Override // com.mapbox.navigator.SetRouteCallback
            public final void run(@NotNull Expected<String, SetRoutesResult> result) {
                Intrinsics.j(result, "result");
                result.onError(new Expected.Action() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$setRoutes$2$2.1
                    @Override // com.mapbox.bindgen.Expected.Action
                    public final void run(@NotNull String it2) {
                        Intrinsics.j(it2, "it");
                        LoggerProviderKt.logE(Intrinsics.s("Failed to set the primary route with alternatives, active guidance session will not function correctly. Reason: ", it2), MapboxNativeNavigatorImpl.LOG_CATEGORY);
                    }
                });
                qVar.resumeWith(Result.b(result));
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void startNavigationSession() {
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.startNavigationSession();
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void stopNavigationSession() {
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.stopNavigationSession();
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void unregisterAllObservers() {
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.setElectronicHorizonObserver(null);
        Navigator navigator2 = this.navigator;
        if (navigator2 == null) {
            Intrinsics.B("navigator");
            navigator2 = null;
        }
        navigator2.setFallbackVersionsObserver(null);
        getRoadObjectsStore().removeAllCustomRoadObjects();
        this.nativeNavigatorRecreationObservers.clear();
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    public void updateExternalSensorData(@NotNull SensorData data, @NotNull UpdateExternalSensorDataCallback callback) {
        Intrinsics.j(data, "data");
        Intrinsics.j(callback, "callback");
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.updateExternalSensorData(data, callback);
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @Nullable
    public Object updateLegIndex(int i7, @NotNull Continuation<? super Boolean> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.changeLeg(i7, new ChangeLegCallback() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$updateLegIndex$2$1
            @Override // com.mapbox.navigator.ChangeLegCallback
            public final void run(boolean z6) {
                qVar.resumeWith(Result.b(Boolean.valueOf(z6)));
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Override // com.mapbox.navigation.navigator.internal.MapboxNativeNavigator
    @Nullable
    public Object updateLocation(@NotNull FixLocation fixLocation, @NotNull Continuation<? super Boolean> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.B("navigator");
            navigator = null;
        }
        navigator.updateLocation(fixLocation, new UpdateLocationCallback() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$updateLocation$2$1
            @Override // com.mapbox.navigator.UpdateLocationCallback
            public final void run(boolean z6) {
                qVar.resumeWith(Result.b(Boolean.valueOf(z6)));
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
