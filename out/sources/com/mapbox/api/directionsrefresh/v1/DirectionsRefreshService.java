package com.mapbox.api.directionsrefresh.v1;

import com.google.common.net.HttpHeaders;
import com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshResponse;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface DirectionsRefreshService {
    @GET("directions-refresh/v1/mapbox/driving-traffic/{request_id}/{route_index}/{leg_index}")
    Call<DirectionsRefreshResponse> getCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("request_id") String str2, @Path("route_index") int i7, @Path("leg_index") int i8, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str3);
}
