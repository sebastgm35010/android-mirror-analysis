package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RoadObjectsStore implements RoadObjectsStoreInterface {
    protected long peer;

    private static class RoadObjectsStorePeerCleaner implements Runnable {
        private long peer;

        public RoadObjectsStorePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoadObjectsStore.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected RoadObjectsStore(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new RoadObjectsStorePeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    public native void addCustomRoadObject(@NonNull RoadObject roadObject);

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    public native void addObserver(@NonNull RoadObjectsStoreObserver roadObjectsStoreObserver);

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    @NonNull
    public native HashMap<String, RoadObjectEdgeLocation> get(long j7);

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    @Nullable
    public native RoadObject getRoadObject(@NonNull String str);

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    @NonNull
    public native List<String> getRoadObjectIdsByEdgeIds(@NonNull List<Long> list);

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    public native boolean hasObservers();

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    public native void removeAllCustomRoadObjects();

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    public native void removeCustomRoadObject(@NonNull String str);

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    public native void removeCustomRoadObjects(@NonNull List<String> list);

    @Override // com.mapbox.navigator.RoadObjectsStoreInterface
    public native void removeObserver(@NonNull RoadObjectsStoreObserver roadObjectsStoreObserver);
}
