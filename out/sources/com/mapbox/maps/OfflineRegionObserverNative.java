package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class OfflineRegionObserverNative implements OfflineRegionObserver {
    protected long peer;

    private static class OfflineRegionObserverPeerCleaner implements Runnable {
        private long peer;

        public OfflineRegionObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineRegionObserverNative.cleanNativePeer(this.peer);
        }
    }

    public OfflineRegionObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new OfflineRegionObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.maps.OfflineRegionObserver
    public native void mapboxTileCountLimitExceeded(long j7);

    @Override // com.mapbox.maps.OfflineRegionObserver
    public native void responseError(@NonNull ResponseError responseError);

    @Override // com.mapbox.maps.OfflineRegionObserver
    public native void statusChanged(@NonNull OfflineRegionStatus offlineRegionStatus);
}
