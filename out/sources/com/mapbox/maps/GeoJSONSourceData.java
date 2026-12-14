package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeoJSONSourceData {
    private Type type;
    private Object value;

    public enum Type {
        GEOMETRY,
        FEATURE,
        LIST,
        STRING
    }

    public GeoJSONSourceData(@NonNull Geometry geometry) {
        this.type = Type.GEOMETRY;
        this.value = geometry;
    }

    public static GeoJSONSourceData valueOf(@NonNull Geometry geometry) {
        return new GeoJSONSourceData(geometry);
    }

    @NonNull
    public Feature getFeature() {
        if (isFeature()) {
            return (Feature) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (Feature)");
    }

    @NonNull
    public Geometry getGeometry() {
        if (isGeometry()) {
            return (Geometry) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (Geometry)");
    }

    @NonNull
    public List<Feature> getList() {
        if (isList()) {
            return (List) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (List<Feature>)");
    }

    @NonNull
    public String getString() {
        if (isString()) {
            return (String) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (String)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isFeature() {
        return this.type == Type.FEATURE;
    }

    public boolean isGeometry() {
        return this.type == Type.GEOMETRY;
    }

    public boolean isList() {
        return this.type == Type.LIST;
    }

    public boolean isString() {
        return this.type == Type.STRING;
    }

    public static GeoJSONSourceData valueOf(@NonNull Feature feature) {
        return new GeoJSONSourceData(feature);
    }

    public static GeoJSONSourceData valueOf(@NonNull List<Feature> list) {
        return new GeoJSONSourceData(list);
    }

    public GeoJSONSourceData(@NonNull Feature feature) {
        this.type = Type.FEATURE;
        this.value = feature;
    }

    public static GeoJSONSourceData valueOf(@NonNull String str) {
        return new GeoJSONSourceData(str);
    }

    public GeoJSONSourceData(@NonNull List<Feature> list) {
        this.type = Type.LIST;
        this.value = list;
    }

    public GeoJSONSourceData(@NonNull String str) {
        this.type = Type.STRING;
        this.value = str;
    }
}
