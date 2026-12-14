package com.mapbox.navigation.core.internal;

import androidx.annotation.UiThread;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/internal/HistoryRecordingStateChangeObserver;", "", "onShouldCancelRecording", "", "state", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "onShouldStartRecording", "onShouldStopRecording", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public interface HistoryRecordingStateChangeObserver {
    void onShouldCancelRecording(@NotNull HistoryRecordingSessionState state);

    void onShouldStartRecording(@NotNull HistoryRecordingSessionState state);

    void onShouldStopRecording(@NotNull HistoryRecordingSessionState state);
}
