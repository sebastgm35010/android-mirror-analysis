package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class ExperimentalNative implements Experimental {
    protected long peer;

    private static class ExperimentalPeerCleaner implements Runnable {
        private long peer;

        public ExperimentalPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ExperimentalNative.cleanNativePeer(this.peer);
        }
    }

    public ExperimentalNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ExperimentalPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.Experimental
    public native void generateEh360(double d7, @NonNull GenerateEh360Callback generateEh360Callback);

    @Override // com.mapbox.navigator.Experimental
    @Nullable
    public native EdgeAdasAttributes getAdasAttributes(long j7);

    @Override // com.mapbox.navigator.Experimental
    public native void updateETCGateInfo(@NonNull ETCGateInfo eTCGateInfo);
}
