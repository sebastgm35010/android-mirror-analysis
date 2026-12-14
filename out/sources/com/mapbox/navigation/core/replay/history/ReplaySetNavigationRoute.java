package com.mapbox.navigation.core.replay.history;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.annotations.SerializedName;
import com.mapbox.navigation.base.route.NavigationRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplaySetNavigationRoute;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "eventTimestamp", "", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(DLcom/mapbox/navigation/base/route/NavigationRoute;)V", "getEventTimestamp", "()D", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "equals", "", "other", "", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/replay/history/ReplaySetNavigationRoute$Builder;", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplaySetNavigationRoute implements ReplayEventBase {

    @SerializedName("event_timestamp")
    private final double eventTimestamp;

    @SerializedName(PlaceTypes.ROUTE)
    @Nullable
    private final NavigationRoute route;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplaySetNavigationRoute$Builder;", "", "eventTimestamp", "", "(D)V", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "build", "Lcom/mapbox/navigation/core/replay/history/ReplaySetNavigationRoute;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private final double eventTimestamp;

        @Nullable
        private NavigationRoute route;

        public Builder(double d7) {
            this.eventTimestamp = d7;
        }

        @NotNull
        public final ReplaySetNavigationRoute build() {
            return new ReplaySetNavigationRoute(this.eventTimestamp, this.route, null);
        }

        @NotNull
        public final Builder route(@Nullable NavigationRoute route) {
            this.route = route;
            return this;
        }
    }

    public /* synthetic */ ReplaySetNavigationRoute(double d7, NavigationRoute navigationRoute, DefaultConstructorMarker defaultConstructorMarker) {
        this(d7, navigationRoute);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ReplaySetNavigationRoute.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.replay.history.ReplaySetNavigationRoute");
        }
        ReplaySetNavigationRoute replaySetNavigationRoute = (ReplaySetNavigationRoute) other;
        return getEventTimestamp() == replaySetNavigationRoute.getEventTimestamp() && Intrinsics.e(this.route, replaySetNavigationRoute.route);
    }

    @Override // com.mapbox.navigation.core.replay.history.ReplayEventBase
    public double getEventTimestamp() {
        return this.eventTimestamp;
    }

    @Nullable
    public final NavigationRoute getRoute() {
        return this.route;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(getEventTimestamp()) * 31;
        NavigationRoute navigationRoute = this.route;
        return iHashCode + (navigationRoute == null ? 0 : navigationRoute.hashCode());
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(getEventTimestamp()).route(this.route);
    }

    @NotNull
    public String toString() {
        return "ReplaySetNavigationRoute(eventTimestamp=" + getEventTimestamp() + ", route=" + this.route + ')';
    }

    private ReplaySetNavigationRoute(double d7, NavigationRoute navigationRoute) {
        this.eventTimestamp = d7;
        this.route = navigationRoute;
    }
}
