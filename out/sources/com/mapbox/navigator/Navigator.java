package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.TileStore;
import com.mapbox.common.TilesetDescriptor;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Navigator implements NavigatorInterface {
    protected long peer;

    private static class NavigatorPeerCleaner implements Runnable {
        private long peer;

        public NavigatorPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Navigator.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public Navigator(@NonNull ConfigHandle configHandle, @NonNull CacheHandle cacheHandle, @Nullable HistoryRecorderHandle historyRecorderHandle, @Nullable RouterInterface routerInterface) {
        initialize(configHandle, cacheHandle, historyRecorderHandle, routerInterface);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native String getUserAgentFragment();

    private native void initialize(@NonNull ConfigHandle configHandle, @NonNull CacheHandle cacheHandle, @Nullable HistoryRecorderHandle historyRecorderHandle, @Nullable RouterInterface routerInterface);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new NavigatorPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void addObserver(@NonNull NavigatorObserver navigatorObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void addRerouteObserver(@NonNull RerouteObserver rerouteObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void addRouteRefreshObserver(@NonNull RouteRefreshObserver routeRefreshObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void changeLeg(int i7, @NonNull ChangeLegCallback changeLegCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native ConfigHandle config();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native PredictiveCacheController createPredictiveCacheController(@NonNull TileStore tileStore, @NonNull PredictiveCacheControllerOptions predictiveCacheControllerOptions, @NonNull PredictiveLocationTrackerOptions predictiveLocationTrackerOptions);

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native PredictiveCacheController createPredictiveCacheController(@NonNull TileStore tileStore, @NonNull List<TilesetDescriptor> list, @NonNull PredictiveLocationTrackerOptions predictiveLocationTrackerOptions);

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native PredictiveCacheController createPredictiveCacheController(@NonNull PredictiveCacheControllerOptions predictiveCacheControllerOptions, @NonNull PredictiveLocationTrackerOptions predictiveLocationTrackerOptions);

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native PredictiveCacheController createPredictiveCacheController(@NonNull PredictiveLocationTrackerOptions predictiveLocationTrackerOptions);

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native Experimental getExperimental();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native RerouteControllerInterface getRerouteController();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native RerouteDetectorInterface getRerouteDetector();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native RouteAlternativesControllerInterface getRouteAlternativesController();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native Telemetry getTelemetry(@NonNull EventsMetadataInterface eventsMetadataInterface);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void pause();

    @Override // com.mapbox.navigator.NavigatorInterface
    @Deprecated
    public native void refreshRoute(@NonNull String str, @NonNull RefreshRouteCallback refreshRouteCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    @Deprecated
    public native void refreshRoute(@NonNull String str, @NonNull String str2, int i7, @NonNull RefreshRouteCallback refreshRouteCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    @Deprecated
    public native void refreshRoute(@NonNull String str, @NonNull String str2, @NonNull RefreshRouteCallback refreshRouteCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void removeObserver(@NonNull NavigatorObserver navigatorObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void removeRerouteObserver(@NonNull RerouteObserver rerouteObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void removeRouteRefreshObserver(@NonNull RouteRefreshObserver routeRefreshObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void reset(@NonNull ResetCallback resetCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void resetAdasisMessageCallback();

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void restoreNavigationSession(@NonNull NavigationSessionState navigationSessionState);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void resume();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native RoadObjectsStore roadObjectStore();

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setAdasisMessageCallback(@NonNull ADASISv2MessageCallback aDASISv2MessageCallback, @NonNull AdasisConfig adasisConfig);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setAlternativeRoutes(@NonNull List<RouteInterface> list, @NonNull SetAlternativeRoutesCallback setAlternativeRoutesCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setElectronicHorizonObserver(@Nullable ElectronicHorizonObserver electronicHorizonObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setElectronicHorizonOptions(@Nullable ElectronicHorizonOptions electronicHorizonOptions);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setFallbackVersionsObserver(@Nullable FallbackVersionsObserver fallbackVersionsObserver);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setRerouteController(@NonNull RerouteControllerInterface rerouteControllerInterface);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setRoutes(@Nullable SetRoutesParams setRoutesParams, @NonNull SetRoutesReason setRoutesReason, @NonNull SetRouteCallback setRouteCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void setRoutesData(@Nullable SetRoutesDataParams setRoutesDataParams, @NonNull SetRoutesReason setRoutesReason, @NonNull SetRouteCallback setRouteCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void shutdown();

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void startNavigationSession();

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void startRoutesRefresh(long j7, boolean z6);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void stopNavigationSession();

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void stopRoutesRefresh();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native NavigationSessionState storeNavigationSession();

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void updateExternalSensorData(@NonNull SensorData sensorData, @NonNull UpdateExternalSensorDataCallback updateExternalSensorDataCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    public native void updateLocation(@NonNull FixLocation fixLocation, @NonNull UpdateLocationCallback updateLocationCallback);

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public native String version();

    @Override // com.mapbox.navigator.NavigatorInterface
    @NonNull
    public /* bridge */ /* synthetic */ PredictiveCacheControllerInterface createPredictiveCacheController(@NonNull TileStore tileStore, @NonNull List list, @NonNull PredictiveLocationTrackerOptions predictiveLocationTrackerOptions) {
        return createPredictiveCacheController(tileStore, (List<TilesetDescriptor>) list, predictiveLocationTrackerOptions);
    }

    protected Navigator(long j7) {
        setPeer(j7);
    }
}
