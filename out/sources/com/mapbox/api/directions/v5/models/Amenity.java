package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directions.v5.DirectionsCriteria;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Amenity extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract Builder brand(@Nullable String str);

        @NonNull
        public abstract Amenity build();

        @NonNull
        public abstract Builder name(@Nullable String str);

        @NonNull
        public abstract Builder type(@NonNull String str);
    }

    public static Builder builder() {
        return new C$AutoValue_Amenity.Builder();
    }

    public static Amenity fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Amenity) gsonBuilder.create().fromJson(str, Amenity.class);
    }

    public static TypeAdapter<Amenity> typeAdapter(Gson gson) {
        return new AutoValue_Amenity.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String brand();

    @Nullable
    public abstract String name();

    public abstract Builder toBuilder();

    @NonNull
    @DirectionsCriteria.AmenityTypeCriteria
    public abstract String type();
}
