package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class CarmenContext implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract CarmenContext build();

        public abstract Builder category(@Nullable String str);

        public abstract Builder id(@Nullable String str);

        public abstract Builder maki(@Nullable String str);

        public abstract Builder shortCode(@Nullable String str);

        public abstract Builder text(String str);

        public abstract Builder wikidata(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_CarmenContext.Builder();
    }

    public static CarmenContext fromJson(@NonNull String str) {
        return (CarmenContext) new GsonBuilder().registerTypeAdapterFactory(GeocodingAdapterFactory.create()).create().fromJson(str, CarmenContext.class);
    }

    public static TypeAdapter<CarmenContext> typeAdapter(Gson gson) {
        return new AutoValue_CarmenContext.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String category();

    @Nullable
    public abstract String id();

    @Nullable
    public abstract String maki();

    @Nullable
    @SerializedName("short_code")
    public abstract String shortCode();

    @Nullable
    public abstract String text();

    public abstract Builder toBuilder();

    public String toJson() {
        return new GsonBuilder().registerTypeAdapterFactory(GeocodingAdapterFactory.create()).create().toJson(this);
    }

    @Nullable
    public abstract String wikidata();
}
