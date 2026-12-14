package com.mapbox.navigation.core.history;

import android.content.Context;
import com.mapbox.navigation.base.options.HistoryRecorderOptions;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\bJ\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/history/HistoryFiles;", "", "applicationContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getApplicationContext", "()Landroid/content/Context;", "absolutePath", "", "fileDirectory", "copilotAbsolutePath", "copilotFilePath", "defaultFilePath", "historyRecorderAbsolutePath", "options", "Lcom/mapbox/navigation/base/options/HistoryRecorderOptions;", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryFiles {

    @Deprecated
    @NotNull
    private static final String COPILOT_PATH_SUB_DIR = "mbx_nav/copilot/history";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String HISTORY_PATH_SUB_DIR = "mbx_nav/history";

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "HistoryFiles";

    @NotNull
    private final Context applicationContext;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/history/HistoryFiles$Companion;", "", "()V", "COPILOT_PATH_SUB_DIR", "", "HISTORY_PATH_SUB_DIR", "LOG_CATEGORY", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public HistoryFiles(@NotNull Context applicationContext) {
        Intrinsics.j(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
    }

    private final String absolutePath(String fileDirectory) {
        File file = new File(fileDirectory);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.exists()) {
            LoggerProviderKt.logE(Intrinsics.s("Unable to create a file, it may be the HistoryRecorderOptions ", file.getAbsolutePath()), LOG_CATEGORY);
            return null;
        }
        LoggerProviderKt.logI("Initial size is " + file.length() + " bytes", LOG_CATEGORY);
        return file.getAbsolutePath();
    }

    private final String copilotFilePath() {
        String absolutePath = new File(this.applicationContext.getFilesDir(), COPILOT_PATH_SUB_DIR).getAbsolutePath();
        Intrinsics.i(absolutePath, "File(applicationContext.…ATH_SUB_DIR).absolutePath");
        return absolutePath;
    }

    private final String defaultFilePath() {
        String absolutePath = new File(this.applicationContext.getFilesDir(), HISTORY_PATH_SUB_DIR).getAbsolutePath();
        Intrinsics.i(absolutePath, "File(applicationContext.…ATH_SUB_DIR).absolutePath");
        return absolutePath;
    }

    @Nullable
    public final String copilotAbsolutePath() {
        return absolutePath(copilotFilePath());
    }

    @NotNull
    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    @Nullable
    public final String historyRecorderAbsolutePath(@NotNull HistoryRecorderOptions options) {
        Intrinsics.j(options, "options");
        String fileDirectory = options.getFileDirectory();
        if (fileDirectory == null) {
            fileDirectory = defaultFilePath();
        }
        return absolutePath(fileDirectory);
    }
}
