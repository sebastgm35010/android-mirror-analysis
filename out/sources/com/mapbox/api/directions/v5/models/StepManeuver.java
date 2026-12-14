package com.mapbox.api.directions.v5.models;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.geojson.Point;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class StepManeuver extends DirectionsJsonObject {
    public static final String ARRIVE = "arrive";
    public static final String CONTINUE = "continue";
    public static final String DEPART = "depart";
    public static final String END_OF_ROAD = "end of road";
    public static final String EXIT_ROTARY = "exit rotary";
    public static final String EXIT_ROUNDABOUT = "exit roundabout";
    public static final String FORK = "fork";
    public static final String MERGE = "merge";
    public static final String NEW_NAME = "new name";
    public static final String NOTIFICATION = "notification";
    public static final String OFF_RAMP = "off ramp";
    public static final String ON_RAMP = "on ramp";
    public static final String ROTARY = "rotary";
    public static final String ROUNDABOUT = "roundabout";
    public static final String ROUNDABOUT_TURN = "roundabout turn";
    public static final String TURN = "turn";

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Builder bearingAfter(@Nullable @FloatRange(from = 0.0d, to = 360.0d) Double d7);

        public abstract Builder bearingBefore(@Nullable @FloatRange(from = 0.0d, to = 360.0d) Double d7);

        public abstract StepManeuver build();

        public abstract Builder exit(@Nullable Integer num);

        public abstract Builder instruction(@Nullable String str);

        public abstract Builder modifier(@Nullable @ManeuverModifier.Type String str);

        public abstract Builder rawLocation(@NonNull double[] dArr);

        public abstract Builder type(@Nullable @StepManeuverType String str);
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface StepManeuverType {
    }

    public static Builder builder() {
        return new C$AutoValue_StepManeuver.Builder();
    }

    public static StepManeuver fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (StepManeuver) gsonBuilder.create().fromJson(str, StepManeuver.class);
    }

    public static TypeAdapter<StepManeuver> typeAdapter(Gson gson) {
        return new StepManeuverTypeAdapter(new AutoValue_StepManeuver.GsonTypeAdapter(gson));
    }

    @Nullable
    @SerializedName("bearing_after")
    public abstract Double bearingAfter();

    @Nullable
    @SerializedName("bearing_before")
    public abstract Double bearingBefore();

    @Nullable
    public abstract Integer exit();

    @Nullable
    public abstract String instruction();

    @NonNull
    public Point location() {
        return Point.fromLngLat(rawLocation()[0], rawLocation()[1]);
    }

    @Nullable
    public abstract String modifier();

    @NonNull
    @SerializedName(EasyDriveProp.LOC)
    protected abstract double[] rawLocation();

    public abstract Builder toBuilder();

    @Nullable
    @StepManeuverType
    public abstract String type();
}
