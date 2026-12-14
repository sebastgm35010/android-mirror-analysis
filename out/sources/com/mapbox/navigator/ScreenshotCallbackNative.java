package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class ScreenshotCallbackNative implements ScreenshotCallback {
    private long peer;

    private static class ScreenshotCallbackPeerCleaner implements Runnable {
        private long peer;

        public ScreenshotCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScreenshotCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private ScreenshotCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ScreenshotCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.ScreenshotCallback
    public native void run(@Nullable ScreenshotFormat screenshotFormat);
}
