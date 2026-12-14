package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class RoutablePoint {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract RoutablePoint build();

        public abstract Builder name(@Nullable String str);

        public abstract Builder rawCoordinate(@Nullable double[] dArr);
    }

    public static TypeAdapter<RoutablePoint> typeAdapter(Gson gson) {
        return new AutoValue_RoutablePoint.GsonTypeAdapter(gson);
    }

    @Nullable
    public Point coordinate() {
        double[] dArrRawCoordinate = rawCoordinate();
        if (dArrRawCoordinate == null || dArrRawCoordinate.length != 2) {
            return null;
        }
        return Point.fromLngLat(dArrRawCoordinate[0], dArrRawCoordinate[1]);
    }

    @Nullable
    @SerializedName("name")
    public abstract String name();

    @Nullable
    @SerializedName("coordinates")
    abstract double[] rawCoordinate();

    public abstract Builder toBuilder();
}
