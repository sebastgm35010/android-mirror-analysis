package com.mapbox.navigator;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class ChangeLegCallbackNative implements ChangeLegCallback {
    private long peer;

    private static class ChangeLegCallbackPeerCleaner implements Runnable {
        private long peer;

        public ChangeLegCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChangeLegCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private ChangeLegCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ChangeLegCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.ChangeLegCallback
    public native void run(boolean z6);
}
