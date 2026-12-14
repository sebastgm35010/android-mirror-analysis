package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
public final class FeatureTelemetryCountersV2 {
    protected long peer;

    private static class FeatureTelemetryCountersV2PeerCleaner implements Runnable {
        private long peer;

        public FeatureTelemetryCountersV2PeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            FeatureTelemetryCountersV2.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected FeatureTelemetryCountersV2(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    public static native void increment(@NonNull String str);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new FeatureTelemetryCountersV2PeerCleaner(j7));
    }
}
