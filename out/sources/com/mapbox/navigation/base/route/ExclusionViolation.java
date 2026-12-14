package com.mapbox.navigation.base.route;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.StepIntersection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003JY\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/mapbox/navigation/base/route/ExclusionViolation;", "", "type", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "legIndex", "", "leg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "stepIndex", "step", "Lcom/mapbox/api/directions/v5/models/LegStep;", "intersectionIndex", PlaceTypes.INTERSECTION, "Lcom/mapbox/api/directions/v5/models/StepIntersection;", "(Ljava/lang/String;Lcom/mapbox/api/directions/v5/models/DirectionsRoute;ILcom/mapbox/api/directions/v5/models/RouteLeg;ILcom/mapbox/api/directions/v5/models/LegStep;ILcom/mapbox/api/directions/v5/models/StepIntersection;)V", "getIntersection", "()Lcom/mapbox/api/directions/v5/models/StepIntersection;", "getIntersectionIndex", "()I", "getLeg", "()Lcom/mapbox/api/directions/v5/models/RouteLeg;", "getLegIndex", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getStep", "()Lcom/mapbox/api/directions/v5/models/LegStep;", "getStepIndex", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ExclusionViolation {

    @NotNull
    private final StepIntersection intersection;
    private final int intersectionIndex;

    @NotNull
    private final RouteLeg leg;
    private final int legIndex;

    @NotNull
    private final DirectionsRoute route;

    @NotNull
    private final LegStep step;
    private final int stepIndex;

    @NotNull
    private final String type;

    public ExclusionViolation(@NotNull String type, @NotNull DirectionsRoute route, int i7, @NotNull RouteLeg leg, int i8, @NotNull LegStep step, int i9, @NotNull StepIntersection intersection) {
        Intrinsics.j(type, "type");
        Intrinsics.j(route, "route");
        Intrinsics.j(leg, "leg");
        Intrinsics.j(step, "step");
        Intrinsics.j(intersection, "intersection");
        this.type = type;
        this.route = route;
        this.legIndex = i7;
        this.leg = leg;
        this.stepIndex = i8;
        this.step = step;
        this.intersectionIndex = i9;
        this.intersection = intersection;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RouteLeg getLeg() {
        return this.leg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStepIndex() {
        return this.stepIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LegStep getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIntersectionIndex() {
        return this.intersectionIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final StepIntersection getIntersection() {
        return this.intersection;
    }

    @NotNull
    public final ExclusionViolation copy(@NotNull String type, @NotNull DirectionsRoute route, int legIndex, @NotNull RouteLeg leg, int stepIndex, @NotNull LegStep step, int intersectionIndex, @NotNull StepIntersection intersection) {
        Intrinsics.j(type, "type");
        Intrinsics.j(route, "route");
        Intrinsics.j(leg, "leg");
        Intrinsics.j(step, "step");
        Intrinsics.j(intersection, "intersection");
        return new ExclusionViolation(type, route, legIndex, leg, stepIndex, step, intersectionIndex, intersection);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExclusionViolation)) {
            return false;
        }
        ExclusionViolation exclusionViolation = (ExclusionViolation) other;
        return Intrinsics.e(this.type, exclusionViolation.type) && Intrinsics.e(this.route, exclusionViolation.route) && this.legIndex == exclusionViolation.legIndex && Intrinsics.e(this.leg, exclusionViolation.leg) && this.stepIndex == exclusionViolation.stepIndex && Intrinsics.e(this.step, exclusionViolation.step) && this.intersectionIndex == exclusionViolation.intersectionIndex && Intrinsics.e(this.intersection, exclusionViolation.intersection);
    }

    @NotNull
    public final StepIntersection getIntersection() {
        return this.intersection;
    }

    public final int getIntersectionIndex() {
        return this.intersectionIndex;
    }

    @NotNull
    public final RouteLeg getLeg() {
        return this.leg;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    @NotNull
    public final LegStep getStep() {
        return this.step;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((this.type.hashCode() * 31) + this.route.hashCode()) * 31) + Integer.hashCode(this.legIndex)) * 31) + this.leg.hashCode()) * 31) + Integer.hashCode(this.stepIndex)) * 31) + this.step.hashCode()) * 31) + Integer.hashCode(this.intersectionIndex)) * 31) + this.intersection.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExclusionViolation(type=" + this.type + ", route=" + this.route + ", legIndex=" + this.legIndex + ", leg=" + this.leg + ", stepIndex=" + this.stepIndex + ", step=" + this.step + ", intersectionIndex=" + this.intersectionIndex + ", intersection=" + this.intersection + ')';
    }
}
