package com.mapbox.api.geocoding.v6;

import android.support.v4.media.MediaDescriptionCompat;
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
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.umeng.analytics.pro.bc;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6ReverseGeocodingRequestOptions implements V6RequestOptions {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract V6ReverseGeocodingRequestOptions build();

        abstract Builder country(String str);

        public Builder country(@NonNull String... strArr) {
            return country(TextUtils.join(",", strArr));
        }

        public abstract Builder language(String str);

        public Builder language(Locale locale) {
            return language(locale.getLanguage());
        }

        abstract Builder latitude(@NonNull Double d7);

        public abstract Builder limit(@IntRange(from = 1, to = MediaDescriptionCompat.BT_FOLDER_TYPE_PLAYLISTS) Integer num);

        abstract Builder longitude(@NonNull Double d7);

        abstract Builder types(List<String> list);

        public Builder types(@NonNull @V6FeatureType.FeatureType String... strArr) {
            return types(Arrays.asList(strArr));
        }

        public abstract Builder worldview(@NonNull @V6Worldview.Worldview String str);
    }

    public static Builder builder(@NonNull Point point) {
        return new C$AutoValue_V6ReverseGeocodingRequestOptions.Builder().longitude(Double.valueOf(point.longitude())).latitude(Double.valueOf(point.latitude()));
    }

    public static TypeAdapter<V6ReverseGeocodingRequestOptions> typeAdapter(Gson gson) {
        return new AutoValue_V6ReverseGeocodingRequestOptions.GsonTypeAdapter(gson);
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
    @SerializedName("country")
    abstract String country();

    @Nullable
    @SerializedName(bc.N)
    abstract String language();

    @NonNull
    @SerializedName(EasyDriveProp.LAT)
    abstract Double latitude();

    @Nullable
    @SerializedName(MapboxMap.QFE_LIMIT)
    abstract Integer limit();

    @NonNull
    @SerializedName(EasyDriveProp.LIT)
    abstract Double longitude();

    @NonNull
    String toJson() {
        return new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).create().toJson(this, V6ReverseGeocodingRequestOptions.class);
    }

    @Nullable
    @SerializedName("types")
    abstract List<String> types();

    @Nullable
    @SerializedName("worldview")
    abstract String worldview();
}
