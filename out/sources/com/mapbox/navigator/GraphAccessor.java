package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GraphAccessor implements GraphAccessorInterface {
    protected long peer;

    private static class GraphAccessorPeerCleaner implements Runnable {
        private long peer;

        public GraphAccessorPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            GraphAccessor.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public GraphAccessor(@NonNull CacheHandle cacheHandle) {
        initialize(cacheHandle);
    }

    protected static native void cleanNativePeer(long j7);

    private native void initialize(@NonNull CacheHandle cacheHandle);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new GraphAccessorPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.GraphAccessorInterface
    @Nullable
    public native EdgeAdasAttributes getAdasAttributes(long j7);

    @Override // com.mapbox.navigator.GraphAccessorInterface
    @Nullable
    public native EdgeMetadata getEdgeMetadata(long j7);

    @Override // com.mapbox.navigator.GraphAccessorInterface
    @Nullable
    public native List<Point> getEdgeShape(long j7);

    @Override // com.mapbox.navigator.GraphAccessorInterface
    @Nullable
    public native List<Point> getPathShape(@NonNull GraphPath graphPath);

    @Override // com.mapbox.navigator.GraphAccessorInterface
    @Nullable
    public native Point getPositionCoordinate(@NonNull GraphPosition graphPosition);

    protected GraphAccessor(long j7) {
        setPeer(j7);
    }
}
