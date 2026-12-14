package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class IntersectionLanes extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Builder active(@Nullable Boolean bool);

        public abstract IntersectionLanes build();

        public abstract Builder indications(@Nullable List<String> list);

        public abstract Builder paymentMethods(@Nullable List<String> list);

        public abstract Builder valid(@Nullable Boolean bool);

        public abstract Builder validIndication(@Nullable String str);
    }

    public static Builder builder() {
        return new C$AutoValue_IntersectionLanes.Builder();
    }

    public static IntersectionLanes fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (IntersectionLanes) gsonBuilder.create().fromJson(str, IntersectionLanes.class);
    }

    public static TypeAdapter<IntersectionLanes> typeAdapter(Gson gson) {
        return new IntersectionLanesTypeAdapter(new AutoValue_IntersectionLanes.GsonTypeAdapter(gson));
    }

    @Nullable
    public abstract Boolean active();

    @Nullable
    public abstract List<String> indications();

    @Nullable
    @SerializedName("payment_methods")
    public abstract List<String> paymentMethods();

    public abstract Builder toBuilder();

    @Nullable
    public abstract Boolean valid();

    @Nullable
    @SerializedName("valid_indication")
    public abstract String validIndication();
}
