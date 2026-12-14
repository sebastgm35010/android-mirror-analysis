package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class MatchedRoadObjectLocation {
    private Type type;
    private Object value;

    public enum Type {
        OPEN_LRLINE_LOCATION,
        OPEN_LRPOINT_ALONG_LINE_LOCATION,
        MATCHED_POLYLINE_LOCATION,
        MATCHED_GANTRY_LOCATION,
        MATCHED_POLYGON_LOCATION,
        MATCHED_POINT_LOCATION,
        MATCHED_SUBGRAPH_LOCATION,
        ROUTE_ALERT_LOCATION
    }

    public MatchedRoadObjectLocation(@NonNull OpenLRLineLocation openLRLineLocation) {
        this.type = Type.OPEN_LRLINE_LOCATION;
        this.value = openLRLineLocation;
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull OpenLRLineLocation openLRLineLocation) {
        return new MatchedRoadObjectLocation(openLRLineLocation);
    }

    @NonNull
    public MatchedGantryLocation getMatchedGantryLocation() {
        if (isMatchedGantryLocation()) {
            return (MatchedGantryLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (MatchedGantryLocation)");
    }

    @NonNull
    public MatchedPointLocation getMatchedPointLocation() {
        if (isMatchedPointLocation()) {
            return (MatchedPointLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (MatchedPointLocation)");
    }

    @NonNull
    public MatchedPolygonLocation getMatchedPolygonLocation() {
        if (isMatchedPolygonLocation()) {
            return (MatchedPolygonLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (MatchedPolygonLocation)");
    }

    @NonNull
    public MatchedPolylineLocation getMatchedPolylineLocation() {
        if (isMatchedPolylineLocation()) {
            return (MatchedPolylineLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (MatchedPolylineLocation)");
    }

    @NonNull
    public MatchedSubgraphLocation getMatchedSubgraphLocation() {
        if (isMatchedSubgraphLocation()) {
            return (MatchedSubgraphLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (MatchedSubgraphLocation)");
    }

    @NonNull
    public OpenLRLineLocation getOpenLRLineLocation() {
        if (isOpenLRLineLocation()) {
            return (OpenLRLineLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (OpenLRLineLocation)");
    }

    @NonNull
    public OpenLRPointAlongLineLocation getOpenLRPointAlongLineLocation() {
        if (isOpenLRPointAlongLineLocation()) {
            return (OpenLRPointAlongLineLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (OpenLRPointAlongLineLocation)");
    }

    @NonNull
    public RouteAlertLocation getRouteAlertLocation() {
        if (isRouteAlertLocation()) {
            return (RouteAlertLocation) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (RouteAlertLocation)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isMatchedGantryLocation() {
        return this.type == Type.MATCHED_GANTRY_LOCATION;
    }

    public boolean isMatchedPointLocation() {
        return this.type == Type.MATCHED_POINT_LOCATION;
    }

    public boolean isMatchedPolygonLocation() {
        return this.type == Type.MATCHED_POLYGON_LOCATION;
    }

    public boolean isMatchedPolylineLocation() {
        return this.type == Type.MATCHED_POLYLINE_LOCATION;
    }

    public boolean isMatchedSubgraphLocation() {
        return this.type == Type.MATCHED_SUBGRAPH_LOCATION;
    }

    public boolean isOpenLRLineLocation() {
        return this.type == Type.OPEN_LRLINE_LOCATION;
    }

    public boolean isOpenLRPointAlongLineLocation() {
        return this.type == Type.OPEN_LRPOINT_ALONG_LINE_LOCATION;
    }

    public boolean isRouteAlertLocation() {
        return this.type == Type.ROUTE_ALERT_LOCATION;
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull OpenLRPointAlongLineLocation openLRPointAlongLineLocation) {
        return new MatchedRoadObjectLocation(openLRPointAlongLineLocation);
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull MatchedPolylineLocation matchedPolylineLocation) {
        return new MatchedRoadObjectLocation(matchedPolylineLocation);
    }

    public MatchedRoadObjectLocation(@NonNull OpenLRPointAlongLineLocation openLRPointAlongLineLocation) {
        this.type = Type.OPEN_LRPOINT_ALONG_LINE_LOCATION;
        this.value = openLRPointAlongLineLocation;
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull MatchedGantryLocation matchedGantryLocation) {
        return new MatchedRoadObjectLocation(matchedGantryLocation);
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull MatchedPolygonLocation matchedPolygonLocation) {
        return new MatchedRoadObjectLocation(matchedPolygonLocation);
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull MatchedPointLocation matchedPointLocation) {
        return new MatchedRoadObjectLocation(matchedPointLocation);
    }

    public MatchedRoadObjectLocation(@NonNull MatchedPolylineLocation matchedPolylineLocation) {
        this.type = Type.MATCHED_POLYLINE_LOCATION;
        this.value = matchedPolylineLocation;
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull MatchedSubgraphLocation matchedSubgraphLocation) {
        return new MatchedRoadObjectLocation(matchedSubgraphLocation);
    }

    public static MatchedRoadObjectLocation valueOf(@NonNull RouteAlertLocation routeAlertLocation) {
        return new MatchedRoadObjectLocation(routeAlertLocation);
    }

    public MatchedRoadObjectLocation(@NonNull MatchedGantryLocation matchedGantryLocation) {
        this.type = Type.MATCHED_GANTRY_LOCATION;
        this.value = matchedGantryLocation;
    }

    public MatchedRoadObjectLocation(@NonNull MatchedPolygonLocation matchedPolygonLocation) {
        this.type = Type.MATCHED_POLYGON_LOCATION;
        this.value = matchedPolygonLocation;
    }

    public MatchedRoadObjectLocation(@NonNull MatchedPointLocation matchedPointLocation) {
        this.type = Type.MATCHED_POINT_LOCATION;
        this.value = matchedPointLocation;
    }

    public MatchedRoadObjectLocation(@NonNull MatchedSubgraphLocation matchedSubgraphLocation) {
        this.type = Type.MATCHED_SUBGRAPH_LOCATION;
        this.value = matchedSubgraphLocation;
    }

    public MatchedRoadObjectLocation(@NonNull RouteAlertLocation routeAlertLocation) {
        this.type = Type.ROUTE_ALERT_LOCATION;
        this.value = routeAlertLocation;
    }
}
