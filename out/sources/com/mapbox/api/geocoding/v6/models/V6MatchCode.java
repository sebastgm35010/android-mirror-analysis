package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.geocoding.v6.V6GeocodingAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6MatchCode extends V6JsonObject {

    @AutoValue.Builder
    static abstract class Builder extends V6JsonObject.BaseBuilder<Builder> {
        Builder() {
        }

        abstract Builder addressNumber(String str);

        abstract V6MatchCode build();

        abstract Builder confidence(String str);

        abstract Builder country(String str);

        abstract Builder locality(String str);

        abstract Builder place(String str);

        abstract Builder postcode(String str);

        abstract Builder region(String str);

        abstract Builder street(String str);
    }

    public static V6MatchCode fromJson(@NonNull String str) {
        return (V6MatchCode) new GsonBuilder().registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).create().fromJson(str, V6MatchCode.class);
    }

    public static TypeAdapter<V6MatchCode> typeAdapter(Gson gson) {
        return new AutoValue_V6MatchCode.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("address_number")
    public abstract String addressNumber();

    @Nullable
    @SerializedName("confidence")
    public abstract String confidence();

    @Nullable
    @SerializedName("country")
    public abstract String country();

    @Nullable
    @SerializedName("locality")
    public abstract String locality();

    @Nullable
    @SerializedName("place")
    public abstract String place();

    @Nullable
    @SerializedName("postcode")
    public abstract String postcode();

    @Nullable
    @SerializedName("region")
    public abstract String region();

    @Nullable
    @SerializedName(V6FeatureType.STREET)
    public abstract String street();
}
