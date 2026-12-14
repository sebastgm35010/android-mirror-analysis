package com.mapbox.navigation.ui.maneuver.model;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "The data class is incapable of delivering Mapbox designed route shields.")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldError;", "", "url", "", CrashHianalyticsData.MESSAGE, "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoadShieldError {

    @NotNull
    private final String message;

    @NotNull
    private final String url;

    public RoadShieldError(@NotNull String url, @NotNull String message) {
        Intrinsics.j(url, "url");
        Intrinsics.j(message, "message");
        this.url = url;
        this.message = message;
    }

    public static /* synthetic */ RoadShieldError copy$default(RoadShieldError roadShieldError, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = roadShieldError.url;
        }
        if ((i7 & 2) != 0) {
            str2 = roadShieldError.message;
        }
        return roadShieldError.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final RoadShieldError copy(@NotNull String url, @NotNull String message) {
        Intrinsics.j(url, "url");
        Intrinsics.j(message, "message");
        return new RoadShieldError(url, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoadShieldError)) {
            return false;
        }
        RoadShieldError roadShieldError = (RoadShieldError) other;
        return Intrinsics.e(this.url, roadShieldError.url) && Intrinsics.e(this.message, roadShieldError.message);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoadShieldError(url=" + this.url + ", message=" + this.message + ')';
    }
}
