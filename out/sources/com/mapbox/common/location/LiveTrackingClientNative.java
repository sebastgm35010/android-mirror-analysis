package com.mapbox.common.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Value;

/* JADX INFO: loaded from: classes5.dex */
final class LiveTrackingClientNative implements LiveTrackingClient {
    protected long peer;

    private static class LiveTrackingClientPeerCleaner implements Runnable {
        private long peer;

        public LiveTrackingClientPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            LiveTrackingClientNative.cleanNativePeer(this.peer);
        }
    }

    public LiveTrackingClientNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new LiveTrackingClientPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.location.LiveTrackingClient
    public native void flush();

    @Override // com.mapbox.common.location.LiveTrackingClient
    @Nullable
    public native Value getActiveSettings();

    @Override // com.mapbox.common.location.LiveTrackingClient
    @NonNull
    public native String getName();

    @Override // com.mapbox.common.location.LiveTrackingClient
    @NonNull
    public native LiveTrackingState getState();

    @Override // com.mapbox.common.location.LiveTrackingClient
    public native void registerObserver(@NonNull LiveTrackingClientObserver liveTrackingClientObserver);

    @Override // com.mapbox.common.location.LiveTrackingClient
    public native void start(@Nullable Value value, @NonNull LocationClientStartStopCallback locationClientStartStopCallback);

    @Override // com.mapbox.common.location.LiveTrackingClient
    public native void stop(@NonNull LocationClientStartStopCallback locationClientStartStopCallback);

    @Override // com.mapbox.common.location.LiveTrackingClient
    public native void unregisterObserver(@NonNull LiveTrackingClientObserver liveTrackingClientObserver);
}
