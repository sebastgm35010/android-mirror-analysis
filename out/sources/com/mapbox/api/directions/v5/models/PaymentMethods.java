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
public abstract class PaymentMethods extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract PaymentMethods build();

        @NonNull
        public abstract Builder cash(@Nullable CostPerVehicleSize costPerVehicleSize);

        @NonNull
        public abstract Builder etc(@Nullable CostPerVehicleSize costPerVehicleSize);
    }

    public static Builder builder() {
        return new C$AutoValue_PaymentMethods.Builder();
    }

    public static PaymentMethods fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (PaymentMethods) gsonBuilder.create().fromJson(str, PaymentMethods.class);
    }

    public static TypeAdapter<PaymentMethods> typeAdapter(Gson gson) {
        return new AutoValue_PaymentMethods.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract CostPerVehicleSize cash();

    @Nullable
    public abstract CostPerVehicleSize etc();

    public abstract Builder toBuilder();
}
