package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class RerouteObserverNative implements RerouteObserver {
    protected long peer;

    private static class RerouteObserverPeerCleaner implements Runnable {
        private long peer;

        public RerouteObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RerouteObserverNative.cleanNativePeer(this.peer);
        }
    }

    public RerouteObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RerouteObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RerouteObserver
    public native void onRerouteCancelled();

    @Override // com.mapbox.navigator.RerouteObserver
    public native boolean onRerouteDetected(@NonNull String str);

    @Override // com.mapbox.navigator.RerouteObserver
    public native void onRerouteFailed(@NonNull RerouteError rerouteError);

    @Override // com.mapbox.navigator.RerouteObserver
    public native void onRerouteReceived(@NonNull String str, @NonNull String str2, @NonNull RouterOrigin routerOrigin);

    @Override // com.mapbox.navigator.RerouteObserver
    public native void onSwitchToAlternative(@NonNull RouteInterface routeInterface);
}
