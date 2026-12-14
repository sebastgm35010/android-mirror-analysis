package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class GenerateEh360CallbackNative implements GenerateEh360Callback {
    private long peer;

    private static class GenerateEh360CallbackPeerCleaner implements Runnable {
        private long peer;

        public GenerateEh360CallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            GenerateEh360CallbackNative.cleanNativePeer(this.peer);
        }
    }

    private GenerateEh360CallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new GenerateEh360CallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.GenerateEh360Callback
    public native void run(@NonNull ElectronicHorizon360Graph electronicHorizon360Graph);
}
