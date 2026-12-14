package com.mapbox.api.matching.v5.models;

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
public abstract class MapMatchingTracepoint implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder alternativesCount(@Nullable Integer num);

        public abstract MapMatchingTracepoint build();

        public abstract Builder matchingsIndex(@Nullable Integer num);

        public abstract Builder name(@Nullable String str);

        public abstract Builder rawLocation(double[] dArr);

        public abstract Builder waypointIndex(@Nullable Integer num);
    }

    public static Builder builder() {
        return new C$AutoValue_MapMatchingTracepoint.Builder();
    }

    public static TypeAdapter<MapMatchingTracepoint> typeAdapter(Gson gson) {
        return new AutoValue_MapMatchingTracepoint.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("alternatives_count")
    public abstract Integer alternativesCount();

    @Nullable
    public Point location() {
        return Point.fromLngLat(rawLocation()[0], rawLocation()[1]);
    }

    @Nullable
    @SerializedName("matchings_index")
    public abstract Integer matchingsIndex();

    @Nullable
    public abstract String name();

    @Nullable
    @SerializedName(EasyDriveProp.LOC)
    abstract double[] rawLocation();

    public abstract Builder toBuilder();

    @Nullable
    @SerializedName("waypoint_index")
    public abstract Integer waypointIndex();
}
