package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6ContextElement extends V6JsonObject {

    @AutoValue.Builder
    static abstract class Builder extends V6JsonObject.BaseBuilder<Builder> {
        Builder() {
        }

        abstract V6ContextElement build();

        public abstract Builder mapboxId(String str);

        public abstract Builder name(String str);
    }

    public static TypeAdapter<V6ContextElement> typeAdapter(Gson gson) {
        return new AutoValue_V6ContextElement.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("mapbox_id")
    public abstract String mapboxId();

    @Nullable
    @SerializedName("name")
    public abstract String name();
}
