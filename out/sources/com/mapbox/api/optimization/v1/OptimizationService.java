package com.mapbox.api.optimization.v1;

import com.google.android.gms.common.Scopes;
import com.google.common.net.HttpHeaders;
import com.mapbox.api.optimization.v1.models.OptimizationResponse;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.umeng.analytics.pro.bc;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface OptimizationService {
    @GET("optimized-trips/v1/{user}/{profile}/{coordinates}")
    Call<OptimizationResponse> getCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("user") String str2, @Path(Scopes.PROFILE) String str3, @Path("coordinates") String str4, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str5, @Query("roundtrip") Boolean bool, @Query("radiuses") String str6, @Query("bearings") String str7, @Query("steps") Boolean bool2, @Query("overview") String str8, @Query("geometries") String str9, @Query("annotations") String str10, @Query(RouteLayerConstants.WAYPOINT_DESTINATION_VALUE) String str11, @Query("source") String str12, @Query(bc.N) String str13, @Query("distributions") String str14);
}
