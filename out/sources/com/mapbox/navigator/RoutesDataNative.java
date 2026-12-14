package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class RoutesDataNative implements RoutesData {
    protected long peer;

    private static class RoutesDataPeerCleaner implements Runnable {
        private long peer;

        public RoutesDataPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoutesDataNative.cleanNativePeer(this.peer);
        }
    }

    public RoutesDataNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RoutesDataPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RoutesData
    @NonNull
    public native List<RouteAlternative> alternativeRoutes();

    @Override // com.mapbox.navigator.RoutesData
    @NonNull
    public native RouteInterface primaryRoute();
}
