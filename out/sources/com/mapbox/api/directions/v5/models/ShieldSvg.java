package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ShieldSvg extends DirectionsJsonObject implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract ShieldSvg build();

        @NonNull
        public abstract Builder svg(@NonNull String str);
    }

    public static Builder builder() {
        return new C$AutoValue_ShieldSvg.Builder();
    }

    @NonNull
    public static ShieldSvg fromJson(@NonNull String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (ShieldSvg) gsonBuilder.create().fromJson(str, ShieldSvg.class);
    }

    public static TypeAdapter<ShieldSvg> typeAdapter(Gson gson) {
        return new AutoValue_ShieldSvg.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract String svg();

    public abstract Builder toBuilder();

    @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
    @NonNull
    public String toJson() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return gsonBuilder.create().toJson(this);
    }
}
