package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class RouteAlternativesControllerInterfaceNative implements RouteAlternativesControllerInterface {
    protected long peer;

    private static class RouteAlternativesControllerInterfacePeerCleaner implements Runnable {
        private long peer;

        public RouteAlternativesControllerInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouteAlternativesControllerInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public RouteAlternativesControllerInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouteAlternativesControllerInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void addObserver(@NonNull RouteAlternativesObserver routeAlternativesObserver);

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void enableOnEmptyAlternativesRequest(boolean z6);

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void enableRequestAfterFork(boolean z6);

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void onEvDataUpdated(@NonNull HashMap<String, String> map);

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void refreshImmediately();

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void refreshImmediately(@NonNull RefreshAlternativesCallback refreshAlternativesCallback);

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void removeAllObservers();

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void removeObserver(@NonNull RouteAlternativesObserver routeAlternativesObserver);

    @Override // com.mapbox.navigator.RouteAlternativesControllerInterface
    public native void setRouteAlternativesOptions(@NonNull RouteAlternativesOptions routeAlternativesOptions);
}
