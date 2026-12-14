package com.mapbox.api.geocoding.v6;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.api.geocoding.v6.models.V6BatchResponse;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ApiCallHelper;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.geojson.GeometryAdapterFactory;
import java.util.Arrays;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Call;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxV6BatchGeocoding extends MapboxV6BaseGeocoding<V6BatchResponse> {

    @AutoValue.Builder
    public static abstract class Builder extends MapboxV6BaseGeocoding.BaseBuilder<Builder> {
        public abstract MapboxV6BatchGeocoding build();

        abstract Builder requestOptions(@NonNull List<? extends V6RequestOptions> list);
    }

    public static Builder builder(@NonNull String str, @NonNull V6RequestOptions... v6RequestOptionsArr) {
        return builder(str, (List<? extends V6RequestOptions>) Arrays.asList(v6RequestOptionsArr));
    }

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).registerTypeAdapterFactory(GeometryAdapterFactory.create());
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<V6BatchResponse> initializeCall() {
        return getService().batchGeocoding(ApiCallHelper.getHeaderUserAgent(clientAppName()), accessToken(), permanent(), RequestBody.create(V6GeocodingUtils.serialize(requestOptions()), MediaType.parse("application/json; charset=utf-8")));
    }

    @NonNull
    abstract List<? extends V6RequestOptions> requestOptions();

    public static Builder builder(@NonNull String str, @NonNull List<? extends V6RequestOptions> list) {
        if (MapboxUtils.isAccessTokenValid(str)) {
            return new AutoValue_MapboxV6BatchGeocoding.Builder().accessToken(str).requestOptions(list).baseUrl("https://api.mapbox.com");
        }
        throw new ServicesException("Using Mapbox Services requires setting a valid access accessToken");
    }
}
