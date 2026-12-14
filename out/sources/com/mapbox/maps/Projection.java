package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class Projection {
    protected long peer;

    private static class ProjectionPeerCleaner implements Runnable {
        private long peer;

        public ProjectionPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Projection.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    protected Projection(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    public static native Point coordinateForProjectedMeters(ProjectedMeters projectedMeters);

    public static native double getMetersPerPixelAtLatitude(double d7, double d8);

    public static native MercatorCoordinate project(Point point, double d7);

    public static native ProjectedMeters projectedMetersForCoordinate(Point point);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new ProjectionPeerCleaner(j7));
    }

    public static native Point unproject(MercatorCoordinate mercatorCoordinate, double d7);
}
