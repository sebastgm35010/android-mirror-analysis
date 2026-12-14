package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RoadObjectMatcher implements RoadObjectMatcherInterface {
    protected long peer;

    private static class RoadObjectMatcherPeerCleaner implements Runnable {
        private long peer;

        public RoadObjectMatcherPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoadObjectMatcher.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RoadObjectMatcher(@NonNull CacheHandle cacheHandle) {
        initialize(cacheHandle);
    }

    protected static native void cleanNativePeer(long j7);

    private native void initialize(@NonNull CacheHandle cacheHandle);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new RoadObjectMatcherPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void cancel(@NonNull List<String> list);

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void cancelAll();

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void matchGantries(@NonNull List<MatchableGeometry> list, @NonNull MatchingOptions matchingOptions);

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void matchOpenLRs(@NonNull List<MatchableOpenLr> list, @NonNull MatchingOptions matchingOptions);

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void matchPoints(@NonNull List<MatchablePoint> list, @NonNull MatchingOptions matchingOptions);

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void matchPolygons(@NonNull List<MatchableGeometry> list, @NonNull MatchingOptions matchingOptions);

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void matchPolylines(@NonNull List<MatchableGeometry> list, @NonNull MatchingOptions matchingOptions);

    @Override // com.mapbox.navigator.RoadObjectMatcherInterface
    public native void setListener(@Nullable RoadObjectMatcherListener roadObjectMatcherListener);

    protected RoadObjectMatcher(long j7) {
        setPeer(j7);
    }
}
