package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class BLEServiceNative implements BLEService {
    protected long peer;

    private static class BLEServicePeerCleaner implements Runnable {
        private long peer;

        public BLEServicePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            BLEServiceNative.cleanNativePeer(this.peer);
        }
    }

    public BLEServiceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new BLEServicePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.BLEService
    public native int registerScanResultCallback(@NonNull ScanResultCallback scanResultCallback);

    @Override // com.mapbox.navigator.BLEService
    public native void unregisterCallback(int i7);
}
