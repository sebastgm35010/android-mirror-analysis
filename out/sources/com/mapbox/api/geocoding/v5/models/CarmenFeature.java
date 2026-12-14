package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class CarmenFeature implements GeoJson {
    private static final String TYPE = "Feature";

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder address(@Nullable String str);

        public abstract Builder bbox(@Nullable BoundingBox boundingBox);

        public abstract CarmenFeature build();

        public abstract Builder context(@Nullable List<CarmenContext> list);

        public abstract Builder geometry(@Nullable Geometry geometry);

        public abstract Builder id(@Nullable String str);

        public abstract Builder language(@Nullable String str);

        public abstract Builder matchingPlaceName(@Nullable String str);

        public abstract Builder matchingText(@Nullable String str);

        public abstract Builder placeName(@Nullable String str);

        public abstract Builder placeType(@Nullable List<String> list);

        public abstract Builder properties(@Nullable JsonObject jsonObject);

        public abstract Builder rawCenter(@Nullable double[] dArr);

        public abstract Builder relevance(@Nullable Double d7);

        public abstract Builder routablePoints(@Nullable RoutablePoints routablePoints);

        public abstract Builder text(@Nullable String str);

        abstract Builder type(@NonNull String str);
    }

    @NonNull
    public static Builder builder() {
        return new C$AutoValue_CarmenFeature.Builder().type(TYPE).properties(new JsonObject());
    }

    @NonNull
    public static CarmenFeature fromJson(@NonNull String str) {
        CarmenFeature carmenFeature = (CarmenFeature) new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter()).registerTypeAdapterFactory(GeocodingAdapterFactory.create()).create().fromJson(str, CarmenFeature.class);
        return carmenFeature.properties() == null ? carmenFeature.toBuilder().properties(new JsonObject()).build() : carmenFeature;
    }

    public static TypeAdapter<CarmenFeature> typeAdapter(Gson gson) {
        return new AutoValue_CarmenFeature.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String address();

    @Override // com.mapbox.geojson.GeoJson
    @Nullable
    public abstract BoundingBox bbox();

    @Nullable
    public Point center() {
        double[] dArrRawCenter = rawCenter();
        if (dArrRawCenter == null || dArrRawCenter.length != 2) {
            return null;
        }
        return Point.fromLngLat(dArrRawCenter[0], dArrRawCenter[1]);
    }

    @Nullable
    public abstract List<CarmenContext> context();

    @Nullable
    public abstract Geometry geometry();

    @Nullable
    public abstract String id();

    @Nullable
    public abstract String language();

    @Nullable
    @SerializedName("matching_place_name")
    public abstract String matchingPlaceName();

    @Nullable
    @SerializedName("matching_text")
    public abstract String matchingText();

    @Nullable
    @SerializedName("place_name")
    public abstract String placeName();

    @Nullable
    @SerializedName("place_type")
    public abstract List<String> placeType();

    @Nullable
    public abstract JsonObject properties();

    @Nullable
    @SerializedName(TtmlNode.CENTER)
    abstract double[] rawCenter();

    @Nullable
    public abstract Double relevance();

    @Nullable
    @SerializedName("routable_points")
    public abstract RoutablePoints routablePoints();

    @Nullable
    public abstract String text();

    public abstract Builder toBuilder();

    @Override // com.mapbox.geojson.GeoJson
    public String toJson() {
        return new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter()).registerTypeAdapterFactory(GeocodingAdapterFactory.create()).create().toJson((properties() == null || properties().size() != 0) ? this : toBuilder().properties(null).build(), CarmenFeature.class);
    }

    @Override // com.mapbox.geojson.GeoJson
    @NonNull
    @SerializedName("type")
    public abstract String type();
}
