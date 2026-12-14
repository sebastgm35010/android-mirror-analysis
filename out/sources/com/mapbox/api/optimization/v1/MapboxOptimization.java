package com.mapbox.api.optimization.v1;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.Bearing;
import com.mapbox.api.directions.v5.utils.FormatUtils;
import com.mapbox.api.optimization.v1.models.OptimizationAdapterFactory;
import com.mapbox.api.optimization.v1.models.OptimizationResponse;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ApiCallHelper;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.Point;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxOptimization extends MapboxService<OptimizationResponse, OptimizationService> {

    @AutoValue.Builder
    public static abstract class Builder {
        private String[] annotations;
        private double[] radiuses;
        private List<Integer[]> distributions = new ArrayList();
        private List<Bearing> bearings = new ArrayList();
        private List<Point> coordinates = new ArrayList();

        private static String formatCoordinates(List<Point> list) {
            ArrayList arrayList = new ArrayList();
            for (Point point : list) {
                arrayList.add(String.format(Locale.US, "%s,%s", FormatUtils.formatDouble(point.longitude()), FormatUtils.formatDouble(point.latitude())));
            }
            return TextUtils.join(";", arrayList.toArray());
        }

        public abstract Builder accessToken(@NonNull String str);

        abstract Builder annotations(@Nullable String str);

        public Builder annotations(@Nullable @DirectionsCriteria.AnnotationCriteria String... strArr) {
            this.annotations = strArr;
            return this;
        }

        abstract MapboxOptimization autoBuild();

        public abstract Builder baseUrl(@NonNull String str);

        public Builder bearing(double d7, double d8) {
            this.bearings.add(Bearing.builder().angle(d7).degrees(d8).build());
            return this;
        }

        abstract Builder bearings(@Nullable String str);

        public MapboxOptimization build() {
            List<Point> list = this.coordinates;
            if (list == null || list.size() < 2) {
                throw new ServicesException("At least two coordinates must be provided with your APIrequest.");
            }
            coordinates(formatCoordinates(this.coordinates));
            bearings(FormatUtils.formatBearings(this.bearings));
            annotations(TextUtils.join(",", this.annotations));
            radiuses(TextUtils.formatRadiuses(this.radiuses));
            distributions(FormatUtils.formatDistributions(this.distributions));
            MapboxOptimization mapboxOptimizationAutoBuild = autoBuild();
            if (MapboxUtils.isAccessTokenValid(mapboxOptimizationAutoBuild.accessToken())) {
                return mapboxOptimizationAutoBuild;
            }
            throw new ServicesException("Using Mapbox Services requires setting a valid access token.");
        }

        public abstract Builder clientAppName(@NonNull String str);

        public Builder coordinate(@NonNull Point point) {
            this.coordinates.add(point);
            return this;
        }

        abstract Builder coordinates(@NonNull String str);

        public Builder coordinates(@NonNull List<Point> list) {
            this.coordinates.addAll(list);
            return this;
        }

        public abstract Builder destination(@Nullable @DirectionsCriteria.DestinationCriteria String str);

        public Builder distribution(@Nullable Integer num, @Nullable Integer num2) {
            this.distributions.add(new Integer[]{num, num2});
            return this;
        }

        abstract Builder distributions(@Nullable String str);

        public abstract Builder geometries(@Nullable @DirectionsCriteria.GeometriesCriteria String str);

        public abstract Builder language(@Nullable String str);

        public Builder language(@Nullable Locale locale) {
            if (locale != null) {
                language(locale.getLanguage());
            }
            return this;
        }

        public abstract Builder overview(@Nullable @DirectionsCriteria.OverviewCriteria String str);

        public abstract Builder profile(@NonNull @DirectionsCriteria.ProfileCriteria String str);

        abstract Builder radiuses(@Nullable String str);

        public Builder radiuses(@FloatRange(from = 0.0d) double... dArr) {
            this.radiuses = dArr;
            return this;
        }

        public abstract Builder roundTrip(@Nullable Boolean bool);

        public abstract Builder source(@Nullable @DirectionsCriteria.SourceCriteria String str);

        public abstract Builder steps(@Nullable Boolean bool);

        public abstract Builder user(@NonNull String str);
    }

    protected MapboxOptimization() {
        super(OptimizationService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxOptimization.Builder().baseUrl("https://api.mapbox.com").profile("driving").user("mapbox").geometries(DirectionsCriteria.GEOMETRY_POLYLINE6);
    }

    @NonNull
    abstract String accessToken();

    @Nullable
    abstract String annotations();

    @Override // com.mapbox.core.MapboxService
    @NonNull
    protected abstract String baseUrl();

    @Nullable
    abstract String bearings();

    @Nullable
    abstract String clientAppName();

    @NonNull
    abstract String coordinates();

    @Nullable
    abstract String destination();

    @Nullable
    abstract String distributions();

    @Override // com.mapbox.core.MapboxService
    public void enqueueCall(final Callback<OptimizationResponse> callback) {
        getCall().enqueue(new Callback<OptimizationResponse>() { // from class: com.mapbox.api.optimization.v1.MapboxOptimization.1
            @Override // retrofit2.Callback
            public void onFailure(Call<OptimizationResponse> call, Throwable th) {
                callback.onFailure(call, th);
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<OptimizationResponse> call, Response<OptimizationResponse> response) {
                callback.onResponse(call, new OptimizationResponseFactory(MapboxOptimization.this).generate(response));
            }
        });
    }

    @Override // com.mapbox.core.MapboxService
    public Response<OptimizationResponse> executeCall() throws IOException {
        return new OptimizationResponseFactory(this).generate(getCall().execute());
    }

    @Nullable
    abstract String geometries();

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(OptimizationAdapterFactory.create()).registerTypeAdapterFactory(DirectionsAdapterFactory.create());
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<OptimizationResponse> initializeCall() {
        return getService().getCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), user(), profile(), coordinates(), accessToken(), roundTrip(), radiuses(), bearings(), steps(), overview(), geometries(), annotations(), destination(), source(), language(), distributions());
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
    abstract Boolean roundTrip();

    @Nullable
    abstract String source();

    @Nullable
    abstract Boolean steps();

    @NonNull
    abstract String user();
}
