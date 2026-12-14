package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6ContextAddress extends V6JsonObject {

    @AutoValue.Builder
    static abstract class Builder extends V6JsonObject.BaseBuilder<Builder> {
        Builder() {
        }

        public abstract Builder addressNumber(String str);

        abstract V6ContextAddress build();

        public abstract Builder mapboxId(String str);

        public abstract Builder name(String str);

        public abstract Builder streetName(String str);
    }

    public static TypeAdapter<V6ContextAddress> typeAdapter(Gson gson) {
        return new AutoValue_V6ContextAddress.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("address_number")
    public abstract String addressNumber();

    @Nullable
    @SerializedName("mapbox_id")
    public abstract String mapboxId();

    @Nullable
    @SerializedName("name")
    public abstract String name();

    @Nullable
    @SerializedName("street_name")
    public abstract String streetName();
}
