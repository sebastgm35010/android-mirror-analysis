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
public abstract class Interchange extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract Interchange build();

        @NonNull
        public abstract Builder name(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_Interchange.Builder();
    }

    public static Interchange fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Interchange) gsonBuilder.create().fromJson(str, Interchange.class);
    }

    public static TypeAdapter<Interchange> typeAdapter(Gson gson) {
        return new AutoValue_Interchange.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String name();

    public abstract Builder toBuilder();
}
