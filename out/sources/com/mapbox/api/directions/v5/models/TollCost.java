package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class TollCost extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract TollCost build();

        @NonNull
        public abstract Builder currency(@Nullable String str);

        @NonNull
        public abstract Builder paymentMethods(@Nullable PaymentMethods paymentMethods);
    }

    public static Builder builder() {
        return new C$AutoValue_TollCost.Builder();
    }

    public static TollCost fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (TollCost) gsonBuilder.create().fromJson(str, TollCost.class);
    }

    public static TypeAdapter<TollCost> typeAdapter(Gson gson) {
        return new AutoValue_TollCost.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String currency();

    @Nullable
    @SerializedName("payment_methods")
    public abstract PaymentMethods paymentMethods();

    public abstract Builder toBuilder();
}
