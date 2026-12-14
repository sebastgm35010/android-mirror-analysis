package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class RouteAlternativesObserverNative implements RouteAlternativesObserver {
    protected long peer;

    private static class RouteAlternativesObserverPeerCleaner implements Runnable {
        private long peer;

        public RouteAlternativesObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouteAlternativesObserverNative.cleanNativePeer(this.peer);
        }
    }

    public RouteAlternativesObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouteAlternativesObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouteAlternativesObserver
    public native void onError(@NonNull String str);

    @Override // com.mapbox.navigator.RouteAlternativesObserver
    @Deprecated
    public native void onOnlinePrimaryRouteAvailable(@NonNull RouteInterface routeInterface);

    @Override // com.mapbox.navigator.RouteAlternativesObserver
    @Deprecated
    public native void onRouteAlternativesChanged(@NonNull List<RouteAlternative> list, @NonNull List<RouteAlternative> list2);

    @Override // com.mapbox.navigator.RouteAlternativesObserver
    public native void onRouteAlternativesUpdated(@Nullable RouteInterface routeInterface, @NonNull List<RouteAlternative> list, @NonNull List<RouteAlternative> list2);
}
