package com.mapbox.navigation.ui.tripprogress.model;

import android.content.res.ColorStateList;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.tripprogress.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fBW\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressViewOptions;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "distanceRemainingIcon", "estimatedArrivalTimeIcon", "timeRemainingTextAppearance", "distanceRemainingTextAppearance", "estimatedArrivalTimeTextAppearance", "distanceRemainingIconTint", "Landroid/content/res/ColorStateList;", "estimatedArrivalTimeIconTint", "(IIIIIILandroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V", "getBackgroundColor", "()I", "getDistanceRemainingIcon", "getDistanceRemainingIconTint", "()Landroid/content/res/ColorStateList;", "getDistanceRemainingTextAppearance", "getEstimatedArrivalTimeIcon", "getEstimatedArrivalTimeIconTint", "getEstimatedArrivalTimeTextAppearance", "getTimeRemainingTextAppearance", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressViewOptions$Builder;", "toString", "", "Builder", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TripProgressViewOptions {
    private final int backgroundColor;
    private final int distanceRemainingIcon;

    @Nullable
    private final ColorStateList distanceRemainingIconTint;
    private final int distanceRemainingTextAppearance;
    private final int estimatedArrivalTimeIcon;

    @Nullable
    private final ColorStateList estimatedArrivalTimeIconTint;
    private final int estimatedArrivalTimeTextAppearance;
    private final int timeRemainingTextAppearance;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004J\u0010\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0004J\u0010\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u0004R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressViewOptions$Builder;", "", "()V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "distanceRemainingIcon", "distanceRemainingIconTint", "Landroid/content/res/ColorStateList;", "distanceRemainingTextAppearance", "estimatedArrivalTimeIcon", "estimatedArrivalTimeIconTint", "estimatedArrivalTimeTextAppearance", "timeRemainingTextAppearance", "build", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressViewOptions;", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private ColorStateList distanceRemainingIconTint;

        @Nullable
        private ColorStateList estimatedArrivalTimeIconTint;

        @ColorRes
        private int backgroundColor = R.color.mapbox_trip_progress_view_background_color;

        @DrawableRes
        private int distanceRemainingIcon = R.drawable.mapbox_ic_pin;

        @DrawableRes
        private int estimatedArrivalTimeIcon = R.drawable.mapbox_ic_time;

        @StyleRes
        private int timeRemainingTextAppearance = R.style.MapboxStyleTimeRemaining;

        @StyleRes
        private int distanceRemainingTextAppearance = R.style.MapboxStyleDistanceRemaining;

        @StyleRes
        private int estimatedArrivalTimeTextAppearance = R.style.MapboxStyleEstimatedArrivalTime;

        @NotNull
        public final Builder backgroundColor(@ColorRes int backgroundColor) {
            this.backgroundColor = backgroundColor;
            return this;
        }

        @NotNull
        public final TripProgressViewOptions build() {
            return new TripProgressViewOptions(this.backgroundColor, this.distanceRemainingIcon, this.estimatedArrivalTimeIcon, this.timeRemainingTextAppearance, this.distanceRemainingTextAppearance, this.estimatedArrivalTimeTextAppearance, this.distanceRemainingIconTint, this.estimatedArrivalTimeIconTint, null);
        }

        @NotNull
        public final Builder distanceRemainingIcon(@DrawableRes int distanceRemainingIcon) {
            this.distanceRemainingIcon = distanceRemainingIcon;
            return this;
        }

        @NotNull
        public final Builder distanceRemainingIconTint(@Nullable ColorStateList distanceRemainingIconTint) {
            this.distanceRemainingIconTint = distanceRemainingIconTint;
            return this;
        }

        @NotNull
        public final Builder distanceRemainingTextAppearance(@StyleRes int distanceRemainingTextAppearance) {
            this.distanceRemainingTextAppearance = distanceRemainingTextAppearance;
            return this;
        }

        @NotNull
        public final Builder estimatedArrivalTimeIcon(@DrawableRes int estimatedArrivalTimeIcon) {
            this.estimatedArrivalTimeIcon = estimatedArrivalTimeIcon;
            return this;
        }

        @NotNull
        public final Builder estimatedArrivalTimeIconTint(@Nullable ColorStateList estimatedArrivalTimeIconTint) {
            this.estimatedArrivalTimeIconTint = estimatedArrivalTimeIconTint;
            return this;
        }

        @NotNull
        public final Builder estimatedArrivalTimeTextAppearance(@StyleRes int estimatedArrivalTimeTextAppearance) {
            this.estimatedArrivalTimeTextAppearance = estimatedArrivalTimeTextAppearance;
            return this;
        }

        @NotNull
        public final Builder timeRemainingTextAppearance(@StyleRes int timeRemainingTextAppearance) {
            this.timeRemainingTextAppearance = timeRemainingTextAppearance;
            return this;
        }
    }

    public /* synthetic */ TripProgressViewOptions(int i7, int i8, int i9, int i10, int i11, int i12, ColorStateList colorStateList, ColorStateList colorStateList2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, i8, i9, i10, i11, i12, colorStateList, colorStateList2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(TripProgressViewOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.tripprogress.model.TripProgressViewOptions");
        }
        TripProgressViewOptions tripProgressViewOptions = (TripProgressViewOptions) other;
        return this.backgroundColor == tripProgressViewOptions.backgroundColor && this.distanceRemainingIcon == tripProgressViewOptions.distanceRemainingIcon && this.estimatedArrivalTimeIcon == tripProgressViewOptions.estimatedArrivalTimeIcon && this.timeRemainingTextAppearance == tripProgressViewOptions.timeRemainingTextAppearance && this.distanceRemainingTextAppearance == tripProgressViewOptions.distanceRemainingTextAppearance && this.estimatedArrivalTimeTextAppearance == tripProgressViewOptions.estimatedArrivalTimeTextAppearance && Intrinsics.e(this.distanceRemainingIconTint, tripProgressViewOptions.distanceRemainingIconTint) && Intrinsics.e(this.estimatedArrivalTimeIconTint, tripProgressViewOptions.estimatedArrivalTimeIconTint);
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getDistanceRemainingIcon() {
        return this.distanceRemainingIcon;
    }

    @Nullable
    public final ColorStateList getDistanceRemainingIconTint() {
        return this.distanceRemainingIconTint;
    }

    public final int getDistanceRemainingTextAppearance() {
        return this.distanceRemainingTextAppearance;
    }

    public final int getEstimatedArrivalTimeIcon() {
        return this.estimatedArrivalTimeIcon;
    }

    @Nullable
    public final ColorStateList getEstimatedArrivalTimeIconTint() {
        return this.estimatedArrivalTimeIconTint;
    }

    public final int getEstimatedArrivalTimeTextAppearance() {
        return this.estimatedArrivalTimeTextAppearance;
    }

    public final int getTimeRemainingTextAppearance() {
        return this.timeRemainingTextAppearance;
    }

    public int hashCode() {
        int i7 = ((((((((((this.backgroundColor * 31) + this.distanceRemainingIcon) * 31) + this.estimatedArrivalTimeIcon) * 31) + this.timeRemainingTextAppearance) * 31) + this.distanceRemainingTextAppearance) * 31) + this.estimatedArrivalTimeTextAppearance) * 31;
        ColorStateList colorStateList = this.distanceRemainingIconTint;
        int iHashCode = (i7 + (colorStateList == null ? 0 : colorStateList.hashCode())) * 31;
        ColorStateList colorStateList2 = this.estimatedArrivalTimeIconTint;
        return iHashCode + (colorStateList2 != null ? colorStateList2.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().backgroundColor(this.backgroundColor).distanceRemainingIcon(this.distanceRemainingIcon).estimatedArrivalTimeIcon(this.estimatedArrivalTimeIcon).timeRemainingTextAppearance(this.timeRemainingTextAppearance).distanceRemainingTextAppearance(this.distanceRemainingTextAppearance).estimatedArrivalTimeTextAppearance(this.estimatedArrivalTimeTextAppearance).distanceRemainingIconTint(this.distanceRemainingIconTint).estimatedArrivalTimeIconTint(this.estimatedArrivalTimeIconTint);
    }

    @NotNull
    public String toString() {
        return "TripProgressViewOptions(backgroundColor=" + this.backgroundColor + ", distanceRemainingIcon=" + this.distanceRemainingIcon + ", estimatedArrivalTimeIcon=" + this.estimatedArrivalTimeIcon + ", timeRemainingTextAppearance=" + this.timeRemainingTextAppearance + ", distanceRemainingTextAppearance=" + this.distanceRemainingTextAppearance + ", estimatedArrivalTimeTextAppearance=" + this.estimatedArrivalTimeTextAppearance + ", distanceRemainingIconTint=" + this.distanceRemainingIconTint + ", estimatedArrivalTimeIconTint=" + this.estimatedArrivalTimeIconTint + ')';
    }

    private TripProgressViewOptions(@ColorRes int i7, @DrawableRes int i8, @DrawableRes int i9, @StyleRes int i10, @StyleRes int i11, @StyleRes int i12, ColorStateList colorStateList, ColorStateList colorStateList2) {
        this.backgroundColor = i7;
        this.distanceRemainingIcon = i8;
        this.estimatedArrivalTimeIcon = i9;
        this.timeRemainingTextAppearance = i10;
        this.distanceRemainingTextAppearance = i11;
        this.estimatedArrivalTimeTextAppearance = i12;
        this.distanceRemainingIconTint = colorStateList;
        this.estimatedArrivalTimeIconTint = colorStateList2;
    }
}
