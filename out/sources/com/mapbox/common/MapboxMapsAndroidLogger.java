package com.mapbox.common;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/common/MapboxMapsAndroidLogger;", "", "()V", "SDK_IDENTIFIER", "", "internalLogD", "", "tag", CrashHianalyticsData.MESSAGE, "internalLogD$sdk_base_publicRelease", "internalLogE", "internalLogE$sdk_base_publicRelease", "internalLogI", "internalLogI$sdk_base_publicRelease", "internalLogW", "internalLogW$sdk_base_publicRelease", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxMapsAndroidLogger {

    @NotNull
    public static final MapboxMapsAndroidLogger INSTANCE = new MapboxMapsAndroidLogger();

    @NotNull
    public static final String SDK_IDENTIFIER = "maps-android";

    private MapboxMapsAndroidLogger() {
    }

    public final void internalLogD$sdk_base_publicRelease(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        Log.debug(message, Intrinsics.s("maps-android\\", tag));
    }

    public final void internalLogE$sdk_base_publicRelease(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        Log.error(message, Intrinsics.s("maps-android\\", tag));
    }

    public final void internalLogI$sdk_base_publicRelease(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        Log.info(message, Intrinsics.s("maps-android\\", tag));
    }

    public final void internalLogW$sdk_base_publicRelease(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        Log.warning(message, Intrinsics.s("maps-android\\", tag));
    }
}
