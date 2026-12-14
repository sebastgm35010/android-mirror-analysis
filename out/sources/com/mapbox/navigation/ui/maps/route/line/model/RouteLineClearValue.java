package com.mapbox.navigation.ui.maps.route.line.model;

import com.mapbox.geojson.FeatureCollection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineClearValue;", "", "primaryRouteSource", "Lcom/mapbox/geojson/FeatureCollection;", "alternativeRouteSourceSources", "", "waypointsSource", "(Lcom/mapbox/geojson/FeatureCollection;Ljava/util/List;Lcom/mapbox/geojson/FeatureCollection;)V", "getAlternativeRouteSourceSources", "()Ljava/util/List;", "getPrimaryRouteSource", "()Lcom/mapbox/geojson/FeatureCollection;", "getWaypointsSource", "toMutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineClearValue$MutableRouteLineClearValue;", "MutableRouteLineClearValue", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineClearValue {

    @NotNull
    private final List<FeatureCollection> alternativeRouteSourceSources;

    @NotNull
    private final FeatureCollection primaryRouteSource;

    @NotNull
    private final FeatureCollection waypointsSource;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0012\u001a\u00020\u0013R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineClearValue$MutableRouteLineClearValue;", "", "primaryRouteSource", "Lcom/mapbox/geojson/FeatureCollection;", "alternativeRouteSourceSources", "", "waypointsSource", "(Lcom/mapbox/geojson/FeatureCollection;Ljava/util/List;Lcom/mapbox/geojson/FeatureCollection;)V", "getAlternativeRouteSourceSources", "()Ljava/util/List;", "setAlternativeRouteSourceSources", "(Ljava/util/List;)V", "getPrimaryRouteSource", "()Lcom/mapbox/geojson/FeatureCollection;", "setPrimaryRouteSource", "(Lcom/mapbox/geojson/FeatureCollection;)V", "getWaypointsSource", "setWaypointsSource", "toImmutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineClearValue;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MutableRouteLineClearValue {

        @NotNull
        private List<FeatureCollection> alternativeRouteSourceSources;

        @NotNull
        private FeatureCollection primaryRouteSource;

        @NotNull
        private FeatureCollection waypointsSource;

        public MutableRouteLineClearValue(@NotNull FeatureCollection primaryRouteSource, @NotNull List<FeatureCollection> alternativeRouteSourceSources, @NotNull FeatureCollection waypointsSource) {
            Intrinsics.j(primaryRouteSource, "primaryRouteSource");
            Intrinsics.j(alternativeRouteSourceSources, "alternativeRouteSourceSources");
            Intrinsics.j(waypointsSource, "waypointsSource");
            this.primaryRouteSource = primaryRouteSource;
            this.alternativeRouteSourceSources = alternativeRouteSourceSources;
            this.waypointsSource = waypointsSource;
        }

        @NotNull
        public final List<FeatureCollection> getAlternativeRouteSourceSources() {
            return this.alternativeRouteSourceSources;
        }

        @NotNull
        public final FeatureCollection getPrimaryRouteSource() {
            return this.primaryRouteSource;
        }

        @NotNull
        public final FeatureCollection getWaypointsSource() {
            return this.waypointsSource;
        }

        public final void setAlternativeRouteSourceSources(@NotNull List<FeatureCollection> list) {
            Intrinsics.j(list, "<set-?>");
            this.alternativeRouteSourceSources = list;
        }

        public final void setPrimaryRouteSource(@NotNull FeatureCollection featureCollection) {
            Intrinsics.j(featureCollection, "<set-?>");
            this.primaryRouteSource = featureCollection;
        }

        public final void setWaypointsSource(@NotNull FeatureCollection featureCollection) {
            Intrinsics.j(featureCollection, "<set-?>");
            this.waypointsSource = featureCollection;
        }

        @NotNull
        public final RouteLineClearValue toImmutableValue() {
            return new RouteLineClearValue(this.primaryRouteSource, this.alternativeRouteSourceSources, this.waypointsSource);
        }
    }

    public RouteLineClearValue(@NotNull FeatureCollection primaryRouteSource, @NotNull List<FeatureCollection> alternativeRouteSourceSources, @NotNull FeatureCollection waypointsSource) {
        Intrinsics.j(primaryRouteSource, "primaryRouteSource");
        Intrinsics.j(alternativeRouteSourceSources, "alternativeRouteSourceSources");
        Intrinsics.j(waypointsSource, "waypointsSource");
        this.primaryRouteSource = primaryRouteSource;
        this.alternativeRouteSourceSources = alternativeRouteSourceSources;
        this.waypointsSource = waypointsSource;
    }

    @NotNull
    public final List<FeatureCollection> getAlternativeRouteSourceSources() {
        return this.alternativeRouteSourceSources;
    }

    @NotNull
    public final FeatureCollection getPrimaryRouteSource() {
        return this.primaryRouteSource;
    }

    @NotNull
    public final FeatureCollection getWaypointsSource() {
        return this.waypointsSource;
    }

    @NotNull
    public final MutableRouteLineClearValue toMutableValue() {
        return new MutableRouteLineClearValue(this.primaryRouteSource, this.alternativeRouteSourceSources, this.waypointsSource);
    }
}
