package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class FeatureTelemetryCountersV2Test {
    protected long peer;

    private static class FeatureTelemetryCountersV2TestPeerCleaner implements Runnable {
        private long peer;

        public FeatureTelemetryCountersV2TestPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            FeatureTelemetryCountersV2Test.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected FeatureTelemetryCountersV2Test(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native HashMap<String, Integer> moveCounters();

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new FeatureTelemetryCountersV2TestPeerCleaner(j7));
    }
}
