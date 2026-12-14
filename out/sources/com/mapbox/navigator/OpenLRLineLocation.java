package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;

/* JADX INFO: loaded from: classes5.dex */
public class OpenLRLineLocation implements OpenLRLineLocationInterface {
    protected long peer;

    private static class OpenLRLineLocationPeerCleaner implements Runnable {
        private long peer;

        public OpenLRLineLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenLRLineLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected OpenLRLineLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new OpenLRLineLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.OpenLRLineLocationInterface
    @NonNull
    public native GraphPath getPath();

    @Override // com.mapbox.navigator.OpenLRLineLocationInterface
    @NonNull
    public native Geometry getShape();
}
