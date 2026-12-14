package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* JADX INFO: loaded from: classes3.dex */
final class MapSnapshotter extends CameraManager implements MapSnapshotterInterface {

    private static class MapSnapshotterPeerCleaner implements Runnable {
        private long peer;

        public MapSnapshotterPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapSnapshotter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public MapSnapshotter(@NonNull MapSnapshotOptions mapSnapshotOptions) {
        super(0L);
        initialize(mapSnapshotOptions);
    }

    protected static native void cleanNativePeer(long j7);

    private native void initialize(@NonNull MapSnapshotOptions mapSnapshotOptions);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MapSnapshotterPeerCleaner(j7));
    }

    @Override // com.mapbox.maps.MapSnapshotterInterface
    public native void cancel();

    @Override // com.mapbox.maps.MapSnapshotterInterface
    @Nullable
    public native Double getElevation(@NonNull Point point);

    @Override // com.mapbox.maps.MapSnapshotterInterface
    @NonNull
    public native Size getSize();

    @Override // com.mapbox.maps.MapSnapshotterInterface
    @Deprecated
    public native boolean isInTileMode();

    @Override // com.mapbox.maps.MapSnapshotterInterface
    public native void reduceMemoryUse();

    @Override // com.mapbox.maps.MapSnapshotterInterface
    public native void setSize(@NonNull Size size);

    @Override // com.mapbox.maps.MapSnapshotterInterface
    @Deprecated
    public native void setTileMode(boolean z6);

    @Override // com.mapbox.maps.MapSnapshotterInterface
    public native void start(@NonNull SnapshotCompleteCallback snapshotCompleteCallback);

    protected MapSnapshotter(long j7) {
        super(0L);
        setPeer(j7);
    }
}
