package com.mapbox.navigator;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class ResetCallbackNative implements ResetCallback {
    private long peer;

    private static class ResetCallbackPeerCleaner implements Runnable {
        private long peer;

        public ResetCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResetCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private ResetCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ResetCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.ResetCallback
    public native void run();
}
