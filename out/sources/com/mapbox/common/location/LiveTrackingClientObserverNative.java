package com.mapbox.common.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class LiveTrackingClientObserverNative implements LiveTrackingClientObserver {
    protected long peer;

    private static class LiveTrackingClientObserverPeerCleaner implements Runnable {
        private long peer;

        public LiveTrackingClientObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            LiveTrackingClientObserverNative.cleanNativePeer(this.peer);
        }
    }

    public LiveTrackingClientObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new LiveTrackingClientObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.location.LiveTrackingClientObserver
    public native void onLiveTrackingStateChanged(@NonNull LiveTrackingState liveTrackingState, @Nullable LocationError locationError);

    @Override // com.mapbox.common.location.LiveTrackingClientObserver
    public native void onLocationUpdateReceived(@NonNull Expected<LocationError, List<Location>> expected);
}
