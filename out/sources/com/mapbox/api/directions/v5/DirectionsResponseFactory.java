package com.mapbox.api.directions.v5;

import androidx.annotation.NonNull;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.RouteOptions;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
class DirectionsResponseFactory {
    DirectionsResponseFactory() {
    }

    static Response<DirectionsResponse> generate(@NonNull RouteOptions routeOptions, Response<DirectionsResponse> response) {
        return isNotSuccessful(response) ? response : Response.success(response.body().updateWithRequestData(routeOptions), response.raw());
    }

    private static boolean isNotSuccessful(Response<DirectionsResponse> response) {
        return !response.isSuccessful() || response.body() == null;
    }
}
