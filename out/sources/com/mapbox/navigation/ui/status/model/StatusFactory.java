package com.mapbox.navigation.ui.status.model;

import androidx.annotation.DrawableRes;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/ui/status/model/StatusFactory;", "", "()V", "buildStatus", "Lcom/mapbox/navigation/ui/status/model/Status;", CrashHianalyticsData.MESSAGE, "", "duration", "", "animated", "", "spinner", BannerComponents.ICON, "", "libnavui-status_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class StatusFactory {

    @NotNull
    public static final StatusFactory INSTANCE = new StatusFactory();

    private StatusFactory() {
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Status buildStatus(@NotNull String message) {
        Intrinsics.j(message, "message");
        return buildStatus$default(message, 0L, false, false, 0, 30, null);
    }

    public static /* synthetic */ Status buildStatus$default(String str, long j7, boolean z6, boolean z7, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            j7 = 0;
        }
        long j8 = j7;
        if ((i8 & 4) != 0) {
            z6 = true;
        }
        return buildStatus(str, j8, z6, (i8 & 8) != 0 ? false : z7, (i8 & 16) != 0 ? 0 : i7);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Status buildStatus(@NotNull String message, long j7) {
        Intrinsics.j(message, "message");
        return buildStatus$default(message, j7, false, false, 0, 28, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Status buildStatus(@NotNull String message, long j7, boolean z6) {
        Intrinsics.j(message, "message");
        return buildStatus$default(message, j7, z6, false, 0, 24, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Status buildStatus(@NotNull String message, long j7, boolean z6, boolean z7) {
        Intrinsics.j(message, "message");
        return buildStatus$default(message, j7, z6, z7, 0, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Status buildStatus(@NotNull String message, long duration, boolean animated, boolean spinner, @DrawableRes int icon) {
        Intrinsics.j(message, "message");
        return new Status(message, duration, animated, spinner, icon);
    }
}
