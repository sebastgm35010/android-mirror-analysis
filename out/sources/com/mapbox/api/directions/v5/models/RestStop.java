package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class RestStop extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract Builder amenities(@Nullable List<Amenity> list);

        @NonNull
        public abstract RestStop build();

        @NonNull
        public abstract Builder guideMap(@Nullable String str);

        @NonNull
        public abstract Builder name(@Nullable String str);

        @NonNull
        public abstract Builder type(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_RestStop.Builder();
    }

    public static RestStop fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (RestStop) gsonBuilder.create().fromJson(str, RestStop.class);
    }

    public static TypeAdapter<RestStop> typeAdapter(Gson gson) {
        return new AutoValue_RestStop.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract List<Amenity> amenities();

    @Nullable
    @SerializedName("guidemap")
    public abstract String guideMap();

    @Nullable
    public abstract String name();

    public abstract Builder toBuilder();

    @Nullable
    public abstract String type();
}
