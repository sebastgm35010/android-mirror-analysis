package com.mapbox.navigation.core.routerefresh;

import com.mapbox.navigation.core.internal.RouteProgressData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0006HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001f\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherResult;", "", "primaryRouteRefresherResult", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "alternativesRouteRefresherResults", "", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;Ljava/util/List;)V", "getAlternativesRouteRefresherResults", "()Ljava/util/List;", "getPrimaryRouteRefresherResult", "()Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", "anyRequestFailed", "", "anySuccess", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoutesRefresherResult {

    @NotNull
    private final List<RouteRefresherResult<RouteProgressData>> alternativesRouteRefresherResults;

    @NotNull
    private final RouteRefresherResult<RouteProgressData> primaryRouteRefresherResult;

    public RoutesRefresherResult(@NotNull RouteRefresherResult<RouteProgressData> primaryRouteRefresherResult, @NotNull List<RouteRefresherResult<RouteProgressData>> alternativesRouteRefresherResults) {
        Intrinsics.j(primaryRouteRefresherResult, "primaryRouteRefresherResult");
        Intrinsics.j(alternativesRouteRefresherResults, "alternativesRouteRefresherResults");
        this.primaryRouteRefresherResult = primaryRouteRefresherResult;
        this.alternativesRouteRefresherResults = alternativesRouteRefresherResults;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoutesRefresherResult copy$default(RoutesRefresherResult routesRefresherResult, RouteRefresherResult routeRefresherResult, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            routeRefresherResult = routesRefresherResult.primaryRouteRefresherResult;
        }
        if ((i7 & 2) != 0) {
            list = routesRefresherResult.alternativesRouteRefresherResults;
        }
        return routesRefresherResult.copy(routeRefresherResult, list);
    }

    public final boolean anyRequestFailed() {
        if (this.primaryRouteRefresherResult.getStatus() != RouteRefresherStatus.FAILURE) {
            List<RouteRefresherResult<RouteProgressData>> list = this.alternativesRouteRefresherResults;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((RouteRefresherResult) it.next()).getStatus() == RouteRefresherStatus.FAILURE) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean anySuccess() {
        if (!this.primaryRouteRefresherResult.isSuccess()) {
            List<RouteRefresherResult<RouteProgressData>> list = this.alternativesRouteRefresherResults;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((RouteRefresherResult) it.next()).isSuccess()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final RouteRefresherResult<RouteProgressData> component1() {
        return this.primaryRouteRefresherResult;
    }

    @NotNull
    public final List<RouteRefresherResult<RouteProgressData>> component2() {
        return this.alternativesRouteRefresherResults;
    }

    @NotNull
    public final RoutesRefresherResult copy(@NotNull RouteRefresherResult<RouteProgressData> primaryRouteRefresherResult, @NotNull List<RouteRefresherResult<RouteProgressData>> alternativesRouteRefresherResults) {
        Intrinsics.j(primaryRouteRefresherResult, "primaryRouteRefresherResult");
        Intrinsics.j(alternativesRouteRefresherResults, "alternativesRouteRefresherResults");
        return new RoutesRefresherResult(primaryRouteRefresherResult, alternativesRouteRefresherResults);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutesRefresherResult)) {
            return false;
        }
        RoutesRefresherResult routesRefresherResult = (RoutesRefresherResult) other;
        return Intrinsics.e(this.primaryRouteRefresherResult, routesRefresherResult.primaryRouteRefresherResult) && Intrinsics.e(this.alternativesRouteRefresherResults, routesRefresherResult.alternativesRouteRefresherResults);
    }

    @NotNull
    public final List<RouteRefresherResult<RouteProgressData>> getAlternativesRouteRefresherResults() {
        return this.alternativesRouteRefresherResults;
    }

    @NotNull
    public final RouteRefresherResult<RouteProgressData> getPrimaryRouteRefresherResult() {
        return this.primaryRouteRefresherResult;
    }

    public int hashCode() {
        return (this.primaryRouteRefresherResult.hashCode() * 31) + this.alternativesRouteRefresherResults.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesRefresherResult(primaryRouteRefresherResult=" + this.primaryRouteRefresherResult + ", alternativesRouteRefresherResults=" + this.alternativesRouteRefresherResults + ')';
    }
}
