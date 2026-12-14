package com.mapbox.navigation.navigator.internal;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.TileStore;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.navigation.base.options.PredictiveCacheLocationOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigator.ADASISv2MessageCallback;
import com.mapbox.navigator.AdasisConfig;
import com.mapbox.navigator.CacheHandle;
import com.mapbox.navigator.ConfigHandle;
import com.mapbox.navigator.ElectronicHorizonObserver;
import com.mapbox.navigator.Experimental;
import com.mapbox.navigator.FallbackVersionsObserver;
import com.mapbox.navigator.FixLocation;
import com.mapbox.navigator.GraphAccessor;
import com.mapbox.navigator.HistoryRecorderHandle;
import com.mapbox.navigator.NavigatorObserver;
import com.mapbox.navigator.PredictiveCacheController;
import com.mapbox.navigator.RoadObjectMatcher;
import com.mapbox.navigator.RoadObjectsStore;
import com.mapbox.navigator.RoadObjectsStoreObserver;
import com.mapbox.navigator.RouteAlternative;
import com.mapbox.navigator.RouteAlternativesControllerInterface;
import com.mapbox.navigator.RouterInterface;
import com.mapbox.navigator.SensorData;
import com.mapbox.navigator.SetRoutesReason;
import com.mapbox.navigator.SetRoutesResult;
import com.mapbox.navigator.UpdateExternalSensorDataCallback;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H&J \u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H&J \u0010)\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010*\u001a\u00020+2\u0006\u0010'\u001a\u00020(H'J\u0010\u0010,\u001a\u00020\"2\u0006\u0010'\u001a\u00020(H&J2\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u000205H&J+\u00106\u001a\u0014\u0012\u0004\u0012\u00020+\u0012\n\u0012\b\u0012\u0004\u0012\u00020908072\u0006\u0010:\u001a\u00020;H¦@ø\u0001\u0000¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010>\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010?\u001a\u00020\u001bH&J\u0011\u0010@\u001a\u00020\u001bH¦@ø\u0001\u0000¢\u0006\u0002\u0010AJ\u0018\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH&J%\u0010G\u001a\b\u0012\u0004\u0012\u000209082\f\u0010H\u001a\b\u0012\u0004\u0012\u00020;08H¦@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0012\u0010J\u001a\u00020\u001b2\b\u0010K\u001a\u0004\u0018\u00010LH&J\u0012\u0010M\u001a\u00020\u001b2\b\u0010N\u001a\u0004\u0018\u00010OH&J\u0010\u0010P\u001a\u00020\u001b2\u0006\u0010Q\u001a\u00020RH&JI\u0010S\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020T072\b\u0010U\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010V\u001a\u00020W2\u000e\b\u0002\u0010X\u001a\b\u0012\u0004\u0012\u00020;082\u0006\u0010Y\u001a\u00020ZH¦@ø\u0001\u0000¢\u0006\u0002\u0010[J\b\u0010\\\u001a\u00020\u001bH&J\b\u0010]\u001a\u00020\u001bH&J\b\u0010^\u001a\u00020\u001bH&J\u0018\u0010_\u001a\u00020\u001b2\u0006\u0010`\u001a\u00020a2\u0006\u0010C\u001a\u00020bH&J\u0019\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020WH¦@ø\u0001\u0000¢\u0006\u0002\u0010fJ\u0019\u0010g\u001a\u00020d2\u0006\u0010h\u001a\u00020iH¦@ø\u0001\u0000¢\u0006\u0002\u0010jR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006k"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "", "cache", "Lcom/mapbox/navigator/CacheHandle;", "getCache", "()Lcom/mapbox/navigator/CacheHandle;", "experimental", "Lcom/mapbox/navigator/Experimental;", "getExperimental", "()Lcom/mapbox/navigator/Experimental;", "graphAccessor", "Lcom/mapbox/navigator/GraphAccessor;", "getGraphAccessor", "()Lcom/mapbox/navigator/GraphAccessor;", "roadObjectMatcher", "Lcom/mapbox/navigator/RoadObjectMatcher;", "getRoadObjectMatcher", "()Lcom/mapbox/navigator/RoadObjectMatcher;", "roadObjectsStore", "Lcom/mapbox/navigator/RoadObjectsStore;", "getRoadObjectsStore", "()Lcom/mapbox/navigator/RoadObjectsStore;", "routeAlternativesController", "Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "getRouteAlternativesController", "()Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "addNavigatorObserver", "", "navigatorObserver", "Lcom/mapbox/navigator/NavigatorObserver;", "addRoadObjectsStoreObserver", "roadObjectsStoreObserver", "Lcom/mapbox/navigator/RoadObjectsStoreObserver;", "createMapsPredictiveCacheController", "Lcom/mapbox/navigator/PredictiveCacheController;", "tileStore", "Lcom/mapbox/common/TileStore;", "tilesetDescriptor", "Lcom/mapbox/common/TilesetDescriptor;", "predictiveCacheLocationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "createMapsPredictiveCacheControllerTileVariant", "tileVariant", "", "createNavigationPredictiveCacheController", "recreate", "cacheHandle", "config", "Lcom/mapbox/navigator/ConfigHandle;", "historyRecorderComposite", "Lcom/mapbox/navigator/HistoryRecorderHandle;", "accessToken", "router", "Lcom/mapbox/navigator/RouterInterface;", "refreshRoute", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/navigator/RouteAlternative;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeNavigatorObserver", "removeRoadObjectsStoreObserver", "resetAdasisMessageCallback", "resetRideSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAdasisMessageCallback", "callback", "Lcom/mapbox/navigator/ADASISv2MessageCallback;", "adasisConfig", "Lcom/mapbox/navigator/AdasisConfig;", "setAlternativeRoutes", MapExtensionsKt.ROUTES_SOURCE, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setElectronicHorizonObserver", "eHorizonObserver", "Lcom/mapbox/navigator/ElectronicHorizonObserver;", "setFallbackVersionsObserver", "fallbackVersionsObserver", "Lcom/mapbox/navigator/FallbackVersionsObserver;", "setNativeNavigatorRecreationObserver", "nativeNavigatorRecreationObserver", "Lcom/mapbox/navigation/navigator/internal/NativeNavigatorRecreationObserver;", "setRoutes", "Lcom/mapbox/navigator/SetRoutesResult;", "primaryRoute", "startingLeg", "", "alternatives", "reason", "Lcom/mapbox/navigator/SetRoutesReason;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;ILjava/util/List;Lcom/mapbox/navigator/SetRoutesReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startNavigationSession", "stopNavigationSession", "unregisterAllObservers", "updateExternalSensorData", "data", "Lcom/mapbox/navigator/SensorData;", "Lcom/mapbox/navigator/UpdateExternalSensorDataCallback;", "updateLegIndex", "", "legIndex", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLocation", "rawLocation", "Lcom/mapbox/navigator/FixLocation;", "(Lcom/mapbox/navigator/FixLocation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapboxNativeNavigator {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object setRoutes$default(MapboxNativeNavigator mapboxNativeNavigator, NavigationRoute navigationRoute, int i7, List list, SetRoutesReason setRoutesReason, Continuation continuation, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRoutes");
            }
            if ((i8 & 2) != 0) {
                i7 = 0;
            }
            int i9 = i7;
            if ((i8 & 4) != 0) {
                list = f.k();
            }
            return mapboxNativeNavigator.setRoutes(navigationRoute, i9, list, setRoutesReason, continuation);
        }
    }

    void addNavigatorObserver(@NotNull NavigatorObserver navigatorObserver);

    void addRoadObjectsStoreObserver(@NotNull RoadObjectsStoreObserver roadObjectsStoreObserver);

    @NotNull
    PredictiveCacheController createMapsPredictiveCacheController(@NotNull TileStore tileStore, @NotNull TilesetDescriptor tilesetDescriptor, @NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions);

    @Deprecated(message = "Use createMapsController(mapboxMap, tileStore, tilesetDescriptor, predictiveCacheLocationOptions) instead.")
    @NotNull
    PredictiveCacheController createMapsPredictiveCacheControllerTileVariant(@NotNull TileStore tileStore, @NotNull String tileVariant, @NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions);

    @NotNull
    PredictiveCacheController createNavigationPredictiveCacheController(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions);

    @NotNull
    CacheHandle getCache();

    @NotNull
    Experimental getExperimental();

    @NotNull
    GraphAccessor getGraphAccessor();

    @NotNull
    RoadObjectMatcher getRoadObjectMatcher();

    @NotNull
    RoadObjectsStore getRoadObjectsStore();

    @NotNull
    RouteAlternativesControllerInterface getRouteAlternativesController();

    void recreate(@NotNull CacheHandle cacheHandle, @NotNull ConfigHandle config, @Nullable HistoryRecorderHandle historyRecorderComposite, @NotNull String accessToken, @NotNull RouterInterface router);

    @Nullable
    Object refreshRoute(@NotNull NavigationRoute navigationRoute, @NotNull Continuation<? super Expected<String, List<RouteAlternative>>> continuation);

    void removeNavigatorObserver(@NotNull NavigatorObserver navigatorObserver);

    void removeRoadObjectsStoreObserver(@NotNull RoadObjectsStoreObserver roadObjectsStoreObserver);

    void resetAdasisMessageCallback();

    @Nullable
    Object resetRideSession(@NotNull Continuation<? super Unit> continuation);

    void setAdasisMessageCallback(@NotNull ADASISv2MessageCallback callback, @NotNull AdasisConfig adasisConfig);

    @Nullable
    Object setAlternativeRoutes(@NotNull List<NavigationRoute> list, @NotNull Continuation<? super List<? extends RouteAlternative>> continuation);

    void setElectronicHorizonObserver(@Nullable ElectronicHorizonObserver eHorizonObserver);

    void setFallbackVersionsObserver(@Nullable FallbackVersionsObserver fallbackVersionsObserver);

    void setNativeNavigatorRecreationObserver(@NotNull NativeNavigatorRecreationObserver nativeNavigatorRecreationObserver);

    @Nullable
    Object setRoutes(@Nullable NavigationRoute navigationRoute, int i7, @NotNull List<NavigationRoute> list, @NotNull SetRoutesReason setRoutesReason, @NotNull Continuation<? super Expected<String, SetRoutesResult>> continuation);

    void startNavigationSession();

    void stopNavigationSession();

    void unregisterAllObservers();

    void updateExternalSensorData(@NotNull SensorData data, @NotNull UpdateExternalSensorDataCallback callback);

    @Nullable
    Object updateLegIndex(int i7, @NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object updateLocation(@NotNull FixLocation fixLocation, @NotNull Continuation<? super Boolean> continuation);
}
