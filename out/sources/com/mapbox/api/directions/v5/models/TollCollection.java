package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class TollCollection extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract TollCollection build();

        public abstract Builder name(@Nullable String str);

        public abstract Builder type(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_TollCollection.Builder();
    }

    public static TollCollection fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (TollCollection) gsonBuilder.create().fromJson(str, TollCollection.class);
    }

    public static TypeAdapter<TollCollection> typeAdapter(Gson gson) {
        return new AutoValue_TollCollection.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String name();

    public abstract Builder toBuilder();

    @Nullable
    public abstract String type();
}
