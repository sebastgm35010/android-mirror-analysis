package com.mapbox.api.matching.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapMatchingMatching implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        @NonNull
        public abstract MapMatchingMatching build();

        @NonNull
        public abstract Builder confidence(double d7);

        @NonNull
        public abstract Builder distance(double d7);

        @NonNull
        public abstract Builder duration(double d7);

        @NonNull
        public abstract Builder geometry(@Nullable String str);

        @NonNull
        public abstract Builder legs(List<RouteLeg> list);

        @NonNull
        public abstract Builder requestUuid(@Nullable String str);

        @NonNull
        public abstract Builder routeIndex(String str);

        @NonNull
        public abstract Builder routeOptions(@Nullable RouteOptions routeOptions);

        @NonNull
        public abstract Builder voiceLanguage(@Nullable String str);

        @NonNull
        public abstract Builder weight(double d7);

        @NonNull
        public abstract Builder weightName(String str);
    }

    public static Builder builder() {
        return new C$AutoValue_MapMatchingMatching.Builder();
    }

    public static TypeAdapter<MapMatchingMatching> typeAdapter(Gson gson) {
        return new AutoValue_MapMatchingMatching.GsonTypeAdapter(gson);
    }

    public abstract double confidence();

    public abstract double distance();

    public abstract double duration();

    @Nullable
    public abstract String geometry();

    public abstract List<RouteLeg> legs();

    @Nullable
    public abstract String requestUuid();

    @Nullable
    public abstract String routeIndex();

    @Nullable
    public abstract RouteOptions routeOptions();

    public abstract Builder toBuilder();

    public DirectionsRoute toDirectionRoute() {
        return DirectionsRoute.builder().legs(legs()).geometry(geometry()).weightName(weightName()).weight(Double.valueOf(weight())).duration(Double.valueOf(duration())).distance(Double.valueOf(distance())).routeOptions(routeOptions()).voiceLanguage(voiceLanguage()).requestUuid(requestUuid()).routeIndex(routeIndex()).build();
    }

    @Nullable
    @SerializedName("voiceLocale")
    public abstract String voiceLanguage();

    public abstract double weight();

    @SerializedName("weight_name")
    public abstract String weightName();
}
