package com.mapbox.navigation.ui.tripprogress;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction;", "", "()V", "CalculateTripDetails", "CalculateTripProgress", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction$CalculateTripDetails;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction$CalculateTripProgress;", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class TripProgressAction {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction$CalculateTripDetails;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)V", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CalculateTripDetails extends TripProgressAction {

        @NotNull
        private final NavigationRoute route;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CalculateTripDetails(@NotNull NavigationRoute route) {
            super(null);
            Intrinsics.j(route, "route");
            this.route = route;
        }

        public static /* synthetic */ CalculateTripDetails copy$default(CalculateTripDetails calculateTripDetails, NavigationRoute navigationRoute, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                navigationRoute = calculateTripDetails.route;
            }
            return calculateTripDetails.copy(navigationRoute);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationRoute getRoute() {
            return this.route;
        }

        @NotNull
        public final CalculateTripDetails copy(@NotNull NavigationRoute route) {
            Intrinsics.j(route, "route");
            return new CalculateTripDetails(route);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CalculateTripDetails) && Intrinsics.e(this.route, ((CalculateTripDetails) other).route);
        }

        @NotNull
        public final NavigationRoute getRoute() {
            return this.route;
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        @NotNull
        public String toString() {
            return "CalculateTripDetails(route=" + this.route + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction$CalculateTripProgress;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;)V", "getRouteProgress", "()Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CalculateTripProgress extends TripProgressAction {

        @NotNull
        private final RouteProgress routeProgress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CalculateTripProgress(@NotNull RouteProgress routeProgress) {
            super(null);
            Intrinsics.j(routeProgress, "routeProgress");
            this.routeProgress = routeProgress;
        }

        public static /* synthetic */ CalculateTripProgress copy$default(CalculateTripProgress calculateTripProgress, RouteProgress routeProgress, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                routeProgress = calculateTripProgress.routeProgress;
            }
            return calculateTripProgress.copy(routeProgress);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteProgress getRouteProgress() {
            return this.routeProgress;
        }

        @NotNull
        public final CalculateTripProgress copy(@NotNull RouteProgress routeProgress) {
            Intrinsics.j(routeProgress, "routeProgress");
            return new CalculateTripProgress(routeProgress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CalculateTripProgress) && Intrinsics.e(this.routeProgress, ((CalculateTripProgress) other).routeProgress);
        }

        @NotNull
        public final RouteProgress getRouteProgress() {
            return this.routeProgress;
        }

        public int hashCode() {
            return this.routeProgress.hashCode();
        }

        @NotNull
        public String toString() {
            return "CalculateTripProgress(routeProgress=" + this.routeProgress + ')';
        }
    }

    public /* synthetic */ TripProgressAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TripProgressAction() {
    }
}
