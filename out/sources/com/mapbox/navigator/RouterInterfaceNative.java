package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class RouterInterfaceNative implements RouterInterface {
    protected long peer;

    private static class RouterInterfacePeerCleaner implements Runnable {
        private long peer;

        public RouterInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouterInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public RouterInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouterInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouterInterface
    public native void cancelAll();

    @Override // com.mapbox.navigator.RouterInterface
    public native void cancelRouteRefreshRequest(long j7);

    @Override // com.mapbox.navigator.RouterInterface
    public native void cancelRouteRequest(long j7);

    @Override // com.mapbox.navigator.RouterInterface
    @Deprecated
    public native long getRoute(@NonNull String str, @NonNull GetRouteOptions getRouteOptions, @NonNull RouterCallback routerCallback);

    @Override // com.mapbox.navigator.RouterInterface
    public native long getRoute(@NonNull String str, @NonNull GetRouteOptions getRouteOptions, @NonNull RouterDataRefCallback routerDataRefCallback);

    @Override // com.mapbox.navigator.RouterInterface
    public native long getRouteRefresh(@NonNull RouteRefreshOptions routeRefreshOptions, @NonNull RouterRefreshCallback routerRefreshCallback);
}
