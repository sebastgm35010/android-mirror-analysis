package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Junction extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract Junction build();

        @NonNull
        public abstract Builder name(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_Junction.Builder();
    }

    public static Junction fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Junction) gsonBuilder.create().fromJson(str, Junction.class);
    }

    public static TypeAdapter<Junction> typeAdapter(Gson gson) {
        return new AutoValue_Junction.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String name();

    public abstract Builder toBuilder();
}
