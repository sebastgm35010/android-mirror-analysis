package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes5.dex */
final class IMUServiceNative implements IMUService {
    protected long peer;

    private static class IMUServicePeerCleaner implements Runnable {
        private long peer;

        public IMUServicePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            IMUServiceNative.cleanNativePeer(this.peer);
        }
    }

    public IMUServiceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new IMUServicePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.IMUService
    public native int registerAltimeterUpdateCallback(@NonNull AltimeterUpdateCallback altimeterUpdateCallback);

    @Override // com.mapbox.navigator.IMUService
    public native int registerCompassUpdateCallback(@NonNull CompassUpdateCallback compassUpdateCallback);

    @Override // com.mapbox.navigator.IMUService
    public native int registerIMUUpdateCallback(@NonNull IMUUpdateCallback iMUUpdateCallback);

    @Override // com.mapbox.navigator.IMUService
    public native void unregisterCallback(int i7);

    @Override // com.mapbox.navigator.IMUService
    public native void update(@NonNull Point point, @Nullable Float f7);
}
