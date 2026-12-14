package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes3.dex */
final class ElevationDataNative implements ElevationData {
    protected long peer;

    private static class ElevationDataPeerCleaner implements Runnable {
        private long peer;

        public ElevationDataPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ElevationDataNative.cleanNativePeer(this.peer);
        }
    }

    public ElevationDataNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ElevationDataPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.maps.ElevationData
    @Nullable
    public native Double getElevation(@NonNull Point point);

    @Override // com.mapbox.maps.ElevationData
    public native double getTerrainExaggeration();
}
