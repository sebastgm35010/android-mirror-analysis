package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class RoadObjectDistanceInfo {
    private Type type;
    private Object value;

    public enum Type {
        POINT_DISTANCE_INFO,
        GANTRY_DISTANCE_INFO,
        POLYGON_DISTANCE_INFO,
        SUB_GRAPH_DISTANCE_INFO,
        LINE_DISTANCE_INFO
    }

    public RoadObjectDistanceInfo(@NonNull PointDistanceInfo pointDistanceInfo) {
        this.type = Type.POINT_DISTANCE_INFO;
        this.value = pointDistanceInfo;
    }

    public static RoadObjectDistanceInfo valueOf(@NonNull PointDistanceInfo pointDistanceInfo) {
        return new RoadObjectDistanceInfo(pointDistanceInfo);
    }

    @NonNull
    public GantryDistanceInfo getGantryDistanceInfo() {
        if (isGantryDistanceInfo()) {
            return (GantryDistanceInfo) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (GantryDistanceInfo)");
    }

    @NonNull
    public LineDistanceInfo getLineDistanceInfo() {
        if (isLineDistanceInfo()) {
            return (LineDistanceInfo) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (LineDistanceInfo)");
    }

    @NonNull
    public PointDistanceInfo getPointDistanceInfo() {
        if (isPointDistanceInfo()) {
            return (PointDistanceInfo) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (PointDistanceInfo)");
    }

    @NonNull
    public PolygonDistanceInfo getPolygonDistanceInfo() {
        if (isPolygonDistanceInfo()) {
            return (PolygonDistanceInfo) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (PolygonDistanceInfo)");
    }

    @NonNull
    public SubGraphDistanceInfo getSubGraphDistanceInfo() {
        if (isSubGraphDistanceInfo()) {
            return (SubGraphDistanceInfo) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (SubGraphDistanceInfo)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isGantryDistanceInfo() {
        return this.type == Type.GANTRY_DISTANCE_INFO;
    }

    public boolean isLineDistanceInfo() {
        return this.type == Type.LINE_DISTANCE_INFO;
    }

    public boolean isPointDistanceInfo() {
        return this.type == Type.POINT_DISTANCE_INFO;
    }

    public boolean isPolygonDistanceInfo() {
        return this.type == Type.POLYGON_DISTANCE_INFO;
    }

    public boolean isSubGraphDistanceInfo() {
        return this.type == Type.SUB_GRAPH_DISTANCE_INFO;
    }

    public static RoadObjectDistanceInfo valueOf(@NonNull GantryDistanceInfo gantryDistanceInfo) {
        return new RoadObjectDistanceInfo(gantryDistanceInfo);
    }

    public static RoadObjectDistanceInfo valueOf(@NonNull PolygonDistanceInfo polygonDistanceInfo) {
        return new RoadObjectDistanceInfo(polygonDistanceInfo);
    }

    public RoadObjectDistanceInfo(@NonNull GantryDistanceInfo gantryDistanceInfo) {
        this.type = Type.GANTRY_DISTANCE_INFO;
        this.value = gantryDistanceInfo;
    }

    public static RoadObjectDistanceInfo valueOf(@NonNull SubGraphDistanceInfo subGraphDistanceInfo) {
        return new RoadObjectDistanceInfo(subGraphDistanceInfo);
    }

    public static RoadObjectDistanceInfo valueOf(@NonNull LineDistanceInfo lineDistanceInfo) {
        return new RoadObjectDistanceInfo(lineDistanceInfo);
    }

    public RoadObjectDistanceInfo(@NonNull PolygonDistanceInfo polygonDistanceInfo) {
        this.type = Type.POLYGON_DISTANCE_INFO;
        this.value = polygonDistanceInfo;
    }

    public RoadObjectDistanceInfo(@NonNull SubGraphDistanceInfo subGraphDistanceInfo) {
        this.type = Type.SUB_GRAPH_DISTANCE_INFO;
        this.value = subGraphDistanceInfo;
    }

    public RoadObjectDistanceInfo(@NonNull LineDistanceInfo lineDistanceInfo) {
        this.type = Type.LINE_DISTANCE_INFO;
        this.value = lineDistanceInfo;
    }
}
