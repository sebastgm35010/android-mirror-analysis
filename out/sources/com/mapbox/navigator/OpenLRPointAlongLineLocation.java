package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.navigator.match.openlr.Orientation;
import com.mapbox.navigator.match.openlr.SideOfRoad;

/* JADX INFO: loaded from: classes5.dex */
public class OpenLRPointAlongLineLocation implements OpenLRPointAlongLineLocationInterface {
    protected long peer;

    private static class OpenLRPointAlongLineLocationPeerCleaner implements Runnable {
        private long peer;

        public OpenLRPointAlongLineLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenLRPointAlongLineLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected OpenLRPointAlongLineLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new OpenLRPointAlongLineLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.OpenLRPointAlongLineLocationInterface
    @NonNull
    public native Point getCoordinate();

    @Override // com.mapbox.navigator.OpenLRPointAlongLineLocationInterface
    @NonNull
    public native Orientation getOrientation();

    @Override // com.mapbox.navigator.OpenLRPointAlongLineLocationInterface
    @NonNull
    public native GraphPosition getPosition();

    @Override // com.mapbox.navigator.OpenLRPointAlongLineLocationInterface
    @NonNull
    public native SideOfRoad getSideOfRoad();
}
