package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Metadata extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Metadata build();

        public abstract Builder infoMap(Map<String, String> map);
    }

    public static Builder builder() {
        return new C$AutoValue_Metadata.Builder();
    }

    public static Metadata fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Metadata) gsonBuilder.create().fromJson(str, Metadata.class);
    }

    public static TypeAdapter<Metadata> typeAdapter(Gson gson) {
        return new AutoValue_Metadata.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("map")
    public abstract Map<String, String> infoMap();

    public abstract Builder toBuilder();
}
