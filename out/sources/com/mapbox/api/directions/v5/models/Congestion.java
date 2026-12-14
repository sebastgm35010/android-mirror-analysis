package com.mapbox.api.directions.v5.models;

import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Congestion extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Congestion build();

        public abstract Builder value(int i7);
    }

    public static Builder builder() {
        return new C$AutoValue_Congestion.Builder();
    }

    public static Congestion fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Congestion) gsonBuilder.create().fromJson(str, Congestion.class);
    }

    public static TypeAdapter<Congestion> typeAdapter(Gson gson) {
        return new AutoValue_Congestion.GsonTypeAdapter(gson);
    }

    public abstract Builder toBuilder();

    public abstract int value();
}
