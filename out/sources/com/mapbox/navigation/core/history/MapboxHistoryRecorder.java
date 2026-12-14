package com.mapbox.navigation.core.history;

import com.mapbox.navigation.base.options.HistoryRecorderOptions;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.DumpHistoryCallback;
import com.mapbox.navigator.HistoryRecorderHandle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0002\b\u0013J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012J\u0016\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u0018\u001a\u00020\u0010J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", "", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "historyRecorderHandle", "Lcom/mapbox/navigator/HistoryRecorderHandle;", "(Lcom/mapbox/navigation/base/options/NavigationOptions;Lcom/mapbox/navigator/HistoryRecorderHandle;)V", "historyFiles", "Lcom/mapbox/navigation/core/history/HistoryFiles;", "getHistoryRecorderHandle$libnavigation_core_release", "()Lcom/mapbox/navigator/HistoryRecorderHandle;", "setHistoryRecorderHandle$libnavigation_core_release", "(Lcom/mapbox/navigator/HistoryRecorderHandle;)V", "historyRecorderOptions", "Lcom/mapbox/navigation/base/options/HistoryRecorderOptions;", "checkRecorderInitialized", "", "copilotFileDirectory", "", "copilotFileDirectory$libnavigation_core_release", "fileDirectory", "pushHistory", "eventType", "eventJson", "startRecording", "stopRecording", "result", "Lcom/mapbox/navigation/core/history/SaveHistoryCallback;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxHistoryRecorder {

    @NotNull
    private final HistoryFiles historyFiles;

    @Nullable
    private HistoryRecorderHandle historyRecorderHandle;

    @NotNull
    private final HistoryRecorderOptions historyRecorderOptions;

    public MapboxHistoryRecorder(@NotNull NavigationOptions navigationOptions, @Nullable HistoryRecorderHandle historyRecorderHandle) {
        Intrinsics.j(navigationOptions, "navigationOptions");
        this.historyRecorderHandle = historyRecorderHandle;
        this.historyRecorderOptions = navigationOptions.getHistoryRecorderOptions();
        this.historyFiles = new HistoryFiles(navigationOptions.getApplicationContext());
    }

    private final void checkRecorderInitialized() {
        if (this.historyRecorderHandle == null) {
            LoggerProviderKt.logW("The history recorder is not initialized", "MapboxHistoryRecorder");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: stopRecording$lambda-2$lambda-1, reason: not valid java name */
    public static final void m1995stopRecording$lambda2$lambda1(SaveHistoryCallback result, String str) {
        Intrinsics.j(result, "$result");
        result.onSaved(str);
    }

    @Nullable
    public final String copilotFileDirectory$libnavigation_core_release() {
        return this.historyFiles.copilotAbsolutePath();
    }

    @Nullable
    public final String fileDirectory() {
        return this.historyFiles.historyRecorderAbsolutePath(this.historyRecorderOptions);
    }

    @Nullable
    /* JADX INFO: renamed from: getHistoryRecorderHandle$libnavigation_core_release, reason: from getter */
    public final HistoryRecorderHandle getHistoryRecorderHandle() {
        return this.historyRecorderHandle;
    }

    public final void pushHistory(@NotNull String eventType, @NotNull String eventJson) {
        Intrinsics.j(eventType, "eventType");
        Intrinsics.j(eventJson, "eventJson");
        checkRecorderInitialized();
        HistoryRecorderHandle historyRecorderHandle = this.historyRecorderHandle;
        if (historyRecorderHandle == null) {
            return;
        }
        historyRecorderHandle.pushHistory(eventType, eventJson);
    }

    public final void setHistoryRecorderHandle$libnavigation_core_release(@Nullable HistoryRecorderHandle historyRecorderHandle) {
        this.historyRecorderHandle = historyRecorderHandle;
    }

    public final void startRecording() {
        checkRecorderInitialized();
        HistoryRecorderHandle historyRecorderHandle = this.historyRecorderHandle;
        if (historyRecorderHandle == null) {
            return;
        }
        historyRecorderHandle.startRecording();
    }

    public final void stopRecording(@NotNull final SaveHistoryCallback result) {
        Intrinsics.j(result, "result");
        checkRecorderInitialized();
        HistoryRecorderHandle historyRecorderHandle = this.historyRecorderHandle;
        if (historyRecorderHandle == null) {
            return;
        }
        historyRecorderHandle.stopRecording(new DumpHistoryCallback() { // from class: com.mapbox.navigation.core.history.a
            @Override // com.mapbox.navigator.DumpHistoryCallback
            public final void run(String str) {
                MapboxHistoryRecorder.m1995stopRecording$lambda2$lambda1(result, str);
            }
        });
    }

    public /* synthetic */ MapboxHistoryRecorder(NavigationOptions navigationOptions, HistoryRecorderHandle historyRecorderHandle, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationOptions, (i7 & 2) != 0 ? null : historyRecorderHandle);
    }
}
