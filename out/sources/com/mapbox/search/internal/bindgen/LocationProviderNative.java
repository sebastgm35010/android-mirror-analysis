package com.mapbox.search.internal.bindgen;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes7.dex */
final class LocationProviderNative implements LocationProvider {
    protected long peer;

    private static class LocationProviderPeerCleaner implements Runnable {
        private long peer;

        public LocationProviderPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationProviderNative.cleanNativePeer(this.peer);
        }
    }

    public LocationProviderNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new LocationProviderPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.search.internal.bindgen.LocationProvider
    @Nullable
    public native Point getLocation();

    @Override // com.mapbox.search.internal.bindgen.LocationProvider
    @Nullable
    public native LonLatBBox getViewport();
}
