package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;

/* JADX INFO: loaded from: classes7.dex */
public class DistanceCalculator implements DistanceCalculatorInterface {
    protected long peer;

    private static class DistanceCalculatorPeerCleaner implements Runnable {
        private long peer;

        public DistanceCalculatorPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            DistanceCalculator.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public DistanceCalculator(double d7) {
        initialize(d7);
    }

    protected static native void cleanNativePeer(long j7);

    public static native double distanceOnSphere(@NonNull Point point, @NonNull Point point2);

    private native void initialize(double d7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new DistanceCalculatorPeerCleaner(j7));
    }

    @Override // com.mapbox.search.internal.bindgen.DistanceCalculatorInterface
    public native double distance(@NonNull Point point, @NonNull Point point2);

    protected DistanceCalculator(long j7) {
        setPeer(j7);
    }
}
