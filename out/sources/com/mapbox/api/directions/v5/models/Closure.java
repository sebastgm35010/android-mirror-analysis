package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Closure extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Closure build();

        public abstract Builder geometryIndexEnd(@NonNull Integer num);

        public abstract Builder geometryIndexStart(@NonNull Integer num);
    }

    public static Builder builder() {
        return new C$AutoValue_Closure.Builder();
    }

    public static Closure fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Closure) gsonBuilder.create().fromJson(str, Closure.class);
    }

    public static TypeAdapter<Closure> typeAdapter(Gson gson) {
        return new AutoValue_Closure.GsonTypeAdapter(gson);
    }

    @NonNull
    @SerializedName("geometry_index_end")
    public abstract Integer geometryIndexEnd();

    @NonNull
    @SerializedName("geometry_index_start")
    public abstract Integer geometryIndexStart();

    public abstract Builder toBuilder();
}
