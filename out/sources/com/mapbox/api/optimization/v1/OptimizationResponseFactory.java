package com.mapbox.api.optimization.v1;

import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.optimization.v1.models.OptimizationResponse;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
class OptimizationResponseFactory {
    private final MapboxOptimization mapboxOptimization;

    OptimizationResponseFactory(MapboxOptimization mapboxOptimization) {
        this.mapboxOptimization = mapboxOptimization;
    }

    private List<DirectionsRoute> generateDirectionRoutes(Response<OptimizationResponse> response) {
        List<DirectionsRoute> listTrips = response.body().trips();
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < listTrips.size(); i7++) {
            arrayList.add(listTrips.get(i7).toBuilder().routeOptions(generateRouteOptions()).routeIndex(String.valueOf(i7)).build());
        }
        return arrayList;
    }

    private RouteOptions generateRouteOptions() {
        RouteOptions.Builder builderBaseUrl = RouteOptions.builder().profile(this.mapboxOptimization.profile()).coordinates(this.mapboxOptimization.coordinates()).annotations(this.mapboxOptimization.annotations()).bearings(this.mapboxOptimization.bearings()).language(this.mapboxOptimization.language()).radiuses(this.mapboxOptimization.radiuses()).user(this.mapboxOptimization.user()).overview(this.mapboxOptimization.overview()).steps(this.mapboxOptimization.steps()).baseUrl(this.mapboxOptimization.baseUrl());
        if (this.mapboxOptimization.geometries() != null) {
            builderBaseUrl.geometries(this.mapboxOptimization.geometries());
        }
        return builderBaseUrl.build();
    }

    private boolean isNotSuccessful(Response<OptimizationResponse> response) {
        return !response.isSuccessful() || response.body() == null || response.body().trips() == null || response.body().trips().isEmpty();
    }

    Response<OptimizationResponse> generate(Response<OptimizationResponse> response) {
        return isNotSuccessful(response) ? response : Response.success(response.body().toBuilder().trips(generateDirectionRoutes(response)).build(), new okhttp3.Response.Builder().code(200).message("OK").protocol(response.raw().protocol()).headers(response.headers()).request(response.raw().request()).build());
    }
}
