package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;

/* JADX INFO: loaded from: classes5.dex */
public class RouteAlertLocation implements RouteAlertLocationInterface {
    protected long peer;

    private static class RouteAlertLocationPeerCleaner implements Runnable {
        private long peer;

        public RouteAlertLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouteAlertLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected RouteAlertLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new RouteAlertLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.RouteAlertLocationInterface
    @NonNull
    public native Geometry getShape();
}
