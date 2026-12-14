package com.mapbox.navigation.core.arrival;

import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.mapbox.navigation.core.arrival.ArrivalProgressObserver;
import com.mapbox.navigation.core.trip.session.LegIndexUpdatedCallback;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import com.mapbox.navigation.core.trip.session.TripSession;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\tJ\u0006\u0010\u001e\u001a\u00020\u000fJ\u000e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\tR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "tripSession", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "(Lcom/mapbox/navigation/core/trip/session/TripSession;)V", "arrivalController", "Lcom/mapbox/navigation/core/arrival/ArrivalController;", "arrivalObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/arrival/ArrivalObserver;", "routeArrived", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routeLegArrived", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "attach", "", "doFinalDestinationArrival", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "doOnWaypointArrival", "routeLegProgress", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "hasMoreLegs", "", "navigateNextRouteLeg", "callback", "Lcom/mapbox/navigation/core/trip/session/LegIndexUpdatedCallback;", "onRouteProgressChanged", "registerObserver", "arrivalObserver", "unregisterAllObservers", "unregisterObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ArrivalProgressObserver implements RouteProgressObserver {

    @NotNull
    private ArrivalController arrivalController;

    @NotNull
    private final CopyOnWriteArraySet<ArrivalObserver> arrivalObservers;

    @Nullable
    private NavigationRoute routeArrived;

    @Nullable
    private RouteLeg routeLegArrived;

    @NotNull
    private final TripSession tripSession;

    public ArrivalProgressObserver(@NotNull TripSession tripSession) {
        Intrinsics.j(tripSession, "tripSession");
        this.tripSession = tripSession;
        this.arrivalController = new AutoArrivalController();
        this.arrivalObservers = new CopyOnWriteArraySet<>();
    }

    private final void doFinalDestinationArrival(RouteProgress routeProgress) {
        if (Intrinsics.e(this.routeArrived, routeProgress.getNavigationRoute())) {
            return;
        }
        this.routeArrived = routeProgress.getNavigationRoute();
        Iterator<T> it = this.arrivalObservers.iterator();
        while (it.hasNext()) {
            ((ArrivalObserver) it.next()).onFinalDestinationArrival(routeProgress);
        }
    }

    private final void doOnWaypointArrival(RouteProgress routeProgress, RouteLegProgress routeLegProgress) {
        if (!Intrinsics.e(this.routeLegArrived, routeLegProgress.getRouteLeg())) {
            this.routeLegArrived = routeLegProgress.getRouteLeg();
            Iterator<T> it = this.arrivalObservers.iterator();
            while (it.hasNext()) {
                ((ArrivalObserver) it.next()).onWaypointArrival(routeProgress);
            }
        }
        if (this.arrivalController.navigateNextRouteLeg(routeLegProgress)) {
            navigateNextRouteLeg(null);
        }
    }

    private final boolean hasMoreLegs(RouteProgress routeProgress) {
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        Integer numValueOf = currentLegProgress == null ? null : Integer.valueOf(currentLegProgress.getLegIndex());
        List<RouteLeg> listLegs = routeProgress.getNavigationRoute().getDirectionsRoute().legs();
        Integer numValueOf2 = listLegs != null ? Integer.valueOf(f.m(listLegs)) : null;
        return (numValueOf == null || numValueOf2 == null || numValueOf.intValue() >= numValueOf2.intValue()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navigateNextRouteLeg$lambda-1, reason: not valid java name */
    public static final void m1994navigateNextRouteLeg$lambda1(ArrivalProgressObserver this$0, LegIndexUpdatedCallback legIndexUpdatedCallback, RouteLegProgress routeLegProgress, boolean z6) {
        Intrinsics.j(this$0, "this$0");
        if (z6) {
            Iterator<T> it = this$0.arrivalObservers.iterator();
            while (it.hasNext()) {
                ((ArrivalObserver) it.next()).onNextRouteLegStart(routeLegProgress);
            }
        }
        if (legIndexUpdatedCallback == null) {
            return;
        }
        legIndexUpdatedCallback.onLegIndexUpdatedCallback(z6);
    }

    public final void attach(@NotNull ArrivalController arrivalController) {
        Intrinsics.j(arrivalController, "arrivalController");
        this.arrivalController = arrivalController;
    }

    public final void navigateNextRouteLeg(@Nullable final LegIndexUpdatedCallback callback) {
        NavigationRoute navigationRoute;
        DirectionsRoute directionsRoute;
        List<RouteLeg> listLegs;
        RouteProgress routeProgress = this.tripSession.getRouteProgress();
        Integer numValueOf = (routeProgress == null || (navigationRoute = routeProgress.getNavigationRoute()) == null || (directionsRoute = navigationRoute.getDirectionsRoute()) == null || (listLegs = directionsRoute.legs()) == null) ? null : Integer.valueOf(listLegs.size());
        if (numValueOf == null) {
            if (callback == null) {
                return;
            }
            callback.onLegIndexUpdatedCallback(false);
            return;
        }
        final RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        Integer numValueOf2 = currentLegProgress != null ? Integer.valueOf(currentLegProgress.getLegIndex()) : null;
        if (numValueOf2 == null) {
            if (callback == null) {
                return;
            }
            callback.onLegIndexUpdatedCallback(false);
            return;
        }
        int iIntValue = numValueOf2.intValue() + 1;
        if (iIntValue < numValueOf.intValue()) {
            this.tripSession.updateLegIndex(iIntValue, new LegIndexUpdatedCallback() { // from class: r.a
                @Override // com.mapbox.navigation.core.trip.session.LegIndexUpdatedCallback
                public final void onLegIndexUpdatedCallback(boolean z6) {
                    ArrivalProgressObserver.m1994navigateNextRouteLeg$lambda1(this.f60072a, callback, currentLegProgress, z6);
                }
            });
        } else {
            if (callback == null) {
                return;
            }
            callback.onLegIndexUpdatedCallback(false);
        }
    }

    @Override // com.mapbox.navigation.core.trip.session.RouteProgressObserver
    public void onRouteProgressChanged(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        if (currentLegProgress == null || routeProgress.getCurrentState() != RouteProgressState.COMPLETE || routeProgress.getStale()) {
            return;
        }
        boolean zHasMoreLegs = hasMoreLegs(routeProgress);
        if (zHasMoreLegs) {
            doOnWaypointArrival(routeProgress, currentLegProgress);
        } else {
            if (zHasMoreLegs) {
                return;
            }
            doFinalDestinationArrival(routeProgress);
        }
    }

    public final void registerObserver(@NotNull ArrivalObserver arrivalObserver) {
        Intrinsics.j(arrivalObserver, "arrivalObserver");
        this.arrivalObservers.add(arrivalObserver);
    }

    public final void unregisterAllObservers() {
        this.arrivalObservers.clear();
    }

    public final void unregisterObserver(@NotNull ArrivalObserver arrivalObserver) {
        Intrinsics.j(arrivalObserver, "arrivalObserver");
        this.arrivalObservers.remove(arrivalObserver);
    }
}
