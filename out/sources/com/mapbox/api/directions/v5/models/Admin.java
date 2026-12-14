package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Admin extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Admin build();

        public abstract Builder countryCode(@Nullable String str);

        public abstract Builder countryCodeAlpha3(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_Admin.Builder();
    }

    public static Admin fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Admin) gsonBuilder.create().fromJson(str, Admin.class);
    }

    public static TypeAdapter<Admin> typeAdapter(Gson gson) {
        return new AutoValue_Admin.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("iso_3166_1")
    public abstract String countryCode();

    @Nullable
    @SerializedName("iso_3166_1_alpha3")
    public abstract String countryCodeAlpha3();

    public abstract Builder toBuilder();
}
