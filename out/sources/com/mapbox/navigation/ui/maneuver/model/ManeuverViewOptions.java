package com.mapbox.navigation.ui.maneuver.model;

import androidx.annotation.ColorRes;
import androidx.annotation.StyleRes;
import com.mapbox.navigation.ui.maneuver.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001%B[\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020\u0003H\u0016J\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020$H\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;", "", "maneuverBackgroundColor", "", "subManeuverBackgroundColor", "upcomingManeuverBackgroundColor", "turnIconManeuver", "stepDistanceTextAppearance", "laneGuidanceTurnIconManeuver", "primaryManeuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverPrimaryOptions;", "secondaryManeuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions;", "subManeuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSubOptions;", "(IIIIIILcom/mapbox/navigation/ui/maneuver/model/ManeuverPrimaryOptions;Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions;Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSubOptions;)V", "getLaneGuidanceTurnIconManeuver", "()I", "getManeuverBackgroundColor", "getPrimaryManeuverOptions", "()Lcom/mapbox/navigation/ui/maneuver/model/ManeuverPrimaryOptions;", "getSecondaryManeuverOptions", "()Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions;", "getStepDistanceTextAppearance", "getSubManeuverBackgroundColor", "getSubManeuverOptions", "()Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSubOptions;", "getTurnIconManeuver", "getUpcomingManeuverBackgroundColor", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions$Builder;", "toString", "", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverViewOptions {
    private final int laneGuidanceTurnIconManeuver;
    private final int maneuverBackgroundColor;

    @NotNull
    private final ManeuverPrimaryOptions primaryManeuverOptions;

    @NotNull
    private final ManeuverSecondaryOptions secondaryManeuverOptions;
    private final int stepDistanceTextAppearance;
    private final int subManeuverBackgroundColor;

    @NotNull
    private final ManeuverSubOptions subManeuverOptions;
    private final int turnIconManeuver;
    private final int upcomingManeuverBackgroundColor;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0003\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000e\u001a\u00020\u0004J\u0010\u0010\u000f\u001a\u00020\u00002\b\b\u0001\u0010\u000f\u001a\u00020\u0004R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions$Builder;", "", "()V", "laneGuidanceTurnIconManeuver", "", "maneuverBackgroundColor", "primaryManeuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverPrimaryOptions;", "secondaryManeuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions;", "stepDistanceTextAppearance", "subManeuverBackgroundColor", "subManeuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSubOptions;", "turnIconManeuver", "upcomingManeuverBackgroundColor", "build", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @StyleRes
        private int laneGuidanceTurnIconManeuver;

        @NotNull
        private ManeuverPrimaryOptions primaryManeuverOptions;

        @NotNull
        private ManeuverSecondaryOptions secondaryManeuverOptions;

        @StyleRes
        private int stepDistanceTextAppearance;

        @NotNull
        private ManeuverSubOptions subManeuverOptions;

        @StyleRes
        private int turnIconManeuver;

        @ColorRes
        private int maneuverBackgroundColor = R.color.mapbox_main_maneuver_background_color;

        @ColorRes
        private int subManeuverBackgroundColor = R.color.mapbox_sub_maneuver_background_color;

        @ColorRes
        private int upcomingManeuverBackgroundColor = R.color.mapbox_upcoming_maneuver_background_color;

        public Builder() {
            int i7 = R.style.MapboxStyleTurnIconManeuver;
            this.turnIconManeuver = i7;
            this.stepDistanceTextAppearance = R.style.MapboxStyleStepDistance;
            this.laneGuidanceTurnIconManeuver = i7;
            this.primaryManeuverOptions = new ManeuverPrimaryOptions.Builder().build();
            this.secondaryManeuverOptions = new ManeuverSecondaryOptions.Builder().build();
            this.subManeuverOptions = new ManeuverSubOptions.Builder().build();
        }

        @NotNull
        public final ManeuverViewOptions build() {
            return new ManeuverViewOptions(this.maneuverBackgroundColor, this.subManeuverBackgroundColor, this.upcomingManeuverBackgroundColor, this.turnIconManeuver, this.stepDistanceTextAppearance, this.laneGuidanceTurnIconManeuver, this.primaryManeuverOptions, this.secondaryManeuverOptions, this.subManeuverOptions, null);
        }

        @NotNull
        public final Builder laneGuidanceTurnIconManeuver(@StyleRes int laneGuidanceTurnIconManeuver) {
            this.laneGuidanceTurnIconManeuver = laneGuidanceTurnIconManeuver;
            return this;
        }

        @NotNull
        public final Builder maneuverBackgroundColor(@ColorRes int maneuverBackgroundColor) {
            this.maneuverBackgroundColor = maneuverBackgroundColor;
            return this;
        }

        @NotNull
        public final Builder primaryManeuverOptions(@NotNull ManeuverPrimaryOptions primaryManeuverOptions) {
            Intrinsics.j(primaryManeuverOptions, "primaryManeuverOptions");
            this.primaryManeuverOptions = primaryManeuverOptions;
            return this;
        }

        @NotNull
        public final Builder secondaryManeuverOptions(@NotNull ManeuverSecondaryOptions secondaryManeuverOptions) {
            Intrinsics.j(secondaryManeuverOptions, "secondaryManeuverOptions");
            this.secondaryManeuverOptions = secondaryManeuverOptions;
            return this;
        }

        @NotNull
        public final Builder stepDistanceTextAppearance(@StyleRes int stepDistanceTextAppearance) {
            this.stepDistanceTextAppearance = stepDistanceTextAppearance;
            return this;
        }

        @NotNull
        public final Builder subManeuverBackgroundColor(@ColorRes int subManeuverBackgroundColor) {
            this.subManeuverBackgroundColor = subManeuverBackgroundColor;
            return this;
        }

        @NotNull
        public final Builder subManeuverOptions(@NotNull ManeuverSubOptions subManeuverOptions) {
            Intrinsics.j(subManeuverOptions, "subManeuverOptions");
            this.subManeuverOptions = subManeuverOptions;
            return this;
        }

        @NotNull
        public final Builder turnIconManeuver(@StyleRes int turnIconManeuver) {
            this.turnIconManeuver = turnIconManeuver;
            return this;
        }

        @NotNull
        public final Builder upcomingManeuverBackgroundColor(@ColorRes int upcomingManeuverBackgroundColor) {
            this.upcomingManeuverBackgroundColor = upcomingManeuverBackgroundColor;
            return this;
        }
    }

    public /* synthetic */ ManeuverViewOptions(int i7, int i8, int i9, int i10, int i11, int i12, ManeuverPrimaryOptions maneuverPrimaryOptions, ManeuverSecondaryOptions maneuverSecondaryOptions, ManeuverSubOptions maneuverSubOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, i8, i9, i10, i11, i12, maneuverPrimaryOptions, maneuverSecondaryOptions, maneuverSubOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ManeuverViewOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.ManeuverViewOptions");
        }
        ManeuverViewOptions maneuverViewOptions = (ManeuverViewOptions) other;
        return this.maneuverBackgroundColor == maneuverViewOptions.maneuverBackgroundColor && this.subManeuverBackgroundColor == maneuverViewOptions.subManeuverBackgroundColor && this.upcomingManeuverBackgroundColor == maneuverViewOptions.upcomingManeuverBackgroundColor && this.turnIconManeuver == maneuverViewOptions.turnIconManeuver && this.stepDistanceTextAppearance == maneuverViewOptions.stepDistanceTextAppearance && this.laneGuidanceTurnIconManeuver == maneuverViewOptions.laneGuidanceTurnIconManeuver && Intrinsics.e(this.primaryManeuverOptions, maneuverViewOptions.primaryManeuverOptions) && Intrinsics.e(this.secondaryManeuverOptions, maneuverViewOptions.secondaryManeuverOptions) && Intrinsics.e(this.subManeuverOptions, maneuverViewOptions.subManeuverOptions);
    }

    public final int getLaneGuidanceTurnIconManeuver() {
        return this.laneGuidanceTurnIconManeuver;
    }

    public final int getManeuverBackgroundColor() {
        return this.maneuverBackgroundColor;
    }

    @NotNull
    public final ManeuverPrimaryOptions getPrimaryManeuverOptions() {
        return this.primaryManeuverOptions;
    }

    @NotNull
    public final ManeuverSecondaryOptions getSecondaryManeuverOptions() {
        return this.secondaryManeuverOptions;
    }

    public final int getStepDistanceTextAppearance() {
        return this.stepDistanceTextAppearance;
    }

    public final int getSubManeuverBackgroundColor() {
        return this.subManeuverBackgroundColor;
    }

    @NotNull
    public final ManeuverSubOptions getSubManeuverOptions() {
        return this.subManeuverOptions;
    }

    public final int getTurnIconManeuver() {
        return this.turnIconManeuver;
    }

    public final int getUpcomingManeuverBackgroundColor() {
        return this.upcomingManeuverBackgroundColor;
    }

    public int hashCode() {
        return (((((((((((((((this.maneuverBackgroundColor * 31) + Integer.hashCode(this.subManeuverBackgroundColor)) * 31) + Integer.hashCode(this.upcomingManeuverBackgroundColor)) * 31) + Integer.hashCode(this.turnIconManeuver)) * 31) + Integer.hashCode(this.stepDistanceTextAppearance)) * 31) + Integer.hashCode(this.laneGuidanceTurnIconManeuver)) * 31) + this.primaryManeuverOptions.hashCode()) * 31) + this.secondaryManeuverOptions.hashCode()) * 31) + this.subManeuverOptions.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().maneuverBackgroundColor(this.maneuverBackgroundColor).subManeuverBackgroundColor(this.subManeuverBackgroundColor).upcomingManeuverBackgroundColor(this.upcomingManeuverBackgroundColor).turnIconManeuver(this.turnIconManeuver).stepDistanceTextAppearance(this.stepDistanceTextAppearance).laneGuidanceTurnIconManeuver(this.laneGuidanceTurnIconManeuver).primaryManeuverOptions(this.primaryManeuverOptions).secondaryManeuverOptions(this.secondaryManeuverOptions).subManeuverOptions(this.subManeuverOptions);
    }

    @NotNull
    public String toString() {
        return "ManeuverViewOptions(maneuverBackgroundColor=" + this.maneuverBackgroundColor + ", subManeuverBackgroundColor=" + this.subManeuverBackgroundColor + ", upcomingManeuverBackgroundColor=" + this.upcomingManeuverBackgroundColor + ", turnIconManeuver=" + this.turnIconManeuver + ", stepDistanceTextAppearance=" + this.stepDistanceTextAppearance + ", laneGuidanceTurnIconManeuver=" + this.laneGuidanceTurnIconManeuver + ", primaryManeuverOptions=" + this.primaryManeuverOptions + ", secondaryManeuverOptions=" + this.secondaryManeuverOptions + ", subManeuverOptions=" + this.subManeuverOptions + ')';
    }

    private ManeuverViewOptions(@ColorRes int i7, @ColorRes int i8, @ColorRes int i9, @StyleRes int i10, @StyleRes int i11, @StyleRes int i12, ManeuverPrimaryOptions maneuverPrimaryOptions, ManeuverSecondaryOptions maneuverSecondaryOptions, ManeuverSubOptions maneuverSubOptions) {
        this.maneuverBackgroundColor = i7;
        this.subManeuverBackgroundColor = i8;
        this.upcomingManeuverBackgroundColor = i9;
        this.turnIconManeuver = i10;
        this.stepDistanceTextAppearance = i11;
        this.laneGuidanceTurnIconManeuver = i12;
        this.primaryManeuverOptions = maneuverPrimaryOptions;
        this.secondaryManeuverOptions = maneuverSecondaryOptions;
        this.subManeuverOptions = maneuverSubOptions;
    }
}
