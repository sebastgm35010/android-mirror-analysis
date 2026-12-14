package com.mapbox.api.geocoding.v6;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.api.geocoding.v6.models.V6Response;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ApiCallHelper;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.geojson.GeometryAdapterFactory;
import retrofit2.Call;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxV6Geocoding extends MapboxV6BaseGeocoding<V6Response> {

    @AutoValue.Builder
    public static abstract class Builder extends MapboxV6BaseGeocoding.BaseBuilder<Builder> {
        public abstract MapboxV6Geocoding build();

        abstract Builder requestOptions(@NonNull V6RequestOptions v6RequestOptions);
    }

    public static Builder builder(@NonNull String str, @NonNull V6RequestOptions v6RequestOptions) {
        if (!MapboxUtils.isAccessTokenValid(str)) {
            throw new ServicesException("Using Mapbox Services requires setting a valid access accessToken");
        }
        if ((v6RequestOptions instanceof V6ForwardGeocodingRequestOptions) || (v6RequestOptions instanceof V6ReverseGeocodingRequestOptions)) {
            return new AutoValue_MapboxV6Geocoding.Builder().accessToken(str).baseUrl("https://api.mapbox.com").requestOptions(v6RequestOptions);
        }
        throw new ServicesException("Unsupported type of request options: " + v6RequestOptions.getClass());
    }

    @NonNull
    private Call<V6Response> forwardGeocodingCall(@NonNull V6ForwardGeocodingRequestOptions v6ForwardGeocodingRequestOptions, @NonNull String str) {
        return getService().forwardGeocoding(ApiCallHelper.getHeaderUserAgent(clientAppName()), str, accessToken(), permanent(), v6ForwardGeocodingRequestOptions.autocomplete(), v6ForwardGeocodingRequestOptions.apiFormattedBbox(), v6ForwardGeocodingRequestOptions.country(), v6ForwardGeocodingRequestOptions.language(), v6ForwardGeocodingRequestOptions.limit(), v6ForwardGeocodingRequestOptions.proximity(), v6ForwardGeocodingRequestOptions.apiFormattedTypes(), v6ForwardGeocodingRequestOptions.worldview());
    }

    @NonNull
    private Call<V6Response> reverseGeocodingCall(@NonNull V6ReverseGeocodingRequestOptions v6ReverseGeocodingRequestOptions) {
        return getService().reverseGeocoding(ApiCallHelper.getHeaderUserAgent(clientAppName()), accessToken(), v6ReverseGeocodingRequestOptions.longitude(), v6ReverseGeocodingRequestOptions.latitude(), permanent(), v6ReverseGeocodingRequestOptions.country(), v6ReverseGeocodingRequestOptions.language(), v6ReverseGeocodingRequestOptions.limit(), v6ReverseGeocodingRequestOptions.apiFormattedTypes(), v6ReverseGeocodingRequestOptions.worldview());
    }

    @NonNull
    private Call<V6Response> structuredInputCall(@NonNull V6ForwardGeocodingRequestOptions v6ForwardGeocodingRequestOptions) {
        return getService().structureInputForwardGeocoding(ApiCallHelper.getHeaderUserAgent(clientAppName()), accessToken(), v6ForwardGeocodingRequestOptions.addressLine1(), v6ForwardGeocodingRequestOptions.addressNumber(), v6ForwardGeocodingRequestOptions.street(), v6ForwardGeocodingRequestOptions.block(), v6ForwardGeocodingRequestOptions.place(), v6ForwardGeocodingRequestOptions.region(), v6ForwardGeocodingRequestOptions.postcode(), v6ForwardGeocodingRequestOptions.locality(), v6ForwardGeocodingRequestOptions.neighborhood(), permanent(), v6ForwardGeocodingRequestOptions.autocomplete(), v6ForwardGeocodingRequestOptions.apiFormattedBbox(), v6ForwardGeocodingRequestOptions.country(), v6ForwardGeocodingRequestOptions.language(), v6ForwardGeocodingRequestOptions.limit(), v6ForwardGeocodingRequestOptions.proximity(), v6ForwardGeocodingRequestOptions.apiFormattedTypes(), v6ForwardGeocodingRequestOptions.worldview());
    }

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(V6GeocodingAdapterFactory.create()).registerTypeAdapterFactory(GeometryAdapterFactory.create());
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<V6Response> initializeCall() {
        V6RequestOptions v6RequestOptionsRequestOptions = requestOptions();
        if (v6RequestOptionsRequestOptions instanceof V6ReverseGeocodingRequestOptions) {
            return reverseGeocodingCall((V6ReverseGeocodingRequestOptions) v6RequestOptionsRequestOptions);
        }
        if (v6RequestOptionsRequestOptions instanceof V6ForwardGeocodingRequestOptions) {
            V6ForwardGeocodingRequestOptions v6ForwardGeocodingRequestOptions = (V6ForwardGeocodingRequestOptions) v6RequestOptionsRequestOptions;
            return v6ForwardGeocodingRequestOptions.query() != null ? forwardGeocodingCall(v6ForwardGeocodingRequestOptions, v6ForwardGeocodingRequestOptions.query()) : structuredInputCall(v6ForwardGeocodingRequestOptions);
        }
        throw new ServicesException("Unsupported type of request options: " + v6RequestOptionsRequestOptions.getClass());
    }

    @NonNull
    abstract V6RequestOptions requestOptions();
}
