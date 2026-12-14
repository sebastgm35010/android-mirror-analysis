package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MaxSpeed extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract MaxSpeed build();

        public abstract Builder none(@Nullable Boolean bool);

        public abstract Builder speed(@Nullable Integer num);

        public abstract Builder unit(@Nullable @SpeedLimit.Unit String str);

        public abstract Builder unknown(@Nullable Boolean bool);
    }

    public static Builder builder() {
        return new C$AutoValue_MaxSpeed.Builder();
    }

    public static MaxSpeed fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (MaxSpeed) gsonBuilder.create().fromJson(str, MaxSpeed.class);
    }

    public static TypeAdapter<MaxSpeed> typeAdapter(Gson gson) {
        return new AutoValue_MaxSpeed.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract Boolean none();

    @Nullable
    public abstract Integer speed();

    public abstract Builder toBuilder();

    @Nullable
    @SpeedLimit.Unit
    public abstract String unit();

    @Nullable
    public abstract Boolean unknown();
}
