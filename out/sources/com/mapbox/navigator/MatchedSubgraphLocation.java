package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MatchedSubgraphLocation implements MatchedSubgraphLocationInterface {
    protected long peer;

    private static class MatchedSubgraphLocationPeerCleaner implements Runnable {
        private long peer;

        public MatchedSubgraphLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MatchedSubgraphLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected MatchedSubgraphLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MatchedSubgraphLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.MatchedSubgraphLocationInterface
    @NonNull
    public native HashMap<Long, SubgraphEdge> getEdges();

    @Override // com.mapbox.navigator.MatchedSubgraphLocationInterface
    @NonNull
    public native List<Position> getEnters();

    @Override // com.mapbox.navigator.MatchedSubgraphLocationInterface
    @NonNull
    public native List<Position> getExits();

    @Override // com.mapbox.navigator.MatchedSubgraphLocationInterface
    @NonNull
    public native Geometry getShape();
}
