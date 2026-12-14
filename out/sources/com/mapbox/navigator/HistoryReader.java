package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class HistoryReader implements HistoryReaderInterface {
    protected long peer;

    private static class HistoryReaderPeerCleaner implements Runnable {
        private long peer;

        public HistoryReaderPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            HistoryReader.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public HistoryReader(@NonNull String str) {
        initialize(str);
    }

    protected static native void cleanNativePeer(long j7);

    private native void initialize(@NonNull String str);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new HistoryReaderPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.HistoryReaderInterface
    @Nullable
    public native HistoryRecord next();

    protected HistoryReader(long j7) {
        setPeer(j7);
    }
}
