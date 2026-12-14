package com.mapbox.navigation.ui.maneuver.model;

import androidx.annotation.DrawableRes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LaneIcon;", "", "drawableResId", "", "shouldFlip", "", "(IZ)V", "getDrawableResId", "()I", "getShouldFlip", "()Z", "equals", "other", "hashCode", "toString", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaneIcon {
    private final int drawableResId;
    private final boolean shouldFlip;

    public LaneIcon(@DrawableRes int i7, boolean z6) {
        this.drawableResId = i7;
        this.shouldFlip = z6;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LaneIcon.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.LaneIcon");
        }
        LaneIcon laneIcon = (LaneIcon) other;
        return this.drawableResId == laneIcon.drawableResId && this.shouldFlip == laneIcon.shouldFlip;
    }

    public final int getDrawableResId() {
        return this.drawableResId;
    }

    public final boolean getShouldFlip() {
        return this.shouldFlip;
    }

    public int hashCode() {
        return (this.drawableResId * 31) + Boolean.hashCode(this.shouldFlip);
    }

    @NotNull
    public String toString() {
        return "LaneIcon(drawableResId=" + this.drawableResId + ", shouldFlip=" + this.shouldFlip + ')';
    }
}
