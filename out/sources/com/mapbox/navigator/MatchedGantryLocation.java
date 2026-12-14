package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MatchedGantryLocation implements MatchedGantryLocationInterface {
    protected long peer;

    private static class MatchedGantryLocationPeerCleaner implements Runnable {
        private long peer;

        public MatchedGantryLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MatchedGantryLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected MatchedGantryLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MatchedGantryLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.MatchedGantryLocationInterface
    @NonNull
    public native List<Position> getPositions();

    @Override // com.mapbox.navigator.MatchedGantryLocationInterface
    @NonNull
    public native Geometry getShape();
}
