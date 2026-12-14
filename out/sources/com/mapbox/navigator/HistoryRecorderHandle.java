package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class HistoryRecorderHandle implements HistoryRecorderHandleInterface {
    protected long peer;

    private static class HistoryRecorderHandlePeerCleaner implements Runnable {
        private long peer;

        public HistoryRecorderHandlePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            HistoryRecorderHandle.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected HistoryRecorderHandle(long j7) {
        setPeer(j7);
    }

    @Nullable
    public static native HistoryRecorderHandle build(@NonNull String str, @NonNull ConfigHandle configHandle);

    @Nullable
    public static native HistoryRecorderHandle buildCompositeRecorder(@NonNull List<HistoryRecorderHandle> list);

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new HistoryRecorderHandlePeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.HistoryRecorderHandleInterface
    public native void pushHistory(@NonNull String str, @NonNull String str2);

    @Override // com.mapbox.navigator.HistoryRecorderHandleInterface
    public native void startRecording();

    @Override // com.mapbox.navigator.HistoryRecorderHandleInterface
    public native void stopRecording(@NonNull DumpHistoryCallback dumpHistoryCallback);
}
