package com.mapbox.navigation.ui.maps.route.line.model;

import com.mapbox.geojson.FeatureCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineData;", "", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "dynamicData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "(Lcom/mapbox/geojson/FeatureCollection;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;)V", "getDynamicData", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "getFeatureCollection", "()Lcom/mapbox/geojson/FeatureCollection;", "equals", "", "other", "hashCode", "", "toMutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineData$MutableRouteLineData;", "toString", "", "MutableRouteLineData", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineData {

    @NotNull
    private final RouteLineDynamicData dynamicData;

    @NotNull
    private final FeatureCollection featureCollection;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineData$MutableRouteLineData;", "", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "dynamicData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "(Lcom/mapbox/geojson/FeatureCollection;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;)V", "getDynamicData", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "setDynamicData", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;)V", "getFeatureCollection", "()Lcom/mapbox/geojson/FeatureCollection;", "setFeatureCollection", "(Lcom/mapbox/geojson/FeatureCollection;)V", "toImmutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineData;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MutableRouteLineData {

        @NotNull
        private RouteLineDynamicData dynamicData;

        @NotNull
        private FeatureCollection featureCollection;

        public MutableRouteLineData(@NotNull FeatureCollection featureCollection, @NotNull RouteLineDynamicData dynamicData) {
            Intrinsics.j(featureCollection, "featureCollection");
            Intrinsics.j(dynamicData, "dynamicData");
            this.featureCollection = featureCollection;
            this.dynamicData = dynamicData;
        }

        @NotNull
        public final RouteLineDynamicData getDynamicData() {
            return this.dynamicData;
        }

        @NotNull
        public final FeatureCollection getFeatureCollection() {
            return this.featureCollection;
        }

        public final void setDynamicData(@NotNull RouteLineDynamicData routeLineDynamicData) {
            Intrinsics.j(routeLineDynamicData, "<set-?>");
            this.dynamicData = routeLineDynamicData;
        }

        public final void setFeatureCollection(@NotNull FeatureCollection featureCollection) {
            Intrinsics.j(featureCollection, "<set-?>");
            this.featureCollection = featureCollection;
        }

        @NotNull
        public final RouteLineData toImmutableValue() {
            return new RouteLineData(this.featureCollection, this.dynamicData);
        }
    }

    public RouteLineData(@NotNull FeatureCollection featureCollection, @NotNull RouteLineDynamicData dynamicData) {
        Intrinsics.j(featureCollection, "featureCollection");
        Intrinsics.j(dynamicData, "dynamicData");
        this.featureCollection = featureCollection;
        this.dynamicData = dynamicData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteLineData.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.RouteLineData");
        }
        RouteLineData routeLineData = (RouteLineData) other;
        return Intrinsics.e(this.featureCollection, routeLineData.featureCollection) && Intrinsics.e(this.dynamicData, routeLineData.dynamicData);
    }

    @NotNull
    public final RouteLineDynamicData getDynamicData() {
        return this.dynamicData;
    }

    @NotNull
    public final FeatureCollection getFeatureCollection() {
        return this.featureCollection;
    }

    public int hashCode() {
        return (this.featureCollection.hashCode() * 31) + this.dynamicData.hashCode();
    }

    @NotNull
    public final MutableRouteLineData toMutableValue() {
        return new MutableRouteLineData(this.featureCollection, this.dynamicData);
    }

    @NotNull
    public String toString() {
        return "RouteLineData(featureCollection=" + this.featureCollection + ", dynamicData=" + this.dynamicData + ')';
    }
}
