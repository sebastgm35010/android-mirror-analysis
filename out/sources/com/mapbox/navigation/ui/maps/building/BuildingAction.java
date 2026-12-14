package com.mapbox.navigation.ui.maps.building;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingAction;", "", "()V", "QueryBuilding", "QueryBuildingOnFinalDestination", "QueryBuildingOnWaypoint", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuilding;", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuildingOnWaypoint;", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuildingOnFinalDestination;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BuildingAction {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuilding;", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/maps/MapboxMap;)V", "getMapboxMap", "()Lcom/mapbox/maps/MapboxMap;", "getPoint", "()Lcom/mapbox/geojson/Point;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class QueryBuilding extends BuildingAction {

        @NotNull
        private final MapboxMap mapboxMap;

        @NotNull
        private final Point point;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueryBuilding(@NotNull Point point, @NotNull MapboxMap mapboxMap) {
            super(null);
            Intrinsics.j(point, "point");
            Intrinsics.j(mapboxMap, "mapboxMap");
            this.point = point;
            this.mapboxMap = mapboxMap;
        }

        public static /* synthetic */ QueryBuilding copy$default(QueryBuilding queryBuilding, Point point, MapboxMap mapboxMap, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                point = queryBuilding.point;
            }
            if ((i7 & 2) != 0) {
                mapboxMap = queryBuilding.mapboxMap;
            }
            return queryBuilding.copy(point, mapboxMap);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Point getPoint() {
            return this.point;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MapboxMap getMapboxMap() {
            return this.mapboxMap;
        }

        @NotNull
        public final QueryBuilding copy(@NotNull Point point, @NotNull MapboxMap mapboxMap) {
            Intrinsics.j(point, "point");
            Intrinsics.j(mapboxMap, "mapboxMap");
            return new QueryBuilding(point, mapboxMap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryBuilding)) {
                return false;
            }
            QueryBuilding queryBuilding = (QueryBuilding) other;
            return Intrinsics.e(this.point, queryBuilding.point) && Intrinsics.e(this.mapboxMap, queryBuilding.mapboxMap);
        }

        @NotNull
        public final MapboxMap getMapboxMap() {
            return this.mapboxMap;
        }

        @NotNull
        public final Point getPoint() {
            return this.point;
        }

        public int hashCode() {
            return (this.point.hashCode() * 31) + this.mapboxMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryBuilding(point=" + this.point + ", mapboxMap=" + this.mapboxMap + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuildingOnFinalDestination;", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction;", "progress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;)V", "getProgress", "()Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class QueryBuildingOnFinalDestination extends BuildingAction {

        @NotNull
        private final RouteProgress progress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueryBuildingOnFinalDestination(@NotNull RouteProgress progress) {
            super(null);
            Intrinsics.j(progress, "progress");
            this.progress = progress;
        }

        public static /* synthetic */ QueryBuildingOnFinalDestination copy$default(QueryBuildingOnFinalDestination queryBuildingOnFinalDestination, RouteProgress routeProgress, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                routeProgress = queryBuildingOnFinalDestination.progress;
            }
            return queryBuildingOnFinalDestination.copy(routeProgress);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteProgress getProgress() {
            return this.progress;
        }

        @NotNull
        public final QueryBuildingOnFinalDestination copy(@NotNull RouteProgress progress) {
            Intrinsics.j(progress, "progress");
            return new QueryBuildingOnFinalDestination(progress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QueryBuildingOnFinalDestination) && Intrinsics.e(this.progress, ((QueryBuildingOnFinalDestination) other).progress);
        }

        @NotNull
        public final RouteProgress getProgress() {
            return this.progress;
        }

        public int hashCode() {
            return this.progress.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryBuildingOnFinalDestination(progress=" + this.progress + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuildingOnWaypoint;", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction;", "progress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;)V", "getProgress", "()Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class QueryBuildingOnWaypoint extends BuildingAction {

        @NotNull
        private final RouteProgress progress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueryBuildingOnWaypoint(@NotNull RouteProgress progress) {
            super(null);
            Intrinsics.j(progress, "progress");
            this.progress = progress;
        }

        public static /* synthetic */ QueryBuildingOnWaypoint copy$default(QueryBuildingOnWaypoint queryBuildingOnWaypoint, RouteProgress routeProgress, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                routeProgress = queryBuildingOnWaypoint.progress;
            }
            return queryBuildingOnWaypoint.copy(routeProgress);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteProgress getProgress() {
            return this.progress;
        }

        @NotNull
        public final QueryBuildingOnWaypoint copy(@NotNull RouteProgress progress) {
            Intrinsics.j(progress, "progress");
            return new QueryBuildingOnWaypoint(progress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QueryBuildingOnWaypoint) && Intrinsics.e(this.progress, ((QueryBuildingOnWaypoint) other).progress);
        }

        @NotNull
        public final RouteProgress getProgress() {
            return this.progress;
        }

        public int hashCode() {
            return this.progress.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryBuildingOnWaypoint(progress=" + this.progress + ')';
        }
    }

    public /* synthetic */ BuildingAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BuildingAction() {
    }
}
