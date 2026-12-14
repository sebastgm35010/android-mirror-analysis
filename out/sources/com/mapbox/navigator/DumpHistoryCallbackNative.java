package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class DumpHistoryCallbackNative implements DumpHistoryCallback {
    private long peer;

    private static class DumpHistoryCallbackPeerCleaner implements Runnable {
        private long peer;

        public DumpHistoryCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            DumpHistoryCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private DumpHistoryCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new DumpHistoryCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.DumpHistoryCallback
    public native void run(@Nullable String str);
}
