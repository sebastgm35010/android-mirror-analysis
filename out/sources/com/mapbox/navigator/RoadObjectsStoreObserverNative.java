package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class RoadObjectsStoreObserverNative implements RoadObjectsStoreObserver {
    protected long peer;

    private static class RoadObjectsStoreObserverPeerCleaner implements Runnable {
        private long peer;

        public RoadObjectsStoreObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoadObjectsStoreObserverNative.cleanNativePeer(this.peer);
        }
    }

    public RoadObjectsStoreObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RoadObjectsStoreObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RoadObjectsStoreObserver
    public native void onRoadObjectAdded(@NonNull String str);

    @Override // com.mapbox.navigator.RoadObjectsStoreObserver
    public native void onRoadObjectRemoved(@NonNull String str);

    @Override // com.mapbox.navigator.RoadObjectsStoreObserver
    public native void onRoadObjectUpdated(@NonNull String str);
}
