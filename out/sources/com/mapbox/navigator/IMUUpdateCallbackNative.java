package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class IMUUpdateCallbackNative implements IMUUpdateCallback {
    private long peer;

    private static class IMUUpdateCallbackPeerCleaner implements Runnable {
        private long peer;

        public IMUUpdateCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            IMUUpdateCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private IMUUpdateCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new IMUUpdateCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.IMUUpdateCallback
    public native void run(@NonNull MotionData motionData);
}
