package com.mapbox.navigation.core.replay.route;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions;", "", "replayRouteOptions", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "locationResetEnabled", "", "decodeMinDistance", "", "(Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;ZD)V", "getDecodeMinDistance", "()D", "getLocationResetEnabled", "()Z", "getReplayRouteOptions", "()Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions$Builder;", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class ReplayRouteSessionOptions {
    private final double decodeMinDistance;
    private final boolean locationResetEnabled;

    @NotNull
    private final ReplayRouteOptions replayRouteOptions;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions$Builder;", "", "()V", "decodeMinDistance", "", "locationResetEnabled", "", "replayRouteOptions", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "build", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions;", "decodeDistance", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @ExperimentalPreviewMapboxNavigationAPI
    public static final class Builder {

        @NotNull
        private ReplayRouteOptions replayRouteOptions = new ReplayRouteOptions.Builder().build();
        private boolean locationResetEnabled = true;
        private double decodeMinDistance = 100.0d;

        @NotNull
        public final ReplayRouteSessionOptions build() {
            return new ReplayRouteSessionOptions(this.replayRouteOptions, this.locationResetEnabled, this.decodeMinDistance, null);
        }

        @NotNull
        public final Builder decodeMinDistance(double decodeDistance) {
            this.decodeMinDistance = decodeDistance;
            return this;
        }

        @NotNull
        public final Builder locationResetEnabled(boolean locationResetEnabled) {
            this.locationResetEnabled = locationResetEnabled;
            return this;
        }

        @NotNull
        public final Builder replayRouteOptions(@NotNull ReplayRouteOptions replayRouteOptions) {
            Intrinsics.j(replayRouteOptions, "replayRouteOptions");
            this.replayRouteOptions = replayRouteOptions;
            return this;
        }
    }

    public /* synthetic */ ReplayRouteSessionOptions(ReplayRouteOptions replayRouteOptions, boolean z6, double d7, DefaultConstructorMarker defaultConstructorMarker) {
        this(replayRouteOptions, z6, d7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ReplayRouteSessionOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.replay.route.ReplayRouteSessionOptions");
        }
        ReplayRouteSessionOptions replayRouteSessionOptions = (ReplayRouteSessionOptions) other;
        return Intrinsics.e(this.replayRouteOptions, replayRouteSessionOptions.replayRouteOptions) && this.locationResetEnabled == replayRouteSessionOptions.locationResetEnabled && this.decodeMinDistance == replayRouteSessionOptions.decodeMinDistance;
    }

    public final double getDecodeMinDistance() {
        return this.decodeMinDistance;
    }

    public final boolean getLocationResetEnabled() {
        return this.locationResetEnabled;
    }

    @NotNull
    public final ReplayRouteOptions getReplayRouteOptions() {
        return this.replayRouteOptions;
    }

    public int hashCode() {
        return (((this.replayRouteOptions.hashCode() * 31) + Boolean.hashCode(this.locationResetEnabled)) * 31) + Double.hashCode(this.decodeMinDistance);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.replayRouteOptions(getReplayRouteOptions());
        builder.locationResetEnabled(getLocationResetEnabled());
        builder.decodeMinDistance(getDecodeMinDistance());
        return builder;
    }

    @NotNull
    public String toString() {
        return "ReplayRouteSessionOptions(replayRouteOptions=" + this.replayRouteOptions + ", locationResetEnabled=" + this.locationResetEnabled + ", decodeMinDistance=" + this.decodeMinDistance + ')';
    }

    private ReplayRouteSessionOptions(ReplayRouteOptions replayRouteOptions, boolean z6, double d7) {
        this.replayRouteOptions = replayRouteOptions;
        this.locationResetEnabled = z6;
        this.decodeMinDistance = d7;
    }
}
