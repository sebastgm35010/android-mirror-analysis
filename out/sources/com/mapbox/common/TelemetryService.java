package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
public final class TelemetryService {
    protected long peer;

    private static class TelemetryServicePeerCleaner implements Runnable {
        private long peer;

        public TelemetryServicePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            TelemetryService.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected TelemetryService(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native TelemetryService getOrCreate(@NonNull EventsServerOptions eventsServerOptions);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new TelemetryServicePeerCleaner(j7));
    }

    public native void flush(@Nullable FlushOperationResultCallback flushOperationResultCallback);
}
