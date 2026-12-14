package com.mapbox.navigation.base.route;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.base.route.RouteAlternativesOptions, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/base/route/RouteAlternativesOptions;", "", "intervalMillis", "", "avoidManeuverSeconds", "", "(JI)V", "getAvoidManeuverSeconds", "()I", "getIntervalMillis", "()J", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/base/route/RouteAlternativesOptions$Builder;", "toString", "", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteRefreshOptions {
    private final int avoidManeuverSeconds;
    private final long intervalMillis;

    /* JADX INFO: renamed from: com.mapbox.navigation.base.route.RouteAlternativesOptions$Builder */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/route/RouteAlternativesOptions$Builder;", "", "()V", "avoidManeuverSeconds", "", "intervalMillis", "", "build", "Lcom/mapbox/navigation/base/route/RouteAlternativesOptions;", "Companion", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Deprecated
        private static final int MINIMUM_AVOID_MANEUVER_SECONDS = 0;

        @NotNull
        private static final Companion Companion = new Companion(null);

        @Deprecated
        private static final long MINIMUM_REQUEST_ALTERNATIVES_INTERVAL = TimeUnit.SECONDS.toMillis(30);
        private long intervalMillis = TimeUnit.MINUTES.toMillis(5);
        private int avoidManeuverSeconds = 8;

        /* JADX INFO: renamed from: com.mapbox.navigation.base.route.RouteAlternativesOptions$Builder$Companion */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/route/RouteAlternativesOptions$Builder$Companion;", "", "()V", "MINIMUM_AVOID_MANEUVER_SECONDS", "", "MINIMUM_REQUEST_ALTERNATIVES_INTERVAL", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        @NotNull
        public final Builder avoidManeuverSeconds(int avoidManeuverSeconds) {
            if (avoidManeuverSeconds >= 0) {
                this.avoidManeuverSeconds = avoidManeuverSeconds;
                return this;
            }
            throw new IllegalStateException(("avoidManeuverSeconds out of range " + avoidManeuverSeconds + " < 0").toString());
        }

        @NotNull
        public final RouteRefreshOptions build() {
            return new RouteRefreshOptions(this.intervalMillis, this.avoidManeuverSeconds, null);
        }

        @NotNull
        public final Builder intervalMillis(long intervalMillis) {
            long j7 = MINIMUM_REQUEST_ALTERNATIVES_INTERVAL;
            if (intervalMillis >= j7) {
                this.intervalMillis = intervalMillis;
                return this;
            }
            throw new IllegalStateException(("Route alternatives interval out of range " + intervalMillis + " < " + j7).toString());
        }
    }

    public /* synthetic */ RouteRefreshOptions(long j7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j7, i7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteRefreshOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.route.RouteAlternativesOptions");
        }
        RouteRefreshOptions routeRefreshOptions = (RouteRefreshOptions) other;
        return this.intervalMillis == routeRefreshOptions.intervalMillis && this.avoidManeuverSeconds == routeRefreshOptions.avoidManeuverSeconds;
    }

    public final int getAvoidManeuverSeconds() {
        return this.avoidManeuverSeconds;
    }

    public final long getIntervalMillis() {
        return this.intervalMillis;
    }

    public int hashCode() {
        return (Long.hashCode(this.intervalMillis) * 31) + this.avoidManeuverSeconds;
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.intervalMillis(getIntervalMillis());
        builder.avoidManeuverSeconds(getAvoidManeuverSeconds());
        return builder;
    }

    @NotNull
    public String toString() {
        return "RouteRefreshOptions(intervalMillis=" + this.intervalMillis + ", avoidManeuverSeconds=" + this.avoidManeuverSeconds + ')';
    }

    private RouteRefreshOptions(long j7, int i7) {
        this.intervalMillis = j7;
        this.avoidManeuverSeconds = i7;
    }
}
