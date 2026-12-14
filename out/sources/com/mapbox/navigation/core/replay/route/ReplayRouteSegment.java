package com.mapbox.navigation.core.replay.route;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006("}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteSegment;", "", "startSpeedMps", "", "maxSpeedMps", "endSpeedMps", "totalDistance", "speedUpDistance", "cruiseDistance", "slowDownDistance", "steps", "", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteStep;", "(DDDDDDDLjava/util/List;)V", "getCruiseDistance", "()D", "getEndSpeedMps", "getMaxSpeedMps", "getSlowDownDistance", "getSpeedUpDistance", "getStartSpeedMps", "getSteps", "()Ljava/util/List;", "getTotalDistance", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ReplayRouteSegment {
    private final double cruiseDistance;
    private final double endSpeedMps;
    private final double maxSpeedMps;
    private final double slowDownDistance;
    private final double speedUpDistance;
    private final double startSpeedMps;

    @NotNull
    private final List<ReplayRouteStep> steps;
    private final double totalDistance;

    public ReplayRouteSegment(double d7, double d8, double d9, double d10, double d11, double d12, double d13, @NotNull List<ReplayRouteStep> steps) {
        Intrinsics.j(steps, "steps");
        this.startSpeedMps = d7;
        this.maxSpeedMps = d8;
        this.endSpeedMps = d9;
        this.totalDistance = d10;
        this.speedUpDistance = d11;
        this.cruiseDistance = d12;
        this.slowDownDistance = d13;
        this.steps = steps;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getStartSpeedMps() {
        return this.startSpeedMps;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getMaxSpeedMps() {
        return this.maxSpeedMps;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getEndSpeedMps() {
        return this.endSpeedMps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTotalDistance() {
        return this.totalDistance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getSpeedUpDistance() {
        return this.speedUpDistance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getCruiseDistance() {
        return this.cruiseDistance;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getSlowDownDistance() {
        return this.slowDownDistance;
    }

    @NotNull
    public final List<ReplayRouteStep> component8() {
        return this.steps;
    }

    @NotNull
    public final ReplayRouteSegment copy(double startSpeedMps, double maxSpeedMps, double endSpeedMps, double totalDistance, double speedUpDistance, double cruiseDistance, double slowDownDistance, @NotNull List<ReplayRouteStep> steps) {
        Intrinsics.j(steps, "steps");
        return new ReplayRouteSegment(startSpeedMps, maxSpeedMps, endSpeedMps, totalDistance, speedUpDistance, cruiseDistance, slowDownDistance, steps);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplayRouteSegment)) {
            return false;
        }
        ReplayRouteSegment replayRouteSegment = (ReplayRouteSegment) other;
        return Intrinsics.e(Double.valueOf(this.startSpeedMps), Double.valueOf(replayRouteSegment.startSpeedMps)) && Intrinsics.e(Double.valueOf(this.maxSpeedMps), Double.valueOf(replayRouteSegment.maxSpeedMps)) && Intrinsics.e(Double.valueOf(this.endSpeedMps), Double.valueOf(replayRouteSegment.endSpeedMps)) && Intrinsics.e(Double.valueOf(this.totalDistance), Double.valueOf(replayRouteSegment.totalDistance)) && Intrinsics.e(Double.valueOf(this.speedUpDistance), Double.valueOf(replayRouteSegment.speedUpDistance)) && Intrinsics.e(Double.valueOf(this.cruiseDistance), Double.valueOf(replayRouteSegment.cruiseDistance)) && Intrinsics.e(Double.valueOf(this.slowDownDistance), Double.valueOf(replayRouteSegment.slowDownDistance)) && Intrinsics.e(this.steps, replayRouteSegment.steps);
    }

    public final double getCruiseDistance() {
        return this.cruiseDistance;
    }

    public final double getEndSpeedMps() {
        return this.endSpeedMps;
    }

    public final double getMaxSpeedMps() {
        return this.maxSpeedMps;
    }

    public final double getSlowDownDistance() {
        return this.slowDownDistance;
    }

    public final double getSpeedUpDistance() {
        return this.speedUpDistance;
    }

    public final double getStartSpeedMps() {
        return this.startSpeedMps;
    }

    @NotNull
    public final List<ReplayRouteStep> getSteps() {
        return this.steps;
    }

    public final double getTotalDistance() {
        return this.totalDistance;
    }

    public int hashCode() {
        return (((((((((((((Double.hashCode(this.startSpeedMps) * 31) + Double.hashCode(this.maxSpeedMps)) * 31) + Double.hashCode(this.endSpeedMps)) * 31) + Double.hashCode(this.totalDistance)) * 31) + Double.hashCode(this.speedUpDistance)) * 31) + Double.hashCode(this.cruiseDistance)) * 31) + Double.hashCode(this.slowDownDistance)) * 31) + this.steps.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReplayRouteSegment(startSpeedMps=" + this.startSpeedMps + ", maxSpeedMps=" + this.maxSpeedMps + ", endSpeedMps=" + this.endSpeedMps + ", totalDistance=" + this.totalDistance + ", speedUpDistance=" + this.speedUpDistance + ", cruiseDistance=" + this.cruiseDistance + ", slowDownDistance=" + this.slowDownDistance + ", steps=" + this.steps + ')';
    }
}
