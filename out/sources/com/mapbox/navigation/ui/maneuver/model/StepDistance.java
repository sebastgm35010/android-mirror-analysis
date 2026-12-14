package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.navigation.base.formatter.DistanceFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001d\u0010\u0016\u001a\u00020\u0012*\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;", "", "distanceFormatter", "Lcom/mapbox/navigation/base/formatter/DistanceFormatter;", "totalDistance", "", "distanceRemaining", "(Lcom/mapbox/navigation/base/formatter/DistanceFormatter;DLjava/lang/Double;)V", "getDistanceFormatter", "()Lcom/mapbox/navigation/base/formatter/DistanceFormatter;", "getDistanceRemaining", "()Ljava/lang/Double;", "setDistanceRemaining", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTotalDistance", "()D", "equals", "", "other", "hashCode", "", "notEqualDelta", "(Ljava/lang/Double;Ljava/lang/Double;)Z", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class StepDistance {

    @NotNull
    private final DistanceFormatter distanceFormatter;

    @Nullable
    private Double distanceRemaining;
    private final double totalDistance;

    public StepDistance(@NotNull DistanceFormatter distanceFormatter, double d7, @Nullable Double d8) {
        Intrinsics.j(distanceFormatter, "distanceFormatter");
        this.distanceFormatter = distanceFormatter;
        this.totalDistance = d7;
        this.distanceRemaining = d8;
    }

    private final boolean notEqualDelta(Double d7, Double d8) {
        Boolean boolValueOf;
        if (d7 == null || d8 == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(Math.abs((d7.doubleValue() / d8.doubleValue()) - ((double) 1)) > 0.1d);
        }
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(StepDistance.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.StepDistance");
        }
        StepDistance stepDistance = (StepDistance) other;
        return (notEqualDelta(Double.valueOf(this.totalDistance), Double.valueOf(stepDistance.totalDistance)) || notEqualDelta(this.distanceRemaining, stepDistance.distanceRemaining)) ? false : true;
    }

    @NotNull
    public final DistanceFormatter getDistanceFormatter() {
        return this.distanceFormatter;
    }

    @Nullable
    public final Double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public final double getTotalDistance() {
        return this.totalDistance;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.totalDistance) * 31;
        Double d7 = this.distanceRemaining;
        return iHashCode + (d7 != null ? d7.hashCode() : 0);
    }

    public final void setDistanceRemaining(@Nullable Double d7) {
        this.distanceRemaining = d7;
    }
}
