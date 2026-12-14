package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
final class RoadObjectMatcherListenerNative implements RoadObjectMatcherListener {
    protected long peer;

    private static class RoadObjectMatcherListenerPeerCleaner implements Runnable {
        private long peer;

        public RoadObjectMatcherListenerPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoadObjectMatcherListenerNative.cleanNativePeer(this.peer);
        }
    }

    public RoadObjectMatcherListenerNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RoadObjectMatcherListenerPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RoadObjectMatcherListener
    public native void onMatchingCancelled(@NonNull String str);

    @Override // com.mapbox.navigator.RoadObjectMatcherListener
    public native void onRoadObjectMatched(@NonNull Expected<RoadObjectMatcherError, RoadObject> expected);
}
