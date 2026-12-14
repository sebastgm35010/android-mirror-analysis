package com.mapbox.navigator;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class UpdateLocationCallbackNative implements UpdateLocationCallback {
    private long peer;

    private static class UpdateLocationCallbackPeerCleaner implements Runnable {
        private long peer;

        public UpdateLocationCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            UpdateLocationCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private UpdateLocationCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new UpdateLocationCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.UpdateLocationCallback
    public native void run(boolean z6);
}
