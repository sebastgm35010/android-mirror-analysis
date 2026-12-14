package com.mapbox.navigation.base.trip.model;

import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.geojson.Point;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B[\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010%\u001a\u00020\u0003H\u0016J\b\u0010&\u001a\u00020'H\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006("}, d2 = {"Lcom/mapbox/navigation/base/trip/model/RouteStepProgress;", "", "stepIndex", "", "intersectionIndex", "instructionIndex", "step", "Lcom/mapbox/api/directions/v5/models/LegStep;", "stepPoints", "", "Lcom/mapbox/geojson/Point;", "distanceRemaining", "", "distanceTraveled", "fractionTraveled", "durationRemaining", "", "(IILjava/lang/Integer;Lcom/mapbox/api/directions/v5/models/LegStep;Ljava/util/List;FFFD)V", "getDistanceRemaining", "()F", "getDistanceTraveled", "getDurationRemaining", "()D", "getFractionTraveled", "getInstructionIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIntersectionIndex", "()I", "getStep", "()Lcom/mapbox/api/directions/v5/models/LegStep;", "getStepIndex", "getStepPoints", "()Ljava/util/List;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteStepProgress {
    private final float distanceRemaining;
    private final float distanceTraveled;
    private final double durationRemaining;
    private final float fractionTraveled;

    @Nullable
    private final Integer instructionIndex;
    private final int intersectionIndex;

    @Nullable
    private final LegStep step;
    private final int stepIndex;

    @Nullable
    private final List<Point> stepPoints;

    public RouteStepProgress(int i7, int i8, @Nullable Integer num, @Nullable LegStep legStep, @Nullable List<Point> list, float f7, float f8, float f9, double d7) {
        this.stepIndex = i7;
        this.intersectionIndex = i8;
        this.instructionIndex = num;
        this.step = legStep;
        this.stepPoints = list;
        this.distanceRemaining = f7;
        this.distanceTraveled = f8;
        this.fractionTraveled = f9;
        this.durationRemaining = d7;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteStepProgress.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.RouteStepProgress");
        }
        RouteStepProgress routeStepProgress = (RouteStepProgress) other;
        return this.stepIndex == routeStepProgress.stepIndex && this.intersectionIndex == routeStepProgress.intersectionIndex && Intrinsics.e(this.instructionIndex, routeStepProgress.instructionIndex) && Intrinsics.e(this.step, routeStepProgress.step) && Intrinsics.e(this.stepPoints, routeStepProgress.stepPoints) && this.distanceRemaining == routeStepProgress.distanceRemaining && this.distanceTraveled == routeStepProgress.distanceTraveled && this.fractionTraveled == routeStepProgress.fractionTraveled && this.durationRemaining == routeStepProgress.durationRemaining;
    }

    public final float getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public final float getDistanceTraveled() {
        return this.distanceTraveled;
    }

    public final double getDurationRemaining() {
        return this.durationRemaining;
    }

    public final float getFractionTraveled() {
        return this.fractionTraveled;
    }

    @Nullable
    public final Integer getInstructionIndex() {
        return this.instructionIndex;
    }

    public final int getIntersectionIndex() {
        return this.intersectionIndex;
    }

    @Nullable
    public final LegStep getStep() {
        return this.step;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    @Nullable
    public final List<Point> getStepPoints() {
        return this.stepPoints;
    }

    public int hashCode() {
        int i7 = ((this.stepIndex * 31) + this.intersectionIndex) * 31;
        Integer num = this.instructionIndex;
        int iHashCode = (i7 + (num != null ? num.hashCode() : 0)) * 31;
        LegStep legStep = this.step;
        int iHashCode2 = (iHashCode + (legStep != null ? legStep.hashCode() : 0)) * 31;
        List<Point> list = this.stepPoints;
        return ((((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + Float.hashCode(this.distanceRemaining)) * 31) + Float.hashCode(this.distanceTraveled)) * 31) + Float.hashCode(this.fractionTraveled)) * 31) + Double.hashCode(this.durationRemaining);
    }

    @NotNull
    public String toString() {
        return "RouteStepProgress(stepIndex=" + this.stepIndex + ", intersectionIndex=" + this.intersectionIndex + ", instructionIndex=" + this.instructionIndex + ", step=" + this.step + ", stepPoints=" + this.stepPoints + ", distanceRemaining=" + this.distanceRemaining + ", distanceTraveled=" + this.distanceTraveled + ", fractionTraveled=" + this.fractionTraveled + ", durationRemaining=" + this.durationRemaining + ')';
    }
}
