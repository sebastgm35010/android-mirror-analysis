package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001BC\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "", "primary", "Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "stepDistance", "Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;", "secondary", "Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "sub", "Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;", "laneGuidance", "Lcom/mapbox/navigation/ui/maneuver/model/Lane;", "maneuverPoint", "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;Lcom/mapbox/navigation/ui/maneuver/model/Lane;Lcom/mapbox/geojson/Point;)V", "getLaneGuidance", "()Lcom/mapbox/navigation/ui/maneuver/model/Lane;", "getManeuverPoint", "()Lcom/mapbox/geojson/Point;", "getPrimary", "()Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "getSecondary", "()Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "getStepDistance", "()Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;", "getSub", "()Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;", "copy", "copy$libnavui_maneuver_release", "equals", "", "other", "hashCode", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Maneuver {

    @Nullable
    private final Lane laneGuidance;

    @NotNull
    private final Point maneuverPoint;

    @NotNull
    private final PrimaryManeuver primary;

    @Nullable
    private final SecondaryManeuver secondary;

    @NotNull
    private final StepDistance stepDistance;

    @Nullable
    private final SubManeuver sub;

    public Maneuver(@NotNull PrimaryManeuver primary, @NotNull StepDistance stepDistance, @Nullable SecondaryManeuver secondaryManeuver, @Nullable SubManeuver subManeuver, @Nullable Lane lane, @NotNull Point maneuverPoint) {
        Intrinsics.j(primary, "primary");
        Intrinsics.j(stepDistance, "stepDistance");
        Intrinsics.j(maneuverPoint, "maneuverPoint");
        this.primary = primary;
        this.stepDistance = stepDistance;
        this.secondary = secondaryManeuver;
        this.sub = subManeuver;
        this.laneGuidance = lane;
        this.maneuverPoint = maneuverPoint;
    }

    public static /* synthetic */ Maneuver copy$libnavui_maneuver_release$default(Maneuver maneuver, PrimaryManeuver primaryManeuver, StepDistance stepDistance, SecondaryManeuver secondaryManeuver, SubManeuver subManeuver, Lane lane, Point point, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            primaryManeuver = maneuver.primary;
        }
        if ((i7 & 2) != 0) {
            stepDistance = maneuver.stepDistance;
        }
        StepDistance stepDistance2 = stepDistance;
        if ((i7 & 4) != 0) {
            secondaryManeuver = maneuver.secondary;
        }
        SecondaryManeuver secondaryManeuver2 = secondaryManeuver;
        if ((i7 & 8) != 0) {
            subManeuver = maneuver.sub;
        }
        SubManeuver subManeuver2 = subManeuver;
        if ((i7 & 16) != 0) {
            lane = maneuver.laneGuidance;
        }
        Lane lane2 = lane;
        if ((i7 & 32) != 0) {
            point = maneuver.maneuverPoint;
        }
        return maneuver.copy$libnavui_maneuver_release(primaryManeuver, stepDistance2, secondaryManeuver2, subManeuver2, lane2, point);
    }

    @NotNull
    public final Maneuver copy$libnavui_maneuver_release(@NotNull PrimaryManeuver primary, @NotNull StepDistance stepDistance, @Nullable SecondaryManeuver secondary, @Nullable SubManeuver sub, @Nullable Lane laneGuidance, @NotNull Point maneuverPoint) {
        Intrinsics.j(primary, "primary");
        Intrinsics.j(stepDistance, "stepDistance");
        Intrinsics.j(maneuverPoint, "maneuverPoint");
        return new Maneuver(primary, stepDistance, secondary, sub, laneGuidance, maneuverPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Maneuver.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.Maneuver");
        }
        Maneuver maneuver = (Maneuver) other;
        return Intrinsics.e(this.primary, maneuver.primary) && Intrinsics.e(this.secondary, maneuver.secondary) && Intrinsics.e(this.sub, maneuver.sub) && Intrinsics.e(this.laneGuidance, maneuver.laneGuidance) && Intrinsics.e(this.stepDistance, maneuver.stepDistance) && Intrinsics.e(this.maneuverPoint, maneuver.maneuverPoint);
    }

    @Nullable
    public final Lane getLaneGuidance() {
        return this.laneGuidance;
    }

    @NotNull
    public final Point getManeuverPoint() {
        return this.maneuverPoint;
    }

    @NotNull
    public final PrimaryManeuver getPrimary() {
        return this.primary;
    }

    @Nullable
    public final SecondaryManeuver getSecondary() {
        return this.secondary;
    }

    @NotNull
    public final StepDistance getStepDistance() {
        return this.stepDistance;
    }

    @Nullable
    public final SubManeuver getSub() {
        return this.sub;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        SecondaryManeuver secondaryManeuver = this.secondary;
        int iHashCode2 = (iHashCode + (secondaryManeuver != null ? secondaryManeuver.hashCode() : 0)) * 31;
        SubManeuver subManeuver = this.sub;
        int iHashCode3 = (iHashCode2 + (subManeuver != null ? subManeuver.hashCode() : 0)) * 31;
        Lane lane = this.laneGuidance;
        return ((iHashCode3 + (lane != null ? lane.hashCode() : 0)) * 31) + this.maneuverPoint.hashCode();
    }

    public /* synthetic */ Maneuver(PrimaryManeuver primaryManeuver, StepDistance stepDistance, SecondaryManeuver secondaryManeuver, SubManeuver subManeuver, Lane lane, Point point, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(primaryManeuver, stepDistance, (i7 & 4) != 0 ? null : secondaryManeuver, (i7 & 8) != 0 ? null : subManeuver, (i7 & 16) != 0 ? null : lane, point);
    }
}
