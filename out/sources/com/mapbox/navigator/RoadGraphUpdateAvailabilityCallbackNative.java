package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class RoadGraphUpdateAvailabilityCallbackNative implements RoadGraphUpdateAvailabilityCallback {
    private long peer;

    private static class RoadGraphUpdateAvailabilityCallbackPeerCleaner implements Runnable {
        private long peer;

        public RoadGraphUpdateAvailabilityCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoadGraphUpdateAvailabilityCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RoadGraphUpdateAvailabilityCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RoadGraphUpdateAvailabilityCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RoadGraphUpdateAvailabilityCallback
    public native void run(boolean z6, @Nullable RoadGraphVersionInfo roadGraphVersionInfo);
}
