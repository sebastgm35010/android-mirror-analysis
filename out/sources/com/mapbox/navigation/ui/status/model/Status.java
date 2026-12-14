package com.mapbox.navigation.ui.status.model;

import androidx.annotation.DrawableRes;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.api.directions.v5.models.BannerComponents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\nH\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/ui/status/model/Status;", "", CrashHianalyticsData.MESSAGE, "", "duration", "", "animated", "", "spinner", BannerComponents.ICON, "", "(Ljava/lang/String;JZZI)V", "getAnimated", "()Z", "getDuration", "()J", "getIcon", "()I", "getMessage", "()Ljava/lang/String;", "getSpinner", "equals", "other", "hashCode", "toString", "libnavui-status_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Status {
    private final boolean animated;
    private final long duration;
    private final int icon;

    @NotNull
    private final String message;
    private final boolean spinner;

    public Status(@NotNull String message, long j7, boolean z6, boolean z7, @DrawableRes int i7) {
        Intrinsics.j(message, "message");
        this.message = message;
        this.duration = j7;
        this.animated = z6;
        this.spinner = z7;
        this.icon = i7;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Status.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.status.model.Status");
        }
        Status status = (Status) other;
        return Intrinsics.e(this.message, status.message) && this.duration == status.duration && this.animated == status.animated && this.spinner == status.spinner && this.icon == status.icon;
    }

    public final boolean getAnimated() {
        return this.animated;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean getSpinner() {
        return this.spinner;
    }

    public int hashCode() {
        return (((((((this.message.hashCode() * 31) + Long.hashCode(this.duration)) * 31) + Boolean.hashCode(this.animated)) * 31) + Boolean.hashCode(this.spinner)) * 31) + this.icon;
    }

    @NotNull
    public String toString() {
        return "Status(message='" + this.message + "', duration=" + this.duration + ", animated=" + this.animated + ", spinner=" + this.spinner + ", icon=" + this.icon + ')';
    }
}
