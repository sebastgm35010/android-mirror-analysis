package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class RouteRefreshControllerInterfaceNative implements RouteRefreshControllerInterface {
    protected long peer;

    private static class RouteRefreshControllerInterfacePeerCleaner implements Runnable {
        private long peer;

        public RouteRefreshControllerInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouteRefreshControllerInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public RouteRefreshControllerInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouteRefreshControllerInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouteRefreshControllerInterface
    public native void addObserver(@NonNull RouteRefreshObserver routeRefreshObserver);

    @Override // com.mapbox.navigator.RouteRefreshControllerInterface
    public native void removeAllObservers();

    @Override // com.mapbox.navigator.RouteRefreshControllerInterface
    public native void removeObserver(@NonNull RouteRefreshObserver routeRefreshObserver);
}
