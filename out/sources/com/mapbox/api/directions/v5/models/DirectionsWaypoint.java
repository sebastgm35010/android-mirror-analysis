package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.geojson.Point;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class DirectionsWaypoint extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract DirectionsWaypoint build();

        @NonNull
        public abstract Builder distance(@Nullable Double d7);

        @NonNull
        public abstract Builder name(@NonNull String str);

        @NonNull
        public abstract Builder rawLocation(@NonNull double[] dArr);
    }

    public static Builder builder() {
        return new C$AutoValue_DirectionsWaypoint.Builder();
    }

    public static DirectionsWaypoint fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (DirectionsWaypoint) gsonBuilder.create().fromJson(str, DirectionsWaypoint.class);
    }

    public static TypeAdapter<DirectionsWaypoint> typeAdapter(Gson gson) {
        return new AutoValue_DirectionsWaypoint.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract Double distance();

    @NonNull
    public Point location() {
        return Point.fromLngLat(rawLocation()[0], rawLocation()[1]);
    }

    @NonNull
    public abstract String name();

    @NonNull
    @SerializedName(EasyDriveProp.LOC)
    abstract double[] rawLocation();

    public abstract Builder toBuilder();
}
