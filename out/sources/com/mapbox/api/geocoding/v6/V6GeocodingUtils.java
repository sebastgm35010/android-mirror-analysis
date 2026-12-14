package com.mapbox.api.geocoding.v6;

import androidx.annotation.NonNull;
import com.google.gson.GsonBuilder;
import com.mapbox.geojson.GeometryAdapterFactory;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
class V6GeocodingUtils {
    V6GeocodingUtils() {
    }

    @NonNull
    public static String serialize(@NonNull V6RequestOptions... v6RequestOptionsArr) {
        return serialize(Arrays.asList(v6RequestOptionsArr));
    }

    @NonNull
    public static String serialize(@NonNull Collection<? extends V6RequestOptions> collection) {
        return new GsonBuilder().registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).create().toJson(collection);
    }
}
