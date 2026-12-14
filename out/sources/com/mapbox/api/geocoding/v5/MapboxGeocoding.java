package com.mapbox.api.geocoding.v5;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.api.geocoding.v5.models.GeocodingAdapterFactory;
import com.mapbox.api.geocoding.v5.models.GeocodingResponse;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ApiCallHelper;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.constants.GeoJsonConstants;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;
import com.mapbox.maps.MapboxMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxGeocoding extends MapboxService<GeocodingResponse, GeocodingService> {
    private Call<List<GeocodingResponse>> batchCall;

    @AutoValue.Builder
    public static abstract class Builder {
        private List<String> countries = new ArrayList();
        private List<String> intersectionStreets = new ArrayList();

        public abstract Builder accessToken(@NonNull String str);

        abstract MapboxGeocoding autoBuild();

        public abstract Builder autocomplete(Boolean bool);

        public abstract Builder baseUrl(@NonNull String str);

        public Builder bbox(BoundingBox boundingBox) {
            bbox(boundingBox.southwest().longitude(), boundingBox.southwest().latitude(), boundingBox.northeast().longitude(), boundingBox.northeast().latitude());
            return this;
        }

        public abstract Builder bbox(@NonNull String str);

        public MapboxGeocoding build() {
            if (!this.countries.isEmpty()) {
                country(TextUtils.join(",", this.countries.toArray()));
            }
            if (this.intersectionStreets.size() == 2) {
                query(TextUtils.join(" and ", this.intersectionStreets.toArray()));
                geocodingTypes("address");
            }
            MapboxGeocoding mapboxGeocodingAutoBuild = autoBuild();
            if (!MapboxUtils.isAccessTokenValid(mapboxGeocodingAutoBuild.accessToken())) {
                throw new ServicesException("Using Mapbox Services requires setting a valid access token.");
            }
            if (mapboxGeocodingAutoBuild.query().isEmpty()) {
                throw new ServicesException("A query with at least one character or digit is required.");
            }
            if (mapboxGeocodingAutoBuild.reverseMode() != null && mapboxGeocodingAutoBuild.limit() != null && !mapboxGeocodingAutoBuild.limit().equals("1")) {
                throw new ServicesException("Limit must be combined with a single type parameter");
            }
            if (this.intersectionStreets.size() == 2) {
                if (!mapboxGeocodingAutoBuild.mode().equals(GeocodingCriteria.MODE_PLACES) && !mapboxGeocodingAutoBuild.mode().equals(GeocodingCriteria.MODE_PLACES_PERMANENT)) {
                    throw new ServicesException("Geocoding mode must be GeocodingCriteria.MODE_PLACES or GeocodingCriteria.MODE_PLACES_PERMANENT for intersection search.");
                }
                if (TextUtils.isEmpty(mapboxGeocodingAutoBuild.geocodingTypes()) || !mapboxGeocodingAutoBuild.geocodingTypes().equals("address")) {
                    throw new ServicesException("Geocoding type must be set to Geocoding Criteria.TYPE_ADDRESS for intersection search.");
                }
                if (TextUtils.isEmpty(mapboxGeocodingAutoBuild.proximity())) {
                    throw new ServicesException("Geocoding proximity must be set for intersection search.");
                }
            }
            return mapboxGeocodingAutoBuild;
        }

        public abstract Builder clientAppName(@NonNull String str);

        public abstract Builder country(String str);

        public Builder country(Locale locale) {
            this.countries.add(locale.getCountry());
            return this;
        }

        public abstract Builder fuzzyMatch(Boolean bool);

        abstract Builder geocodingTypes(String str);

        public Builder geocodingTypes(@NonNull @GeocodingCriteria.GeocodingTypeCriteria String... strArr) {
            geocodingTypes(TextUtils.join(",", strArr));
            return this;
        }

        public Builder intersectionStreets(@NonNull String str, @NonNull String str2) {
            this.intersectionStreets.add(str);
            this.intersectionStreets.add(str2);
            return this;
        }

        public abstract Builder languages(String str);

        public Builder languages(Locale... localeArr) {
            String[] strArr = new String[localeArr.length];
            for (int i7 = 0; i7 < localeArr.length; i7++) {
                strArr[i7] = localeArr[i7].getLanguage();
            }
            languages(TextUtils.join(",", strArr));
            return this;
        }

        public Builder limit(@IntRange(from = 1, to = MapboxMap.QFE_DEFAULT_LIMIT) int i7) {
            limit(String.valueOf(i7));
            return this;
        }

        abstract Builder limit(String str);

        public abstract Builder mode(@NonNull @GeocodingCriteria.GeocodingModeCriteria String str);

        public Builder proximity(@NonNull Point point) {
            proximity(String.format(Locale.US, "%s,%s", TextUtils.formatCoordinate(point.longitude()), Double.valueOf(point.latitude())));
            return this;
        }

        abstract Builder proximity(String str);

        public Builder query(@NonNull Point point) {
            query(String.format(Locale.US, "%s,%s", TextUtils.formatCoordinate(point.longitude()), TextUtils.formatCoordinate(point.latitude())));
            return this;
        }

        public abstract Builder query(@NonNull String str);

        public abstract Builder reverseMode(@Nullable @GeocodingCriteria.GeocodingReverseModeCriteria String str);

        public abstract Builder routing(Boolean bool);

        public Builder country(String... strArr) {
            this.countries.addAll(Arrays.asList(strArr));
            return this;
        }

        public Builder bbox(Point point, Point point2) {
            bbox(point.longitude(), point.latitude(), point2.longitude(), point2.latitude());
            return this;
        }

        public Builder bbox(@FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = GeoJsonConstants.MAX_LONGITUDE) double d7, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = GeoJsonConstants.MAX_LATITUDE) double d8, @FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = GeoJsonConstants.MAX_LONGITUDE) double d9, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = GeoJsonConstants.MAX_LATITUDE) double d10) {
            bbox(String.format(Locale.US, "%s,%s,%s,%s", TextUtils.formatCoordinate(d7), TextUtils.formatCoordinate(d8), TextUtils.formatCoordinate(d9), TextUtils.formatCoordinate(d10)));
            return this;
        }
    }

    protected MapboxGeocoding() {
        super(GeocodingService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxGeocoding.Builder().baseUrl("https://api.mapbox.com").mode(GeocodingCriteria.MODE_PLACES);
    }

    private Call<List<GeocodingResponse>> getBatchCall() {
        Call<List<GeocodingResponse>> call = this.batchCall;
        if (call != null) {
            return call;
        }
        if (mode().equals(GeocodingCriteria.MODE_PLACES)) {
            throw new ServicesException("Use getCall() for non-batch calls or set the mode to `permanent` for batch requests.");
        }
        Call<List<GeocodingResponse>> batchCall = getService().getBatchCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), mode(), query(), accessToken(), country(), proximity(), geocodingTypes(), autocomplete(), bbox(), limit(), languages(), reverseMode(), fuzzyMatch());
        this.batchCall = batchCall;
        return batchCall;
    }

    @NonNull
    abstract String accessToken();

    @Nullable
    abstract Boolean autocomplete();

    @Override // com.mapbox.core.MapboxService
    @NonNull
    protected abstract String baseUrl();

    @Nullable
    abstract String bbox();

    public void cancelBatchCall() {
        getBatchCall().cancel();
    }

    @Nullable
    abstract String clientAppName();

    public Call<List<GeocodingResponse>> cloneBatchCall() {
        return getBatchCall().clone();
    }

    @Nullable
    abstract String country();

    public void enqueueBatchCall(Callback<List<GeocodingResponse>> callback) {
        getBatchCall().enqueue(callback);
    }

    public Response<List<GeocodingResponse>> executeBatchCall() throws IOException {
        return getBatchCall().execute();
    }

    @Nullable
    abstract Boolean fuzzyMatch();

    @Nullable
    abstract String geocodingTypes();

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(GeocodingAdapterFactory.create()).registerTypeAdapterFactory(GeometryAdapterFactory.create()).registerTypeAdapterFactory(SingleElementSafeListTypeAdapter.FACTORY).registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter());
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<GeocodingResponse> initializeCall() {
        if (mode().contains(GeocodingCriteria.MODE_PLACES_PERMANENT)) {
            throw new IllegalArgumentException("Use getBatchCall() for batch calls.");
        }
        return getService().getCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), mode(), query(), accessToken(), country(), proximity(), geocodingTypes(), autocomplete(), bbox(), limit(), languages(), reverseMode(), fuzzyMatch(), routing());
    }

    @Nullable
    abstract String languages();

    @Nullable
    abstract String limit();

    @NonNull
    abstract String mode();

    @Nullable
    abstract String proximity();

    @NonNull
    abstract String query();

    @Nullable
    abstract String reverseMode();

    @Nullable
    abstract Boolean routing();
}
