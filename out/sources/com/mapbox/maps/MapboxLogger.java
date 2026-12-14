package com.mapbox.maps;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.common.MapboxMapsAndroidLogger;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0016\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\b"}, d2 = {"logD", "", "tag", "", CrashHianalyticsData.MESSAGE, "logE", "logI", "logW", "sdk-base_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "MapboxLogger")
public final class MapboxLogger {
    public static final void logD(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogD$sdk_base_publicRelease(tag, message);
    }

    public static final void logE(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogE$sdk_base_publicRelease(tag, message);
    }

    public static final void logI(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogI$sdk_base_publicRelease(tag, message);
    }

    public static final void logW(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogW$sdk_base_publicRelease(tag, message);
    }
}
