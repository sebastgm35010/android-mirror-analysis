package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes7.dex */
final class OfflineIndexObserverNative implements OfflineIndexObserver {
    protected long peer;

    private static class OfflineIndexObserverPeerCleaner implements Runnable {
        private long peer;

        public OfflineIndexObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineIndexObserverNative.cleanNativePeer(this.peer);
        }
    }

    public OfflineIndexObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new OfflineIndexObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.search.internal.bindgen.OfflineIndexObserver
    public native void onError(@NonNull OfflineIndexError offlineIndexError);

    @Override // com.mapbox.search.internal.bindgen.OfflineIndexObserver
    public native void onIndexChanged(@NonNull OfflineIndexChangeEvent offlineIndexChangeEvent);
}
