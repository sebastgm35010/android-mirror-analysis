package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
class Log {
    protected long peer;

    private static class LogPeerCleaner implements Runnable {
        private long peer;

        public LogPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected Log(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    public static native void debug(@NonNull String str, @Nullable String str2);

    public static native void error(@NonNull String str, @Nullable String str2);

    public static native void info(@NonNull String str, @Nullable String str2);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new LogPeerCleaner(j7));
    }

    public static native void warning(@NonNull String str, @Nullable String str2);
}
