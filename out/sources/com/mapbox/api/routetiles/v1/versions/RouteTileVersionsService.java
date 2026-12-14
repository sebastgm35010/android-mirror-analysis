package com.mapbox.api.routetiles.v1.versions;

import com.google.common.net.HttpHeaders;
import com.mapbox.api.routetiles.v1.versions.models.RouteTileVersionsResponse;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface RouteTileVersionsService {
    @GET("route-tiles/v1/versions?")
    Call<RouteTileVersionsResponse> getCall(@Header(HttpHeaders.USER_AGENT) String str, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str2);
}
