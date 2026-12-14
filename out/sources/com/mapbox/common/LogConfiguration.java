package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
public final class LogConfiguration {
    protected long peer;

    private static class LogConfigurationPeerCleaner implements Runnable {
        private long peer;

        public LogConfigurationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            LogConfiguration.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected LogConfiguration(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @Nullable
    public static native LoggingLevel getLoggingLevel();

    @Nullable
    public static native LoggingLevel getLoggingLevel(@NonNull String str);

    public static native void registerLogWriterBackend(@Nullable LogWriterBackend logWriterBackend);

    public static native void resetLoggingLevel(@NonNull String str);

    public static native void setLoggingLevel(@Nullable LoggingLevel loggingLevel);

    public static native void setLoggingLevel(@NonNull String str, @Nullable LoggingLevel loggingLevel);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new LogConfigurationPeerCleaner(j7));
    }
}
