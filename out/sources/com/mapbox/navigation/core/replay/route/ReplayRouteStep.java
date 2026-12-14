package com.mapbox.navigation.core.replay.route;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteStep;", "", "timeSeconds", "", "acceleration", "speedMps", "positionMeters", "(DDDD)V", "getAcceleration", "()D", "getPositionMeters", "getSpeedMps", "getTimeSeconds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ReplayRouteStep {
    private final double acceleration;
    private final double positionMeters;
    private final double speedMps;
    private final double timeSeconds;

    public ReplayRouteStep(double d7, double d8, double d9, double d10) {
        this.timeSeconds = d7;
        this.acceleration = d8;
        this.speedMps = d9;
        this.positionMeters = d10;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getTimeSeconds() {
        return this.timeSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getAcceleration() {
        return this.acceleration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSpeedMps() {
        return this.speedMps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getPositionMeters() {
        return this.positionMeters;
    }

    @NotNull
    public final ReplayRouteStep copy(double timeSeconds, double acceleration, double speedMps, double positionMeters) {
        return new ReplayRouteStep(timeSeconds, acceleration, speedMps, positionMeters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplayRouteStep)) {
            return false;
        }
        ReplayRouteStep replayRouteStep = (ReplayRouteStep) other;
        return Intrinsics.e(Double.valueOf(this.timeSeconds), Double.valueOf(replayRouteStep.timeSeconds)) && Intrinsics.e(Double.valueOf(this.acceleration), Double.valueOf(replayRouteStep.acceleration)) && Intrinsics.e(Double.valueOf(this.speedMps), Double.valueOf(replayRouteStep.speedMps)) && Intrinsics.e(Double.valueOf(this.positionMeters), Double.valueOf(replayRouteStep.positionMeters));
    }

    public final double getAcceleration() {
        return this.acceleration;
    }

    public final double getPositionMeters() {
        return this.positionMeters;
    }

    public final double getSpeedMps() {
        return this.speedMps;
    }

    public final double getTimeSeconds() {
        return this.timeSeconds;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.timeSeconds) * 31) + Double.hashCode(this.acceleration)) * 31) + Double.hashCode(this.speedMps)) * 31) + Double.hashCode(this.positionMeters);
    }

    @NotNull
    public String toString() {
        return "ReplayRouteStep(timeSeconds=" + this.timeSeconds + ", acceleration=" + this.acceleration + ", speedMps=" + this.speedMps + ", positionMeters=" + this.positionMeters + ')';
    }
}
