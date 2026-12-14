package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class SilentWaypoint extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract SilentWaypoint build();

        @NonNull
        public abstract Builder distanceFromStart(double d7);

        @NonNull
        public abstract Builder geometryIndex(int i7);

        @NonNull
        public abstract Builder waypointIndex(int i7);
    }

    @NonNull
    public static Builder builder() {
        return new C$AutoValue_SilentWaypoint.Builder();
    }

    @NonNull
    public static TypeAdapter<SilentWaypoint> typeAdapter(Gson gson) {
        return new AutoValue_SilentWaypoint.GsonTypeAdapter(gson);
    }

    @SerializedName("distance_from_start")
    public abstract double distanceFromStart();

    @SerializedName("geometry_index")
    public abstract int geometryIndex();

    @SerializedName("waypoint_index")
    public abstract int waypointIndex();
}
