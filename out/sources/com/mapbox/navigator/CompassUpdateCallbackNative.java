package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class CompassUpdateCallbackNative implements CompassUpdateCallback {
    private long peer;

    private static class CompassUpdateCallbackPeerCleaner implements Runnable {
        private long peer;

        public CompassUpdateCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            CompassUpdateCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private CompassUpdateCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new CompassUpdateCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.CompassUpdateCallback
    public native void run(@NonNull CompassData compassData);
}
