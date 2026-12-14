package com.mapbox.api.matching.v5;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.utils.FormatUtils;
import com.mapbox.api.matching.v5.models.MapMatchingAdapterFactory;
import com.mapbox.api.matching.v5.models.MapMatchingResponse;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ApiCallHelper;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.Point;
import java.io.IOException;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxMapMatching extends MapboxService<MapMatchingResponse, MapMatchingService> {
    public static final String IGNORE_ACCESS = "access";
    public static final String IGNORE_ONEWAYS = "oneways";
    public static final String IGNORE_RESTRICTIONS = "restrictions";

    @AutoValue.Builder
    public static abstract class Builder {
        private String[] annotations;
        private String[] approaches;
        private List<Point> coordinates = new ArrayList();
        private String[] ignores;
        private Double[] radiuses;
        private String[] timestamps;
        private Integer[] waypointIndices;
        private String[] waypointNames;

        private static String formatCoordinates(List<Point> list) {
            ArrayList arrayList = new ArrayList();
            for (Point point : list) {
                arrayList.add(String.format(Locale.US, "%s,%s", FormatUtils.formatDouble(point.longitude()), FormatUtils.formatDouble(point.latitude())));
            }
            return TextUtils.join(";", arrayList.toArray());
        }

        @NonNull
        public abstract Builder accessToken(@NonNull String str);

        @NonNull
        public Builder addApproaches(@Nullable String... strArr) {
            this.approaches = strArr;
            return this;
        }

        @NonNull
        public Builder addIgnore(@Nullable @IgnoreScope String... strArr) {
            this.ignores = strArr;
            return this;
        }

        @NonNull
        public Builder addWaypointNames(@Nullable String... strArr) {
            this.waypointNames = strArr;
            return this;
        }

        @NonNull
        protected abstract Builder annotations(@Nullable String str);

        @NonNull
        public Builder annotations(@Nullable @DirectionsCriteria.AnnotationCriteria String... strArr) {
            this.annotations = strArr;
            return this;
        }

        @NonNull
        abstract Builder approaches(@Nullable String str);

        @NonNull
        protected abstract MapboxMapMatching autoBuild();

        @NonNull
        public abstract Builder bannerInstructions(@Nullable Boolean bool);

        @NonNull
        public abstract Builder baseUrl(String str);

        @NonNull
        public MapboxMapMatching build() {
            List<Point> list = this.coordinates;
            if (list == null || list.size() < 2) {
                throw new ServicesException("At least two coordinates must be provided with your API request.");
            }
            Double[] dArr = this.radiuses;
            if (dArr != null && dArr.length != this.coordinates.size()) {
                throw new ServicesException("There must be as many radiuses as there are coordinates.");
            }
            String[] strArr = this.timestamps;
            if (strArr != null && strArr.length != this.coordinates.size()) {
                throw new ServicesException("There must be as many timestamps as there are coordinates.");
            }
            Integer[] numArr = this.waypointIndices;
            if (numArr != null) {
                if (numArr.length < 2) {
                    throw new ServicesException("Waypoints must be a list of at least two indexes separated by ';'");
                }
                if (numArr[0].intValue() == 0) {
                    Integer[] numArr2 = this.waypointIndices;
                    if (numArr2[numArr2.length - 1].intValue() == this.coordinates.size() - 1) {
                        int i7 = 1;
                        while (true) {
                            Integer[] numArr3 = this.waypointIndices;
                            if (i7 >= numArr3.length - 1) {
                                break;
                            }
                            if (numArr3[i7].intValue() < 0 || this.waypointIndices[i7].intValue() >= this.coordinates.size()) {
                                throw new ServicesException("Waypoints index too large (no corresponding coordinate)");
                            }
                            i7++;
                        }
                    }
                }
                throw new ServicesException("Waypoints must contain indices of the first and last coordinates");
            }
            String[] strArr2 = this.waypointNames;
            if (strArr2 != null) {
                waypointNames(FormatUtils.join(";", Arrays.asList(strArr2)));
            }
            String[] strArr3 = this.approaches;
            if (strArr3 != null) {
                if (strArr3.length != this.coordinates.size()) {
                    throw new ServicesException("Number of approach elements must match number of coordinates provided.");
                }
                String strJoin = FormatUtils.join(";", Arrays.asList(this.approaches));
                if (strJoin == null) {
                    throw new ServicesException("All approaches values must be one of curb, unrestricted");
                }
                approaches(strJoin);
            }
            String[] strArr4 = this.ignores;
            if (strArr4 != null) {
                ignore(FormatUtils.join(",", Arrays.asList(strArr4)));
            }
            coordinates(formatCoordinates(this.coordinates));
            timestamps(TextUtils.join(";", this.timestamps));
            annotations(TextUtils.join(",", this.annotations));
            radiuses(TextUtils.join(";", this.radiuses));
            waypointIndices(TextUtils.join(";", this.waypointIndices));
            MapboxMapMatching mapboxMapMatchingAutoBuild = autoBuild();
            if (MapboxUtils.isAccessTokenValid(mapboxMapMatchingAutoBuild.accessToken())) {
                return mapboxMapMatchingAutoBuild;
            }
            throw new ServicesException("Using Mapbox Services requires setting a valid access token.");
        }

        @NonNull
        public abstract Builder clientAppName(@NonNull String str);

        @NonNull
        public Builder coordinate(@NonNull Point point) {
            this.coordinates.add(point);
            return this;
        }

        @NonNull
        protected abstract Builder coordinates(@NonNull String str);

        @NonNull
        public Builder coordinates(@NonNull List<Point> list) {
            this.coordinates.addAll(list);
            return this;
        }

        @NonNull
        public abstract Builder geometries(@NonNull @DirectionsCriteria.GeometriesCriteria String str);

        @NonNull
        public Builder get() {
            usePostMethod(Boolean.FALSE);
            return this;
        }

        @NonNull
        abstract Builder ignore(@Nullable String str);

        @NonNull
        public abstract Builder language(String str);

        @NonNull
        public Builder language(@Nullable Locale locale) {
            if (locale != null) {
                language(locale.getLanguage());
            }
            return this;
        }

        @NonNull
        public abstract Builder overview(@Nullable @DirectionsCriteria.OverviewCriteria String str);

        @NonNull
        public Builder post() {
            usePostMethod(Boolean.TRUE);
            return this;
        }

        @NonNull
        public abstract Builder profile(@NonNull @DirectionsCriteria.ProfileCriteria String str);

        @NonNull
        abstract Builder radiuses(@Nullable String str);

        @NonNull
        public Builder radiuses(@Nullable @FloatRange(from = 0.0d) Double... dArr) {
            this.radiuses = dArr;
            return this;
        }

        @NonNull
        public abstract Builder roundaboutExits(@Nullable Boolean bool);

        @NonNull
        public abstract Builder steps(@Nullable Boolean bool);

        @NonNull
        public abstract Builder tidy(@Nullable Boolean bool);

        @NonNull
        protected abstract Builder timestamps(@Nullable String str);

        @NonNull
        public Builder timestamps(@Nullable String... strArr) {
            this.timestamps = strArr;
            return this;
        }

        @NonNull
        abstract Builder usePostMethod(@NonNull Boolean bool);

        @NonNull
        public abstract Builder user(@NonNull String str);

        @NonNull
        public abstract Builder voiceInstructions(@Nullable Boolean bool);

        @NonNull
        public abstract Builder voiceUnits(@Nullable @DirectionsCriteria.VoiceUnitCriteria String str);

        @NonNull
        abstract Builder waypointIndices(@Nullable String str);

        @NonNull
        public Builder waypointIndices(@IntRange(from = 0) @Nullable Integer... numArr) {
            this.waypointIndices = numArr;
            return this;
        }

        @NonNull
        abstract Builder waypointNames(@Nullable String str);

        @NonNull
        @Deprecated
        public Builder waypoints(@IntRange(from = 0) @Nullable Integer... numArr) {
            this.waypointIndices = numArr;
            return this;
        }
    }

    @Target({ElementType.ANNOTATION_TYPE, ElementType.PARAMETER})
    @Retention(RetentionPolicy.CLASS)
    public @interface IgnoreScope {
    }

    protected MapboxMapMatching() {
        super(MapMatchingService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxMapMatching.Builder().baseUrl("https://api.mapbox.com").geometries(DirectionsCriteria.GEOMETRY_POLYLINE6).user("mapbox");
    }

    private Call<MapMatchingResponse> callForUrlLength() {
        Call<MapMatchingResponse> call = get();
        return call.request().url().getUrl().length() < 8192 ? call : post();
    }

    private Call<MapMatchingResponse> get() {
        return getService().getCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), user(), profile(), coordinates(), accessToken(), geometries(), radiuses(), steps(), overview(), timestamps(), annotations(), language(), tidy(), roundaboutExits(), bannerInstructions(), voiceInstructions(), voiceUnits(), waypointIndices(), waypointNames(), ignore(), approaches());
    }

    private Call<MapMatchingResponse> post() {
        return getService().postCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), user(), profile(), coordinates(), accessToken(), geometries(), radiuses(), steps(), overview(), timestamps(), annotations(), language(), tidy(), roundaboutExits(), bannerInstructions(), voiceInstructions(), voiceUnits(), waypointIndices(), waypointNames(), ignore(), approaches());
    }

    @NonNull
    abstract String accessToken();

    @Nullable
    abstract String annotations();

    @Nullable
    abstract String approaches();

    @Nullable
    abstract Boolean bannerInstructions();

    @Override // com.mapbox.core.MapboxService
    @NonNull
    protected abstract String baseUrl();

    @Nullable
    abstract String clientAppName();

    @NonNull
    abstract String coordinates();

    @Override // com.mapbox.core.MapboxService
    public void enqueueCall(final Callback<MapMatchingResponse> callback) {
        getCall().enqueue(new Callback<MapMatchingResponse>() { // from class: com.mapbox.api.matching.v5.MapboxMapMatching.1
            @Override // retrofit2.Callback
            public void onFailure(Call<MapMatchingResponse> call, Throwable th) {
                callback.onFailure(call, th);
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<MapMatchingResponse> call, Response<MapMatchingResponse> response) {
                callback.onResponse(call, new MatchingResponseFactory(MapboxMapMatching.this).generate(response));
            }
        });
    }

    @Override // com.mapbox.core.MapboxService
    public Response<MapMatchingResponse> executeCall() throws IOException {
        return new MatchingResponseFactory(this).generate(getCall().execute());
    }

    @NonNull
    abstract String geometries();

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(MapMatchingAdapterFactory.create()).registerTypeAdapterFactory(DirectionsAdapterFactory.create());
    }

    @Nullable
    abstract String ignore();

    @Override // com.mapbox.core.MapboxService
    protected Call<MapMatchingResponse> initializeCall() {
        if (usePostMethod() == null) {
            return callForUrlLength();
        }
        return usePostMethod().booleanValue() ? post() : get();
    }

    @Nullable
    abstract String language();

    @Nullable
    abstract String overview();

    @NonNull
    abstract String profile();

    @Nullable
    abstract String radiuses();

    @Nullable
    abstract Boolean roundaboutExits();

    @Nullable
    abstract Boolean steps();

    @Nullable
    abstract Boolean tidy();

    @Nullable
    abstract String timestamps();

    @Nullable
    abstract Boolean usePostMethod();

    @NonNull
    abstract String user();

    @Nullable
    abstract Boolean voiceInstructions();

    @Nullable
    abstract String voiceUnits();

    @Nullable
    abstract String waypointIndices();

    @Nullable
    abstract String waypointNames();
}
