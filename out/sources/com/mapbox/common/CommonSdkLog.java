package com.mapbox.common;

import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\t\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0018\u0010\f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0018\u0010\r\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0018\u0010\u000e\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\b\u0010\u000f\u001a\u00020\nH\u0007J\b\u0010\u0010\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/common/CommonSdkLog;", "", "()V", "SDK_IDENTIFIER", "", "logger", "Lcom/mapbox/common/CommonSdkLog$LogImpl;", "formatCategory", "tag", "logd", "", CrashHianalyticsData.MESSAGE, "loge", "logi", "logw", "reinitializeLogImpl", "resetLogImpl", "CommonSdkLogImpl", "LogImpl", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CommonSdkLog {

    @NotNull
    private static final String SDK_IDENTIFIER = "search-sdk-android";

    @NotNull
    public static final CommonSdkLog INSTANCE = new CommonSdkLog();

    @Nullable
    private static LogImpl logger = new CommonSdkLogImpl();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/mapbox/common/CommonSdkLog$CommonSdkLogImpl;", "Lcom/mapbox/common/CommonSdkLog$LogImpl;", "()V", "logd", "", "tag", "", CrashHianalyticsData.MESSAGE, "loge", "logi", "logw", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class CommonSdkLogImpl implements LogImpl {
        @Override // com.mapbox.common.CommonSdkLog.LogImpl
        public void logd(@Nullable String tag, @NotNull String message) {
            Intrinsics.j(message, "message");
            Log.debug(message, CommonSdkLog.INSTANCE.formatCategory(tag));
        }

        @Override // com.mapbox.common.CommonSdkLog.LogImpl
        public void loge(@Nullable String tag, @NotNull String message) {
            Intrinsics.j(message, "message");
            Log.error(message, CommonSdkLog.INSTANCE.formatCategory(tag));
        }

        @Override // com.mapbox.common.CommonSdkLog.LogImpl
        public void logi(@Nullable String tag, @NotNull String message) {
            Intrinsics.j(message, "message");
            Log.info(message, CommonSdkLog.INSTANCE.formatCategory(tag));
        }

        @Override // com.mapbox.common.CommonSdkLog.LogImpl
        public void logw(@Nullable String tag, @NotNull String message) {
            Intrinsics.j(message, "message");
            Log.warning(message, CommonSdkLog.INSTANCE.formatCategory(tag));
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bb\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u001a\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/mapbox/common/CommonSdkLog$LogImpl;", "", "logd", "", "tag", "", CrashHianalyticsData.MESSAGE, "loge", "logi", "logw", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private interface LogImpl {
        void logd(@Nullable String tag, @NotNull String message);

        void loge(@Nullable String tag, @NotNull String message);

        void logi(@Nullable String tag, @NotNull String message);

        void logw(@Nullable String tag, @NotNull String message);
    }

    private CommonSdkLog() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatCategory(String tag) {
        return tag == null ? "search-sdk-android" : Intrinsics.s("search-sdk-android\\", tag);
    }

    public final void logd(@Nullable String tag, @NotNull String message) {
        Intrinsics.j(message, "message");
        LogImpl logImpl = logger;
        if (logImpl == null) {
            return;
        }
        logImpl.logd(tag, message);
    }

    public final void loge(@Nullable String tag, @NotNull String message) {
        Intrinsics.j(message, "message");
        LogImpl logImpl = logger;
        if (logImpl == null) {
            return;
        }
        logImpl.loge(tag, message);
    }

    public final void logi(@Nullable String tag, @NotNull String message) {
        Intrinsics.j(message, "message");
        LogImpl logImpl = logger;
        if (logImpl == null) {
            return;
        }
        logImpl.logi(tag, message);
    }

    public final void logw(@Nullable String tag, @NotNull String message) {
        Intrinsics.j(message, "message");
        LogImpl logImpl = logger;
        if (logImpl == null) {
            return;
        }
        logImpl.logw(tag, message);
    }

    @VisibleForTesting
    public final void reinitializeLogImpl() {
        logger = new CommonSdkLogImpl();
    }

    @VisibleForTesting
    public final void resetLogImpl() {
        logger = null;
    }
}
