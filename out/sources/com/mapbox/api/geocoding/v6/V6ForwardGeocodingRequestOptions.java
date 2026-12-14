package com.mapbox.api.geocoding.v6;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.umeng.analytics.pro.bc;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6ForwardGeocodingRequestOptions implements V6RequestOptions {

    @AutoValue.Builder
    public static abstract class Builder {
        abstract Builder addressLine1(String str);

        abstract Builder addressNumber(String str);

        public abstract Builder autocomplete(@Nullable Boolean bool);

        abstract Builder bbox(List<Double> list);

        abstract Builder block(String str);

        public Builder boundingBox(@NonNull BoundingBox boundingBox) {
            return bbox(Arrays.asList(Double.valueOf(boundingBox.southwest().longitude()), Double.valueOf(boundingBox.southwest().latitude()), Double.valueOf(boundingBox.northeast().longitude()), Double.valueOf(boundingBox.northeast().latitude())));
        }

        public abstract V6ForwardGeocodingRequestOptions build();

        abstract Builder country(String str);

        public Builder country(@NonNull String... strArr) {
            return country(TextUtils.join(",", strArr));
        }

        public abstract Builder language(String str);

        public Builder language(Locale locale) {
            return language(locale.getLanguage());
        }

        public abstract Builder limit(@IntRange(from = 1, to = MapboxMap.QFE_DEFAULT_LIMIT) Integer num);

        abstract Builder locality(String str);

        abstract Builder neighborhood(String str);

        abstract Builder place(String str);

        abstract Builder postcode(String str);

        public Builder proximity(@NonNull Point point) {
            return proximity(String.format(Locale.US, "%s,%s", TextUtils.formatCoordinate(point.longitude()), TextUtils.formatCoordinate(point.latitude())));
        }

        abstract Builder proximity(@NonNull String str);

        abstract Builder query(@NonNull String str);

        abstract Builder region(String str);

        abstract Builder street(String str);

        abstract Builder types(List<String> list);

        public Builder types(@NonNull @V6FeatureType.FeatureType String... strArr) {
            return types(Arrays.asList(strArr));
        }

        public Builder withIpAsProximity() {
            return proximity("ip");
        }

        public abstract Builder worldview(@NonNull @V6Worldview.Worldview String str);
    }

    public static Builder builder(@NonNull String str) {
        if (str.isEmpty()) {
            throw new ServicesException("Search query can't be empty");
        }
        return new C$AutoValue_V6ForwardGeocodingRequestOptions.Builder().query(str);
    }

    public static TypeAdapter<V6ForwardGeocodingRequestOptions> typeAdapter(Gson gson) {
        return new AutoValue_V6ForwardGeocodingRequestOptions.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("address_line1")
    abstract String addressLine1();

    @Nullable
    @SerializedName("address_number")
    abstract String addressNumber();

    String apiFormattedBbox() {
        List<Double> listBbox = bbox();
        if (listBbox == null || listBbox.size() != 4) {
            return null;
        }
        return String.format(Locale.US, "%s,%s,%s,%s", TextUtils.formatCoordinate(listBbox.get(0).doubleValue()), TextUtils.formatCoordinate(listBbox.get(1).doubleValue()), TextUtils.formatCoordinate(listBbox.get(2).doubleValue()), TextUtils.formatCoordinate(listBbox.get(3).doubleValue()));
    }

    @Nullable
    String apiFormattedTypes() {
        List<String> listTypes = types();
        if (listTypes != null) {
            return TextUtils.join(",", listTypes.toArray());
        }
        return null;
    }

    @Nullable
    @SerializedName("autocomplete")
    abstract Boolean autocomplete();

    @Nullable
    @SerializedName("bbox")
    abstract List<Double> bbox();

    @Nullable
    @SerializedName(V6FeatureType.BLOCK)
    abstract String block();

    @Nullable
    @SerializedName("country")
    abstract String country();

    @Nullable
    @SerializedName(bc.N)
    abstract String language();

    @Nullable
    @SerializedName(MapboxMap.QFE_LIMIT)
    abstract Integer limit();

    @Nullable
    @SerializedName("locality")
    abstract String locality();

    @Nullable
    @SerializedName("neighborhood")
    abstract String neighborhood();

    @Nullable
    @SerializedName("place")
    abstract String place();

    @Nullable
    @SerializedName("postcode")
    abstract String postcode();

    @Nullable
    @SerializedName("proximity")
    abstract String proximity();

    @Nullable
    @SerializedName("q")
    abstract String query();

    @Nullable
    @SerializedName("region")
    abstract String region();

    @Nullable
    @SerializedName(V6FeatureType.STREET)
    abstract String street();

    @NonNull
    String toJson() {
        return new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).create().toJson(this, V6ForwardGeocodingRequestOptions.class);
    }

    @Nullable
    @SerializedName("types")
    abstract List<String> types();

    @Nullable
    @SerializedName("worldview")
    abstract String worldview();

    public static Builder builder(@NonNull V6StructuredInputQuery v6StructuredInputQuery) {
        return new C$AutoValue_V6ForwardGeocodingRequestOptions.Builder().addressLine1(v6StructuredInputQuery.addressLine1()).addressNumber(v6StructuredInputQuery.addressNumber()).street(v6StructuredInputQuery.street()).block(v6StructuredInputQuery.block()).place(v6StructuredInputQuery.place()).region(v6StructuredInputQuery.region()).postcode(v6StructuredInputQuery.postcode()).locality(v6StructuredInputQuery.locality()).neighborhood(v6StructuredInputQuery.neighborhood());
    }
}
