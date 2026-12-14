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
public abstract class CostPerVehicleSize extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract CostPerVehicleSize build();

        @NonNull
        public abstract Builder jumbo(@Nullable Double d7);

        @NonNull
        public abstract Builder large(@Nullable Double d7);

        @NonNull
        public abstract Builder middle(@Nullable Double d7);

        @NonNull
        public abstract Builder small(@Nullable Double d7);

        @NonNull
        public abstract Builder standard(@Nullable Double d7);
    }

    public static Builder builder() {
        return new C$AutoValue_CostPerVehicleSize.Builder();
    }

    public static CostPerVehicleSize fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (CostPerVehicleSize) gsonBuilder.create().fromJson(str, CostPerVehicleSize.class);
    }

    public static TypeAdapter<CostPerVehicleSize> typeAdapter(Gson gson) {
        return new AutoValue_CostPerVehicleSize.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract Double jumbo();

    @Nullable
    public abstract Double large();

    @Nullable
    public abstract Double middle();

    @Nullable
    public abstract Double small();

    @Nullable
    public abstract Double standard();

    public abstract Builder toBuilder();
}
