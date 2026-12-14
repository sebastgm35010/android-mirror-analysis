package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.geocoding.v6.V6GeocodingAdapterFactory;
import com.mapbox.geojson.GeometryAdapterFactory;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6Response implements Serializable {
    @NonNull
    public static V6Response fromJson(@NonNull String str) {
        return (V6Response) new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).create().fromJson(str, V6Response.class);
    }

    public static TypeAdapter<V6Response> typeAdapter(Gson gson) {
        return new AutoValue_V6Response.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract String attribution();

    @NonNull
    public abstract List<V6Feature> features();

    @NonNull
    public abstract String type();
}
