package com.mapbox.navigation.core.routerefresh;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.route.NavigationRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0011\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J2\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0006\u0010\u001a\u001a\u00020\u0016J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", ExifInterface.GPS_DIRECTION_TRUE, "", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routeProgressData", "status", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherStatus;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Ljava/lang/Object;Lcom/mapbox/navigation/core/routerefresh/RouteRefresherStatus;)V", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getRouteProgressData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getStatus", "()Lcom/mapbox/navigation/core/routerefresh/RouteRefresherStatus;", "component1", "component2", "component3", "copy", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Ljava/lang/Object;Lcom/mapbox/navigation/core/routerefresh/RouteRefresherStatus;)Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", "equals", "", "other", "hashCode", "", "isSuccess", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteRefresherResult<T> {

    @NotNull
    private final NavigationRoute route;
    private final T routeProgressData;

    @NotNull
    private final RouteRefresherStatus status;

    public RouteRefresherResult(@NotNull NavigationRoute route, T t6, @NotNull RouteRefresherStatus status) {
        Intrinsics.j(route, "route");
        Intrinsics.j(status, "status");
        this.route = route;
        this.routeProgressData = t6;
        this.status = status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteRefresherResult copy$default(RouteRefresherResult routeRefresherResult, NavigationRoute navigationRoute, Object obj, RouteRefresherStatus routeRefresherStatus, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            navigationRoute = routeRefresherResult.route;
        }
        if ((i7 & 2) != 0) {
            obj = routeRefresherResult.routeProgressData;
        }
        if ((i7 & 4) != 0) {
            routeRefresherStatus = routeRefresherResult.status;
        }
        return routeRefresherResult.copy(navigationRoute, obj, routeRefresherStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NavigationRoute getRoute() {
        return this.route;
    }

    public final T component2() {
        return this.routeProgressData;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RouteRefresherStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final RouteRefresherResult<T> copy(@NotNull NavigationRoute route, T routeProgressData, @NotNull RouteRefresherStatus status) {
        Intrinsics.j(route, "route");
        Intrinsics.j(status, "status");
        return new RouteRefresherResult<>(route, routeProgressData, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteRefresherResult)) {
            return false;
        }
        RouteRefresherResult routeRefresherResult = (RouteRefresherResult) other;
        return Intrinsics.e(this.route, routeRefresherResult.route) && Intrinsics.e(this.routeProgressData, routeRefresherResult.routeProgressData) && this.status == routeRefresherResult.status;
    }

    @NotNull
    public final NavigationRoute getRoute() {
        return this.route;
    }

    public final T getRouteProgressData() {
        return this.routeProgressData;
    }

    @NotNull
    public final RouteRefresherStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.route.hashCode() * 31;
        T t6 = this.routeProgressData;
        return ((iHashCode + (t6 == null ? 0 : t6.hashCode())) * 31) + this.status.hashCode();
    }

    public final boolean isSuccess() {
        return this.status == RouteRefresherStatus.SUCCESS;
    }

    @NotNull
    public String toString() {
        return "RouteRefresherResult(route=" + this.route + ", routeProgressData=" + this.routeProgressData + ", status=" + this.status + ')';
    }
}
