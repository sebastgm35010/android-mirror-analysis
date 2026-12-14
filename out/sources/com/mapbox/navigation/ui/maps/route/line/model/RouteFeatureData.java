package com.mapbox.navigation.ui.maps.route.line.model;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.navigation.base.route.NavigationRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteFeatureData;", "", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "lineString", "Lcom/mapbox/geojson/LineString;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/geojson/FeatureCollection;Lcom/mapbox/geojson/LineString;)V", "getFeatureCollection", "()Lcom/mapbox/geojson/FeatureCollection;", "getLineString", "()Lcom/mapbox/geojson/LineString;", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteFeatureData {

    @NotNull
    private final FeatureCollection featureCollection;

    @NotNull
    private final LineString lineString;

    @NotNull
    private final NavigationRoute route;

    public RouteFeatureData(@NotNull NavigationRoute route, @NotNull FeatureCollection featureCollection, @NotNull LineString lineString) {
        Intrinsics.j(route, "route");
        Intrinsics.j(featureCollection, "featureCollection");
        Intrinsics.j(lineString, "lineString");
        this.route = route;
        this.featureCollection = featureCollection;
        this.lineString = lineString;
    }

    public static /* synthetic */ RouteFeatureData copy$default(RouteFeatureData routeFeatureData, NavigationRoute navigationRoute, FeatureCollection featureCollection, LineString lineString, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            navigationRoute = routeFeatureData.route;
        }
        if ((i7 & 2) != 0) {
            featureCollection = routeFeatureData.featureCollection;
        }
        if ((i7 & 4) != 0) {
            lineString = routeFeatureData.lineString;
        }
        return routeFeatureData.copy(navigationRoute, featureCollection, lineString);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NavigationRoute getRoute() {
        return this.route;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeatureCollection getFeatureCollection() {
        return this.featureCollection;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LineString getLineString() {
        return this.lineString;
    }

    @NotNull
    public final RouteFeatureData copy(@NotNull NavigationRoute route, @NotNull FeatureCollection featureCollection, @NotNull LineString lineString) {
        Intrinsics.j(route, "route");
        Intrinsics.j(featureCollection, "featureCollection");
        Intrinsics.j(lineString, "lineString");
        return new RouteFeatureData(route, featureCollection, lineString);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteFeatureData)) {
            return false;
        }
        RouteFeatureData routeFeatureData = (RouteFeatureData) other;
        return Intrinsics.e(this.route, routeFeatureData.route) && Intrinsics.e(this.featureCollection, routeFeatureData.featureCollection) && Intrinsics.e(this.lineString, routeFeatureData.lineString);
    }

    @NotNull
    public final FeatureCollection getFeatureCollection() {
        return this.featureCollection;
    }

    @NotNull
    public final LineString getLineString() {
        return this.lineString;
    }

    @NotNull
    public final NavigationRoute getRoute() {
        return this.route;
    }

    public int hashCode() {
        return (((this.route.hashCode() * 31) + this.featureCollection.hashCode()) * 31) + this.lineString.hashCode();
    }

    @NotNull
    public String toString() {
        return "RouteFeatureData(route=" + this.route + ", featureCollection=" + this.featureCollection + ", lineString=" + this.lineString + ')';
    }
}
