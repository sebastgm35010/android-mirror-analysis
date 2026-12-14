package com.mapbox.navigation.core.trip.session;

import android.location.Location;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.SetRoutes;
import com.mapbox.navigation.core.trip.service.TripService;
import com.mapbox.navigation.core.trip.session.eh.EHorizonObserver;
import com.mapbox.navigator.FallbackVersionsObserver;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H&J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%H&J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020+H&J\u0010\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020.H&J\u0010\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u000201H&J'\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u000206052\u0006\u00102\u001a\u000207H¦@ø\u0001\u0000¢\u0006\u0002\u00108J\u001a\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u00152\b\b\u0002\u0010;\u001a\u00020\u0015H&J\b\u0010<\u001a\u00020\u0017H&J\b\u0010=\u001a\u00020\u0017H&J\b\u0010>\u001a\u00020\u0017H&J\b\u0010?\u001a\u00020\u0017H&J\b\u0010@\u001a\u00020\u0017H&J\b\u0010A\u001a\u00020\u0017H&J\b\u0010B\u001a\u00020\u0017H&J\b\u0010C\u001a\u00020\u0017H&J\b\u0010D\u001a\u00020\u0017H&J\b\u0010E\u001a\u00020\u0017H&J\u0010\u0010F\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010G\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010H\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010I\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H&J\u0010\u0010J\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%H&J\u0010\u0010K\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(H&J\u0010\u0010L\u001a\u00020\u00172\u0006\u0010*\u001a\u00020+H&J\u0010\u0010M\u001a\u00020\u00172\u0006\u0010-\u001a\u00020.H&J\u0010\u0010N\u001a\u00020\u00172\u0006\u00100\u001a\u000201H&J\u0018\u0010O\u001a\u00020\u00172\u0006\u0010P\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020RH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006S"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/TripSession;", "", "locationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "getLocationMatcherResult", "()Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "tripService", "Lcom/mapbox/navigation/core/trip/service/TripService;", "getTripService", "()Lcom/mapbox/navigation/core/trip/service/TripService;", "zLevel", "", "getZLevel", "()Ljava/lang/Integer;", "getRawLocation", "Landroid/location/Location;", "getRouteProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "getState", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "isRunningWithForegroundService", "", "registerBannerInstructionsObserver", "", "bannerInstructionsObserver", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionsObserver;", "registerEHorizonObserver", "eHorizonObserver", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;", "registerFallbackVersionsObserver", "fallbackVersionsObserver", "Lcom/mapbox/navigator/FallbackVersionsObserver;", "registerLocationObserver", "locationObserver", "Lcom/mapbox/navigation/core/trip/session/LocationObserver;", "registerOffRouteObserver", "offRouteObserver", "Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;", "registerRoadObjectsOnRouteObserver", "roadObjectsOnRouteObserver", "Lcom/mapbox/navigation/core/trip/session/RoadObjectsOnRouteObserver;", "registerRouteProgressObserver", "routeProgressObserver", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "registerStateObserver", "stateObserver", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "registerVoiceInstructionsObserver", "voiceInstructionsObserver", "Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "setRoutes", "Lcom/mapbox/navigation/core/trip/session/NativeSetRouteResult;", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "Lcom/mapbox/navigation/core/SetRoutes;", "(Ljava/util/List;Lcom/mapbox/navigation/core/SetRoutes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.START, "withTripService", "withReplayEnabled", "stop", "unregisterAllBannerInstructionsObservers", "unregisterAllEHorizonObservers", "unregisterAllFallbackVersionsObservers", "unregisterAllLocationObservers", "unregisterAllOffRouteObservers", "unregisterAllRoadObjectsOnRouteObservers", "unregisterAllRouteProgressObservers", "unregisterAllStateObservers", "unregisterAllVoiceInstructionsObservers", "unregisterBannerInstructionsObserver", "unregisterEHorizonObserver", "unregisterFallbackVersionsObserver", "unregisterLocationObserver", "unregisterOffRouteObserver", "unregisterRoadObjectsOnRouteObserver", "unregisterRouteProgressObserver", "unregisterStateObserver", "unregisterVoiceInstructionsObserver", "updateLegIndex", "legIndex", "callback", "Lcom/mapbox/navigation/core/trip/session/LegIndexUpdatedCallback;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface TripSession {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void start$default(TripSession tripSession, boolean z6, boolean z7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i7 & 2) != 0) {
                z7 = false;
            }
            tripSession.start(z6, z7);
        }
    }

    @Nullable
    LocationMatcherResult getLocationMatcherResult();

    @Nullable
    Location getRawLocation();

    @Nullable
    RouteProgress getRouteProgress();

    @NotNull
    TripSessionState getState();

    @NotNull
    TripService getTripService();

    @Nullable
    Integer getZLevel();

    boolean isRunningWithForegroundService();

    void registerBannerInstructionsObserver(@NotNull BannerInstructionsObserver bannerInstructionsObserver);

    void registerEHorizonObserver(@NotNull EHorizonObserver eHorizonObserver);

    void registerFallbackVersionsObserver(@NotNull FallbackVersionsObserver fallbackVersionsObserver);

    void registerLocationObserver(@NotNull LocationObserver locationObserver);

    void registerOffRouteObserver(@NotNull OffRouteObserver offRouteObserver);

    void registerRoadObjectsOnRouteObserver(@NotNull RoadObjectsOnRouteObserver roadObjectsOnRouteObserver);

    void registerRouteProgressObserver(@NotNull RouteProgressObserver routeProgressObserver);

    void registerStateObserver(@NotNull TripSessionStateObserver stateObserver);

    void registerVoiceInstructionsObserver(@NotNull VoiceInstructionsObserver voiceInstructionsObserver);

    @Nullable
    Object setRoutes(@NotNull List<NavigationRoute> list, @NotNull SetRoutes setRoutes, @NotNull Continuation<? super NativeSetRouteResult> continuation);

    void start(boolean withTripService, boolean withReplayEnabled);

    void stop();

    void unregisterAllBannerInstructionsObservers();

    void unregisterAllEHorizonObservers();

    void unregisterAllFallbackVersionsObservers();

    void unregisterAllLocationObservers();

    void unregisterAllOffRouteObservers();

    void unregisterAllRoadObjectsOnRouteObservers();

    void unregisterAllRouteProgressObservers();

    void unregisterAllStateObservers();

    void unregisterAllVoiceInstructionsObservers();

    void unregisterBannerInstructionsObserver(@NotNull BannerInstructionsObserver bannerInstructionsObserver);

    void unregisterEHorizonObserver(@NotNull EHorizonObserver eHorizonObserver);

    void unregisterFallbackVersionsObserver(@NotNull FallbackVersionsObserver fallbackVersionsObserver);

    void unregisterLocationObserver(@NotNull LocationObserver locationObserver);

    void unregisterOffRouteObserver(@NotNull OffRouteObserver offRouteObserver);

    void unregisterRoadObjectsOnRouteObserver(@NotNull RoadObjectsOnRouteObserver roadObjectsOnRouteObserver);

    void unregisterRouteProgressObserver(@NotNull RouteProgressObserver routeProgressObserver);

    void unregisterStateObserver(@NotNull TripSessionStateObserver stateObserver);

    void unregisterVoiceInstructionsObserver(@NotNull VoiceInstructionsObserver voiceInstructionsObserver);

    void updateLegIndex(int legIndex, @NotNull LegIndexUpdatedCallback callback);
}
