package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;

/* JADX INFO: loaded from: classes5.dex */
public class MatchedPolylineLocation implements MatchedPolylineLocationInterface {
    protected long peer;

    private static class MatchedPolylineLocationPeerCleaner implements Runnable {
        private long peer;

        public MatchedPolylineLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MatchedPolylineLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected MatchedPolylineLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MatchedPolylineLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.MatchedPolylineLocationInterface
    @Nullable
    public native MatchedPolylinePart getMatchedPart();

    @Override // com.mapbox.navigator.MatchedPolylineLocationInterface
    @NonNull
    public native GraphPath getPath();

    @Override // com.mapbox.navigator.MatchedPolylineLocationInterface
    @NonNull
    public native Geometry getShape();
}
