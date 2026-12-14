package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface HistoryRecorderHandleInterface {
    void pushHistory(@NonNull String str, @NonNull String str2);

    void startRecording();

    void stopRecording(@NonNull DumpHistoryCallback dumpHistoryCallback);
}
