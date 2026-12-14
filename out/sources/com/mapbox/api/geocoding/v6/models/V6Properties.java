package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.geocoding.v6.V6GeocodingAdapterFactory;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6Properties extends V6JsonObject {

    @AutoValue.Builder
    static abstract class Builder extends V6JsonObject.BaseBuilder<Builder> {
        Builder() {
        }

        abstract Builder bbox(List<Double> list);

        abstract V6Properties build();

        abstract Builder context(V6Context v6Context);

        abstract Builder coordinates(V6Coordinates v6Coordinates);

        abstract Builder featureType(String str);

        abstract Builder fullAddress(String str);

        abstract Builder mapboxId(String str);

        abstract Builder matchCode(V6MatchCode v6MatchCode);

        abstract Builder name(String str);

        abstract Builder namePreferred(String str);

        abstract Builder placeFormatted(String str);
    }

    public static V6Properties fromJson(@NonNull String str) {
        return (V6Properties) new GsonBuilder().registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).create().fromJson(str, V6Properties.class);
    }

    public static TypeAdapter<V6Properties> typeAdapter(Gson gson) {
        return new AutoValue_V6Properties.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("bbox")
    abstract List<Double> bbox();

    @Nullable
    @SerializedName("context")
    public abstract V6Context context();

    @Nullable
    @SerializedName("coordinates")
    public abstract V6Coordinates coordinates();

    @NonNull
    @SerializedName("feature_type")
    @V6FeatureType.FeatureType
    public abstract String featureType();

    @Nullable
    @SerializedName("full_address")
    public abstract String fullAddress();

    @NonNull
    @SerializedName("mapbox_id")
    public abstract String mapboxId();

    @Nullable
    @SerializedName("match_code")
    public abstract V6MatchCode matchCode();

    @Nullable
    @SerializedName("name")
    public abstract String name();

    @Nullable
    @SerializedName("name_preferred")
    public abstract String namePreferred();

    @Nullable
    @SerializedName("place_formatted")
    public abstract String placeFormatted();
}
