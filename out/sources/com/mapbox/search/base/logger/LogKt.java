package com.mapbox.search.base.logger;

import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.common.CommonSdkLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\u001a\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\u001a\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\u001a\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\b\u0010\b\u001a\u00020\u0001H\u0007\u001a\b\u0010\t\u001a\u00020\u0001H\u0007¨\u0006\n"}, d2 = {"logd", "", CrashHianalyticsData.MESSAGE, "", "tag", "loge", "logi", "logw", "reinitializeLogImpl", "resetLogImpl", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LogKt {
    public static final void logd(@NotNull String message, @Nullable String str) {
        Intrinsics.j(message, "message");
        CommonSdkLog.INSTANCE.logd(str, message);
    }

    public static /* synthetic */ void logd$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logd(str, str2);
    }

    public static final void loge(@NotNull String message, @Nullable String str) {
        Intrinsics.j(message, "message");
        CommonSdkLog.INSTANCE.loge(str, message);
    }

    public static /* synthetic */ void loge$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        loge(str, str2);
    }

    public static final void logi(@NotNull String message, @Nullable String str) {
        Intrinsics.j(message, "message");
        CommonSdkLog.INSTANCE.logi(str, message);
    }

    public static /* synthetic */ void logi$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logi(str, str2);
    }

    public static final void logw(@NotNull String message, @Nullable String str) {
        Intrinsics.j(message, "message");
        CommonSdkLog.INSTANCE.logw(str, message);
    }

    public static /* synthetic */ void logw$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logw(str, str2);
    }

    @VisibleForTesting
    public static final void reinitializeLogImpl() {
        CommonSdkLog.INSTANCE.reinitializeLogImpl();
    }

    @VisibleForTesting
    public static final void resetLogImpl() {
        CommonSdkLog.INSTANCE.resetLogImpl();
    }
}
