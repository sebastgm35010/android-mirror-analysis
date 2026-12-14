package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.PointAsCoordinatesTypeAdapter;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class DirectionsRoute extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract DirectionsRoute build();

        @NonNull
        public abstract Builder distance(@NonNull Double d7);

        @NonNull
        public abstract Builder duration(@NonNull Double d7);

        @NonNull
        public abstract Builder durationTypical(@Nullable Double d7);

        @NonNull
        public abstract Builder geometry(@Nullable String str);

        @NonNull
        public abstract Builder legs(@Nullable List<RouteLeg> list);

        @NonNull
        public abstract Builder requestUuid(@Nullable String str);

        @NonNull
        public abstract Builder routeIndex(String str);

        @NonNull
        public abstract Builder routeOptions(@Nullable RouteOptions routeOptions);

        @NonNull
        public abstract Builder tollCosts(@Nullable List<TollCost> list);

        @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
        public /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognizedJsonProperties(Map map) {
            return super.unrecognizedJsonProperties(map);
        }

        @NonNull
        public abstract Builder voiceLanguage(@Nullable String str);

        @NonNull
        public abstract Builder waypoints(@Nullable List<DirectionsWaypoint> list);

        @NonNull
        public abstract Builder weight(@Nullable Double d7);

        @NonNull
        public abstract Builder weightName(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_DirectionsRoute.Builder();
    }

    public static DirectionsRoute fromJson(@NonNull String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        JsonObject jsonObject = (JsonObject) gsonBuilder.create().fromJson(str, JsonObject.class);
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        gsonBuilder.registerTypeAdapter(Point.class, new PointAsCoordinatesTypeAdapter());
        return (DirectionsRoute) gsonBuilder.create().fromJson((JsonElement) jsonObject, DirectionsRoute.class);
    }

    public static TypeAdapter<DirectionsRoute> typeAdapter(Gson gson) {
        return new AutoValue_DirectionsRoute.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract Double distance();

    @NonNull
    public abstract Double duration();

    @Nullable
    @SerializedName("duration_typical")
    public abstract Double durationTypical();

    @Nullable
    public abstract String geometry();

    @Nullable
    public abstract List<RouteLeg> legs();

    @Nullable
    public abstract String requestUuid();

    @Nullable
    public abstract String routeIndex();

    @Nullable
    public abstract RouteOptions routeOptions();

    public abstract Builder toBuilder();

    @Nullable
    @SerializedName("toll_costs")
    public abstract List<TollCost> tollCosts();

    @Nullable
    @SerializedName("voiceLocale")
    public abstract String voiceLanguage();

    @Nullable
    public abstract List<DirectionsWaypoint> waypoints();

    @Nullable
    public abstract Double weight();

    @Nullable
    @SerializedName("weight_name")
    public abstract String weightName();

    public static DirectionsRoute fromJson(@NonNull String str, @Nullable RouteOptions routeOptions, @Nullable String str2) {
        return fromJson(str).toBuilder().routeOptions(routeOptions).requestUuid(str2).build();
    }
}
