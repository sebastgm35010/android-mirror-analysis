package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes7.dex */
final class FeedbackEventCallbackNative implements FeedbackEventCallback {
    private long peer;

    private static class FeedbackEventCallbackPeerCleaner implements Runnable {
        private long peer;

        public FeedbackEventCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            FeedbackEventCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private FeedbackEventCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new FeedbackEventCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.search.internal.bindgen.FeedbackEventCallback
    public native void run(@NonNull String str);
}
