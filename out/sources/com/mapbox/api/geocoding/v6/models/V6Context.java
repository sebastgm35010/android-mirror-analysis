package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6Context extends V6JsonObject {

    @AutoValue.Builder
    static abstract class Builder extends V6JsonObject.BaseBuilder<Builder> {
        Builder() {
        }

        abstract Builder address(V6ContextAddress v6ContextAddress);

        abstract V6Context build();

        abstract Builder country(V6ContextElement v6ContextElement);

        abstract Builder neighborhood(V6ContextElement v6ContextElement);

        abstract Builder place(V6ContextElement v6ContextElement);

        abstract Builder postcode(V6ContextElement v6ContextElement);

        abstract Builder region(V6ContextElement v6ContextElement);

        abstract Builder street(V6ContextElement v6ContextElement);
    }

    public static TypeAdapter<V6Context> typeAdapter(Gson gson) {
        return new AutoValue_V6Context.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("address")
    public abstract V6ContextAddress address();

    @Nullable
    @SerializedName("country")
    public abstract V6ContextElement country();

    @Nullable
    @SerializedName("neighborhood")
    public abstract V6ContextElement neighborhood();

    @Nullable
    @SerializedName("place")
    public abstract V6ContextElement place();

    @Nullable
    @SerializedName("postcode")
    public abstract V6ContextElement postcode();

    @Nullable
    @SerializedName("region")
    public abstract V6ContextElement region();

    @Nullable
    @SerializedName(V6FeatureType.STREET)
    public abstract V6ContextElement street();
}
