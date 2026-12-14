package com.mapbox.api.optimization.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.geojson.Point;
import java.io.Serializable;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class OptimizationWaypoint implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract OptimizationWaypoint build();

        public abstract Builder name(@Nullable String str);

        public abstract Builder rawLocation(double[] dArr);

        public abstract Builder tripsIndex(int i7);

        public abstract Builder waypointIndex(int i7);
    }

    @NonNull
    public static Builder builder() {
        return new C$AutoValue_OptimizationWaypoint.Builder();
    }

    public static TypeAdapter<OptimizationWaypoint> typeAdapter(Gson gson) {
        return new AutoValue_OptimizationWaypoint.GsonTypeAdapter(gson);
    }

    @Nullable
    public Point location() {
        return Point.fromLngLat(rawLocation()[0], rawLocation()[1]);
    }

    @Nullable
    public abstract String name();

    @Nullable
    @SerializedName(EasyDriveProp.LOC)
    abstract double[] rawLocation();

    public abstract Builder toBuilder();

    @SerializedName("trips_index")
    public abstract int tripsIndex();

    @SerializedName("waypoint_index")
    public abstract int waypointIndex();
}
