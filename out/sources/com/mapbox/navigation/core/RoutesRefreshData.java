package com.mapbox.navigation.core;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.internal.RouteProgressData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R%\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/core/RoutesRefreshData;", "", "primaryRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "primaryRouteProgressData", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "alternativeRoutesProgressData", "", "Lkotlin/Pair;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigation/core/internal/RouteProgressData;Ljava/util/List;)V", "allRoutesRefreshData", "getAllRoutesRefreshData", "()Ljava/util/List;", "getAlternativeRoutesProgressData", "getPrimaryRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getPrimaryRouteProgressData", "()Lcom/mapbox/navigation/core/internal/RouteProgressData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoutesRefreshData {

    @NotNull
    private final List<Pair<NavigationRoute, RouteProgressData>> allRoutesRefreshData;

    @NotNull
    private final List<Pair<NavigationRoute, RouteProgressData>> alternativeRoutesProgressData;

    @NotNull
    private final NavigationRoute primaryRoute;

    @NotNull
    private final RouteProgressData primaryRouteProgressData;

    public RoutesRefreshData(@NotNull NavigationRoute primaryRoute, @NotNull RouteProgressData primaryRouteProgressData, @NotNull List<Pair<NavigationRoute, RouteProgressData>> alternativeRoutesProgressData) {
        Intrinsics.j(primaryRoute, "primaryRoute");
        Intrinsics.j(primaryRouteProgressData, "primaryRouteProgressData");
        Intrinsics.j(alternativeRoutesProgressData, "alternativeRoutesProgressData");
        this.primaryRoute = primaryRoute;
        this.primaryRouteProgressData = primaryRouteProgressData;
        this.alternativeRoutesProgressData = alternativeRoutesProgressData;
        this.allRoutesRefreshData = CollectionsKt___CollectionsKt.A0(kotlin.collections.e.e(TuplesKt.a(primaryRoute, primaryRouteProgressData)), alternativeRoutesProgressData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoutesRefreshData copy$default(RoutesRefreshData routesRefreshData, NavigationRoute navigationRoute, RouteProgressData routeProgressData, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            navigationRoute = routesRefreshData.primaryRoute;
        }
        if ((i7 & 2) != 0) {
            routeProgressData = routesRefreshData.primaryRouteProgressData;
        }
        if ((i7 & 4) != 0) {
            list = routesRefreshData.alternativeRoutesProgressData;
        }
        return routesRefreshData.copy(navigationRoute, routeProgressData, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NavigationRoute getPrimaryRoute() {
        return this.primaryRoute;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RouteProgressData getPrimaryRouteProgressData() {
        return this.primaryRouteProgressData;
    }

    @NotNull
    public final List<Pair<NavigationRoute, RouteProgressData>> component3() {
        return this.alternativeRoutesProgressData;
    }

    @NotNull
    public final RoutesRefreshData copy(@NotNull NavigationRoute primaryRoute, @NotNull RouteProgressData primaryRouteProgressData, @NotNull List<Pair<NavigationRoute, RouteProgressData>> alternativeRoutesProgressData) {
        Intrinsics.j(primaryRoute, "primaryRoute");
        Intrinsics.j(primaryRouteProgressData, "primaryRouteProgressData");
        Intrinsics.j(alternativeRoutesProgressData, "alternativeRoutesProgressData");
        return new RoutesRefreshData(primaryRoute, primaryRouteProgressData, alternativeRoutesProgressData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutesRefreshData)) {
            return false;
        }
        RoutesRefreshData routesRefreshData = (RoutesRefreshData) other;
        return Intrinsics.e(this.primaryRoute, routesRefreshData.primaryRoute) && Intrinsics.e(this.primaryRouteProgressData, routesRefreshData.primaryRouteProgressData) && Intrinsics.e(this.alternativeRoutesProgressData, routesRefreshData.alternativeRoutesProgressData);
    }

    @NotNull
    public final List<Pair<NavigationRoute, RouteProgressData>> getAllRoutesRefreshData() {
        return this.allRoutesRefreshData;
    }

    @NotNull
    public final List<Pair<NavigationRoute, RouteProgressData>> getAlternativeRoutesProgressData() {
        return this.alternativeRoutesProgressData;
    }

    @NotNull
    public final NavigationRoute getPrimaryRoute() {
        return this.primaryRoute;
    }

    @NotNull
    public final RouteProgressData getPrimaryRouteProgressData() {
        return this.primaryRouteProgressData;
    }

    public int hashCode() {
        return (((this.primaryRoute.hashCode() * 31) + this.primaryRouteProgressData.hashCode()) * 31) + this.alternativeRoutesProgressData.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesRefreshData(primaryRoute=" + this.primaryRoute + ", primaryRouteProgressData=" + this.primaryRouteProgressData + ", alternativeRoutesProgressData=" + this.alternativeRoutesProgressData + ')';
    }
}
