package com.mapbox.api.isochrone;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.util.Locale;
import retrofit2.Call;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxIsochrone extends MapboxService<FeatureCollection, IsochroneService> {

    @AutoValue.Builder
    public static abstract class Builder {
        private String[] contoursColors;
        private Integer[] contoursMinutes;

        public abstract Builder accessToken(@NonNull String str);

        public Builder addContoursColors(@Nullable String... strArr) {
            this.contoursColors = strArr;
            return this;
        }

        public Builder addContoursMinutes(@IntRange(from = 0, to = 60) @NonNull Integer... numArr) {
            this.contoursMinutes = numArr;
            return this;
        }

        abstract MapboxIsochrone autoBuild();

        public abstract Builder baseUrl(@NonNull String str);

        public MapboxIsochrone build() {
            Integer[] numArr;
            Integer[] numArr2 = this.contoursMinutes;
            if (numArr2 != null) {
                if (numArr2.length < 1) {
                    throw new ServicesException("A query with at least one specified minute amount is required.");
                }
                if (numArr2.length >= 2) {
                    int i7 = 0;
                    while (true) {
                        Integer[] numArr3 = this.contoursMinutes;
                        if (i7 >= numArr3.length - 1) {
                            break;
                        }
                        int iIntValue = numArr3[i7].intValue();
                        i7++;
                        if (iIntValue > this.contoursMinutes[i7].intValue()) {
                            throw new ServicesException("The minutes must be listed in order from the lowest number to the highest number.");
                        }
                    }
                }
                contoursMinutes(TextUtils.join(",", this.contoursMinutes));
            }
            String[] strArr = this.contoursColors;
            if (strArr != null) {
                contoursColors(TextUtils.join(",", strArr));
            }
            String[] strArr2 = this.contoursColors;
            if (strArr2 != null && (numArr = this.contoursMinutes) != null && strArr2.length != numArr.length) {
                throw new ServicesException("Number of color elements must match number of minute elements provided.");
            }
            MapboxIsochrone mapboxIsochroneAutoBuild = autoBuild();
            if (!MapboxUtils.isAccessTokenValid(mapboxIsochroneAutoBuild.accessToken())) {
                throw new ServicesException("Using the Mapbox Isochrone API requires setting a valid access token.");
            }
            if (TextUtils.isEmpty(mapboxIsochroneAutoBuild.coordinates())) {
                throw new ServicesException("A query with longitude and latitude values is required.");
            }
            if (TextUtils.isEmpty(mapboxIsochroneAutoBuild.profile())) {
                throw new ServicesException("A query with a set Directions profile (cycling, walking, or driving) is required.");
            }
            if (TextUtils.isEmpty(mapboxIsochroneAutoBuild.contoursMinutes())) {
                throw new ServicesException("A query with at least one specified minute amount is required.");
            }
            if (mapboxIsochroneAutoBuild.contoursColors() == null || !mapboxIsochroneAutoBuild.contoursColors().contains("#")) {
                return mapboxIsochroneAutoBuild;
            }
            throw new ServicesException("Make sure that none of the contour color HEX values have a # in front of it. Provide a list of the HEX values without any # symbols.");
        }

        abstract Builder contoursColors(@Nullable String str);

        abstract Builder contoursMinutes(@NonNull String str);

        public Builder coordinates(@NonNull Point point) {
            coordinates(String.format(Locale.US, "%s,%s", TextUtils.formatCoordinate(point.longitude()), TextUtils.formatCoordinate(point.latitude())));
            return this;
        }

        public abstract Builder coordinates(@NonNull String str);

        public abstract Builder denoise(@Nullable @FloatRange(from = 0.0d, to = 1.0d) Float f7);

        public abstract Builder generalize(@Nullable @FloatRange(from = 0.0d) Float f7);

        public abstract Builder polygons(@Nullable Boolean bool);

        public abstract Builder profile(@Nullable @IsochroneCriteria.IsochroneProfile String str);

        public abstract Builder user(@NonNull String str);
    }

    protected MapboxIsochrone() {
        super(IsochroneService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxIsochrone.Builder().baseUrl("https://api.mapbox.com").user("mapbox");
    }

    @NonNull
    abstract String accessToken();

    @Override // com.mapbox.core.MapboxService
    @NonNull
    protected abstract String baseUrl();

    @Nullable
    abstract String contoursColors();

    @NonNull
    abstract String contoursMinutes();

    @NonNull
    abstract String coordinates();

    @Nullable
    abstract Float denoise();

    @Nullable
    abstract Float generalize();

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(GeoJsonAdapterFactory.create()).registerTypeAdapterFactory(GeometryAdapterFactory.create());
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<FeatureCollection> initializeCall() {
        return getService().getCall(user(), profile(), coordinates(), contoursMinutes(), accessToken(), contoursColors(), polygons(), denoise(), generalize());
    }

    @Nullable
    abstract Boolean polygons();

    @NonNull
    abstract String profile();

    @NonNull
    abstract String user();
}
