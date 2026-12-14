package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class ScanResultCallbackNative implements ScanResultCallback {
    private long peer;

    private static class ScanResultCallbackPeerCleaner implements Runnable {
        private long peer;

        public ScanResultCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScanResultCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private ScanResultCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ScanResultCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.ScanResultCallback
    public native void run(@NonNull ScanResult scanResult);
}
