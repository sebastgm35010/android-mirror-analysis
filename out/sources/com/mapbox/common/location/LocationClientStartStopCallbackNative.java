package com.mapbox.common.location;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class LocationClientStartStopCallbackNative implements LocationClientStartStopCallback {
    private long peer;

    private static class LocationClientStartStopCallbackPeerCleaner implements Runnable {
        private long peer;

        public LocationClientStartStopCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationClientStartStopCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private LocationClientStartStopCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new LocationClientStartStopCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.location.LocationClientStartStopCallback
    public native void run(@Nullable LocationError locationError);
}
