package com.mapbox.navigation.base.internal.route;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.base.route.NavigationRoute;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0007J\b\u0010\u0010\u001a\u00020\nH\u0002J\u0014\u0010\u0011\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/RouteCompatibilityCache;", "", "()V", "MAX_CACHE_SIZE", "", "creationCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "Lcom/mapbox/navigation/base/internal/route/RouteCompatibilityCache$NavigationRoutePackage;", "cacheCreationResult", "", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "getFor", "directionsRoute", "maintainCacheSize", "setDirectionsSessionResult", "NavigationRoutePackage", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteCompatibilityCache {
    private static final int MAX_CACHE_SIZE = 3;

    @NotNull
    public static final RouteCompatibilityCache INSTANCE = new RouteCompatibilityCache();

    @NotNull
    private static final ConcurrentHashMap<DirectionsRoute, NavigationRoutePackage> creationCache = new ConcurrentHashMap<>(3);

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/RouteCompatibilityCache$NavigationRoutePackage;", "", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "timestamp", "", "(Lcom/mapbox/navigation/base/route/NavigationRoute;J)V", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getTimestamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final /* data */ class NavigationRoutePackage {

        @NotNull
        private final NavigationRoute route;
        private final long timestamp;

        public NavigationRoutePackage(@NotNull NavigationRoute route, long j7) {
            Intrinsics.j(route, "route");
            this.route = route;
            this.timestamp = j7;
        }

        public static /* synthetic */ NavigationRoutePackage copy$default(NavigationRoutePackage navigationRoutePackage, NavigationRoute navigationRoute, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                navigationRoute = navigationRoutePackage.route;
            }
            if ((i7 & 2) != 0) {
                j7 = navigationRoutePackage.timestamp;
            }
            return navigationRoutePackage.copy(navigationRoute, j7);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationRoute getRoute() {
            return this.route;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        @NotNull
        public final NavigationRoutePackage copy(@NotNull NavigationRoute route, long timestamp) {
            Intrinsics.j(route, "route");
            return new NavigationRoutePackage(route, timestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationRoutePackage)) {
                return false;
            }
            NavigationRoutePackage navigationRoutePackage = (NavigationRoutePackage) other;
            return Intrinsics.e(this.route, navigationRoutePackage.route) && this.timestamp == navigationRoutePackage.timestamp;
        }

        @NotNull
        public final NavigationRoute getRoute() {
            return this.route;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return (this.route.hashCode() * 31) + Long.hashCode(this.timestamp);
        }

        @NotNull
        public String toString() {
            return "NavigationRoutePackage(route=" + this.route + ", timestamp=" + this.timestamp + ')';
        }
    }

    private RouteCompatibilityCache() {
    }

    private final void maintainCacheSize() {
        ConcurrentHashMap<DirectionsRoute, NavigationRoutePackage> concurrentHashMap = creationCache;
        if (concurrentHashMap.size() > 3) {
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            for (Map.Entry<DirectionsRoute, NavigationRoutePackage> entry : concurrentHashMap.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
            List listJ0 = CollectionsKt___CollectionsKt.J0(arrayList, new Comparator() { // from class: com.mapbox.navigation.base.internal.route.RouteCompatibilityCache$maintainCacheSize$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t6, T t7) {
                    return b.d(Long.valueOf(((RouteCompatibilityCache.NavigationRoutePackage) ((Pair) t6).i()).getTimestamp()), Long.valueOf(((RouteCompatibilityCache.NavigationRoutePackage) ((Pair) t7).i()).getTimestamp()));
                }
            });
            Iterator it = CollectionsKt___CollectionsKt.M0(listJ0, listJ0.size() - 3).iterator();
            while (it.hasNext()) {
                creationCache.remove(((Pair) it.next()).h());
            }
        }
    }

    public final void cacheCreationResult(@NotNull List<NavigationRoute> routes) {
        Intrinsics.j(routes, "routes");
        for (NavigationRoute navigationRoute : routes) {
            creationCache.put(navigationRoute.getDirectionsRoute(), new NavigationRoutePackage(navigationRoute, System.nanoTime()));
        }
        maintainCacheSize();
    }

    @Nullable
    public final NavigationRoute getFor(@NotNull DirectionsRoute directionsRoute) {
        Intrinsics.j(directionsRoute, "directionsRoute");
        NavigationRoutePackage navigationRoutePackage = creationCache.get(directionsRoute);
        if (navigationRoutePackage == null) {
            return null;
        }
        return navigationRoutePackage.getRoute();
    }

    public final void setDirectionsSessionResult(@NotNull List<NavigationRoute> routes) {
        Intrinsics.j(routes, "routes");
        creationCache.clear();
        for (NavigationRoute navigationRoute : routes) {
            creationCache.put(navigationRoute.getDirectionsRoute(), new NavigationRoutePackage(navigationRoute, System.nanoTime()));
        }
        maintainCacheSize();
    }
}
