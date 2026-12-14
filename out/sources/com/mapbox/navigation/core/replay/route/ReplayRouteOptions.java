package com.mapbox.navigation.core.replay.route;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "", "frequency", "", "maxSpeedMps", "turnSpeedMps", "uTurnSpeedMps", "maxAcceleration", "minAcceleration", "(DDDDDD)V", "getFrequency", "()D", "getMaxAcceleration", "getMaxSpeedMps", "getMinAcceleration", "getTurnSpeedMps", "getUTurnSpeedMps", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions$Builder;", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayRouteOptions {
    private final double frequency;
    private final double maxAcceleration;
    private final double maxSpeedMps;
    private final double minAcceleration;
    private final double turnSpeedMps;
    private final double uTurnSpeedMps;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions$Builder;", "", "()V", "frequency", "", "maxAcceleration", "maxSpeedMps", "minAcceleration", "turnSpeedMps", "uTurnSpeedMps", "build", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "minSpeedMps", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private double frequency = 1.0d;
        private double maxSpeedMps = 30.0d;
        private double turnSpeedMps = 3.0d;
        private double uTurnSpeedMps = 1.0d;
        private double maxAcceleration = 3.0d;
        private double minAcceleration = -4.0d;

        @NotNull
        public final ReplayRouteOptions build() {
            return new ReplayRouteOptions(this.frequency, this.maxSpeedMps, this.turnSpeedMps, this.uTurnSpeedMps, this.maxAcceleration, this.minAcceleration, null);
        }

        @NotNull
        public final Builder frequency(double frequency) {
            this.frequency = frequency;
            return this;
        }

        @NotNull
        public final Builder maxAcceleration(double maxAcceleration) {
            this.maxAcceleration = maxAcceleration;
            return this;
        }

        @NotNull
        public final Builder maxSpeedMps(double maxSpeedMps) {
            this.maxSpeedMps = maxSpeedMps;
            return this;
        }

        @NotNull
        public final Builder minAcceleration(double minAcceleration) {
            this.minAcceleration = minAcceleration;
            return this;
        }

        @NotNull
        public final Builder turnSpeedMps(double minSpeedMps) {
            this.turnSpeedMps = minSpeedMps;
            return this;
        }

        @NotNull
        public final Builder uTurnSpeedMps(double uTurnSpeedMps) {
            this.uTurnSpeedMps = uTurnSpeedMps;
            return this;
        }
    }

    public /* synthetic */ ReplayRouteOptions(double d7, double d8, double d9, double d10, double d11, double d12, DefaultConstructorMarker defaultConstructorMarker) {
        this(d7, d8, d9, d10, d11, d12);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ReplayRouteOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.replay.route.ReplayRouteOptions");
        }
        ReplayRouteOptions replayRouteOptions = (ReplayRouteOptions) other;
        return this.frequency == replayRouteOptions.frequency && this.maxSpeedMps == replayRouteOptions.maxSpeedMps && this.turnSpeedMps == replayRouteOptions.turnSpeedMps && this.uTurnSpeedMps == replayRouteOptions.uTurnSpeedMps && this.maxAcceleration == replayRouteOptions.maxAcceleration && this.minAcceleration == replayRouteOptions.minAcceleration;
    }

    public final double getFrequency() {
        return this.frequency;
    }

    public final double getMaxAcceleration() {
        return this.maxAcceleration;
    }

    public final double getMaxSpeedMps() {
        return this.maxSpeedMps;
    }

    public final double getMinAcceleration() {
        return this.minAcceleration;
    }

    public final double getTurnSpeedMps() {
        return this.turnSpeedMps;
    }

    public final double getUTurnSpeedMps() {
        return this.uTurnSpeedMps;
    }

    public int hashCode() {
        return (((((((((Double.hashCode(this.frequency) * 31) + Double.hashCode(this.maxSpeedMps)) * 31) + Double.hashCode(this.turnSpeedMps)) * 31) + Double.hashCode(this.uTurnSpeedMps)) * 31) + Double.hashCode(this.maxAcceleration)) * 31) + Double.hashCode(this.minAcceleration);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.frequency(getFrequency());
        builder.maxSpeedMps(getMaxSpeedMps());
        builder.turnSpeedMps(getTurnSpeedMps());
        builder.uTurnSpeedMps(getUTurnSpeedMps());
        builder.maxAcceleration(getMaxAcceleration());
        builder.minAcceleration(getMinAcceleration());
        return builder;
    }

    @NotNull
    public String toString() {
        return "ReplayRouteOptions(frequency=" + this.frequency + ", maxSpeedMps=" + this.maxSpeedMps + ", turnSpeedMps=" + this.turnSpeedMps + ", uTurnSpeedMps=" + this.uTurnSpeedMps + ", maxAcceleration=" + this.maxAcceleration + ", minAcceleration=" + this.minAcceleration + ')';
    }

    private ReplayRouteOptions(double d7, double d8, double d9, double d10, double d11, double d12) {
        this.frequency = d7;
        this.maxSpeedMps = d8;
        this.turnSpeedMps = d9;
        this.uTurnSpeedMps = d10;
        this.maxAcceleration = d11;
        this.minAcceleration = d12;
    }
}
