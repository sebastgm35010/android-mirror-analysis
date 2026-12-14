package com.mapbox.search.internal.bindgen;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes7.dex */
final class VoidCallbackNative implements VoidCallback {
    private long peer;

    private static class VoidCallbackPeerCleaner implements Runnable {
        private long peer;

        public VoidCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            VoidCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private VoidCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new VoidCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.search.internal.bindgen.VoidCallback
    public native void run();
}
