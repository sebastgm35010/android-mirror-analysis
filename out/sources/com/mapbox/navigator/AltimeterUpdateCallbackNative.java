package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class AltimeterUpdateCallbackNative implements AltimeterUpdateCallback {
    private long peer;

    private static class AltimeterUpdateCallbackPeerCleaner implements Runnable {
        private long peer;

        public AltimeterUpdateCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            AltimeterUpdateCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private AltimeterUpdateCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new AltimeterUpdateCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.AltimeterUpdateCallback
    public native void run(@NonNull AltimeterData altimeterData);
}
