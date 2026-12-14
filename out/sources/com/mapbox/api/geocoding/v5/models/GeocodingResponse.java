package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class GeocodingResponse implements Serializable {
    private static final String TYPE = "FeatureCollection";

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder attribution(@NonNull String str);

        public abstract GeocodingResponse build();

        public abstract Builder features(@NonNull List<CarmenFeature> list);

        public abstract Builder query(@NonNull List<String> list);

        abstract Builder type(@NonNull String str);
    }

    @NonNull
    public static Builder builder() {
        return new C$AutoValue_GeocodingResponse.Builder().type(TYPE);
    }

    @NonNull
    public static GeocodingResponse fromJson(@NonNull String str) {
        return (GeocodingResponse) new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter()).registerTypeAdapterFactory(GeocodingAdapterFactory.create()).create().fromJson(str, GeocodingResponse.class);
    }

    public static TypeAdapter<GeocodingResponse> typeAdapter(Gson gson) {
        return new AutoValue_GeocodingResponse.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract String attribution();

    @NonNull
    public abstract List<CarmenFeature> features();

    @NonNull
    public abstract List<String> query();

    @NonNull
    public abstract Builder toBuilder();

    @NonNull
    public String toJson() {
        return new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter()).registerTypeAdapterFactory(GeocodingAdapterFactory.create()).create().toJson(this, GeocodingResponse.class);
    }

    @NonNull
    public abstract String type();
}
