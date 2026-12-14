package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.geocoding.v6.V6GeocodingAdapterFactory;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.umeng.ccg.a;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6BatchResponse implements Serializable {
    @NonNull
    public static V6BatchResponse fromJson(@NonNull String str) {
        return (V6BatchResponse) new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).create().fromJson(str, V6BatchResponse.class);
    }

    public static TypeAdapter<V6BatchResponse> typeAdapter(Gson gson) {
        return new AutoValue_V6BatchResponse.GsonTypeAdapter(gson);
    }

    @NonNull
    @SerializedName(a.f46638v)
    public abstract List<V6Response> responses();
}
