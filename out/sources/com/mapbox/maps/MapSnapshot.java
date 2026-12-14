package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class MapSnapshot implements MapSnapshotInterface {
    protected long peer;

    private static class MapSnapshotPeerCleaner implements Runnable {
        private long peer;

        public MapSnapshotPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapSnapshot.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    protected MapSnapshot(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MapSnapshotPeerCleaner(j7));
    }

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NonNull
    public native List<String> attributions();

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NonNull
    public native Point coordinate(@NonNull ScreenCoordinate screenCoordinate);

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NonNull
    public native Image image();

    @Override // com.mapbox.maps.MapSnapshotInterface
    @NonNull
    public native ScreenCoordinate screenCoordinate(@NonNull Point point);
}
