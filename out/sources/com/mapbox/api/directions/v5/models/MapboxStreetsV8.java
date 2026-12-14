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
public abstract class MapboxStreetsV8 extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract MapboxStreetsV8 build();

        public abstract Builder roadClass(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_MapboxStreetsV8.Builder();
    }

    public static MapboxStreetsV8 fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (MapboxStreetsV8) gsonBuilder.create().fromJson(str, MapboxStreetsV8.class);
    }

    public static TypeAdapter<MapboxStreetsV8> typeAdapter(Gson gson) {
        return new AutoValue_MapboxStreetsV8.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("class")
    public abstract String roadClass();

    public abstract Builder toBuilder();
}
