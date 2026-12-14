package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MatchedPolygonLocation implements MatchedPolygonLocationInterface {
    protected long peer;

    private static class MatchedPolygonLocationPeerCleaner implements Runnable {
        private long peer;

        public MatchedPolygonLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MatchedPolygonLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected MatchedPolygonLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MatchedPolygonLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.MatchedPolygonLocationInterface
    @NonNull
    public native List<Position> getEntries();

    @Override // com.mapbox.navigator.MatchedPolygonLocationInterface
    @NonNull
    public native List<Position> getExits();

    @Override // com.mapbox.navigator.MatchedPolygonLocationInterface
    @NonNull
    public native Geometry getShape();
}
