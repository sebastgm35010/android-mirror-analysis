package com.mapbox.api.matching.v5;

import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.matching.v5.models.MapMatchingMatching;
import com.mapbox.api.matching.v5.models.MapMatchingResponse;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
class MatchingResponseFactory {
    private static final String PLACEHOLDER_UUID = "mapmatching";
    private final MapboxMapMatching mapboxMapMatching;

    MatchingResponseFactory(MapboxMapMatching mapboxMapMatching) {
        this.mapboxMapMatching = mapboxMapMatching;
    }

    private List<MapMatchingMatching> generateRouteOptions(Response<MapMatchingResponse> response) {
        List<MapMatchingMatching> listMatchings = response.body().matchings();
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < listMatchings.size(); i7++) {
            arrayList.add(listMatchings.get(i7).toBuilder().routeOptions(RouteOptions.builder().profile(this.mapboxMapMatching.profile()).coordinates(this.mapboxMapMatching.coordinates()).annotations(this.mapboxMapMatching.annotations()).approaches(this.mapboxMapMatching.approaches()).language(this.mapboxMapMatching.language()).radiuses(this.mapboxMapMatching.radiuses()).user(this.mapboxMapMatching.user()).voiceInstructions(this.mapboxMapMatching.voiceInstructions()).bannerInstructions(this.mapboxMapMatching.bannerInstructions()).roundaboutExits(this.mapboxMapMatching.roundaboutExits()).geometries(this.mapboxMapMatching.geometries()).overview(this.mapboxMapMatching.overview()).steps(this.mapboxMapMatching.steps()).voiceUnits(this.mapboxMapMatching.voiceUnits()).waypointIndices(this.mapboxMapMatching.waypointIndices()).waypointNames(this.mapboxMapMatching.waypointNames()).baseUrl(this.mapboxMapMatching.baseUrl()).build()).requestUuid(PLACEHOLDER_UUID).routeIndex(String.valueOf(i7)).build());
        }
        return arrayList;
    }

    private boolean isNotSuccessful(Response<MapMatchingResponse> response) {
        return !response.isSuccessful() || response.body() == null || response.body().matchings() == null || response.body().matchings().isEmpty();
    }

    Response<MapMatchingResponse> generate(Response<MapMatchingResponse> response) {
        return isNotSuccessful(response) ? response : Response.success(response.body().toBuilder().matchings(generateRouteOptions(response)).build(), new okhttp3.Response.Builder().code(200).message("OK").protocol(response.raw().protocol()).headers(response.headers()).request(response.raw().request()).build());
    }
}
