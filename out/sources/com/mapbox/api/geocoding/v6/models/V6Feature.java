package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.geojson.Geometry;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6Feature extends V6JsonObject {

    @AutoValue.Builder
    static abstract class Builder extends V6JsonObject.BaseBuilder<Builder> {
        Builder() {
        }

        abstract V6Feature build();

        abstract Builder geometry(Geometry geometry);

        abstract Builder id(String str);

        abstract Builder properties(V6Properties v6Properties);

        abstract Builder type(String str);
    }

    @NonNull
    public static TypeAdapter<V6Feature> typeAdapter(Gson gson) {
        return new AutoValue_V6Feature.GsonTypeAdapter(gson);
    }

    @NonNull
    @SerializedName("geometry")
    public abstract Geometry geometry();

    @NonNull
    @SerializedName("id")
    public abstract String id();

    @NonNull
    @SerializedName("properties")
    public abstract V6Properties properties();

    @NonNull
    @SerializedName("type")
    public abstract String type();
}
