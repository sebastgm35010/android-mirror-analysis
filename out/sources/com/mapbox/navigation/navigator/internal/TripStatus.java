package com.mapbox.navigation.navigator.internal;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigator.NavigationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/TripStatus;", "", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "navigationStatus", "Lcom/mapbox/navigator/NavigationStatus;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigator/NavigationStatus;)V", "getNavigationStatus", "()Lcom/mapbox/navigator/NavigationStatus;", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TripStatus {

    @NotNull
    private final NavigationStatus navigationStatus;

    @Nullable
    private final NavigationRoute route;

    public TripStatus(@Nullable NavigationRoute navigationRoute, @NotNull NavigationStatus navigationStatus) {
        Intrinsics.j(navigationStatus, "navigationStatus");
        this.route = navigationRoute;
        this.navigationStatus = navigationStatus;
    }

    public static /* synthetic */ TripStatus copy$default(TripStatus tripStatus, NavigationRoute navigationRoute, NavigationStatus navigationStatus, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            navigationRoute = tripStatus.route;
        }
        if ((i7 & 2) != 0) {
            navigationStatus = tripStatus.navigationStatus;
        }
        return tripStatus.copy(navigationRoute, navigationStatus);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NavigationRoute getRoute() {
        return this.route;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NavigationStatus getNavigationStatus() {
        return this.navigationStatus;
    }

    @NotNull
    public final TripStatus copy(@Nullable NavigationRoute route, @NotNull NavigationStatus navigationStatus) {
        Intrinsics.j(navigationStatus, "navigationStatus");
        return new TripStatus(route, navigationStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripStatus)) {
            return false;
        }
        TripStatus tripStatus = (TripStatus) other;
        return Intrinsics.e(this.route, tripStatus.route) && Intrinsics.e(this.navigationStatus, tripStatus.navigationStatus);
    }

    @NotNull
    public final NavigationStatus getNavigationStatus() {
        return this.navigationStatus;
    }

    @Nullable
    public final NavigationRoute getRoute() {
        return this.route;
    }

    public int hashCode() {
        NavigationRoute navigationRoute = this.route;
        return ((navigationRoute == null ? 0 : navigationRoute.hashCode()) * 31) + this.navigationStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripStatus(route=" + this.route + ", navigationStatus=" + this.navigationStatus + ')';
    }
}
