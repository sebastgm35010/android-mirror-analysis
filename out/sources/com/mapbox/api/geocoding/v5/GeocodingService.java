package com.mapbox.api.geocoding.v5;

import com.google.android.gms.actions.SearchIntents;
import com.google.common.net.HttpHeaders;
import com.mapbox.api.geocoding.v5.models.GeocodingResponse;
import com.mapbox.maps.MapboxMap;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.umeng.analytics.pro.bc;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface GeocodingService {
    @GET("/geocoding/v5/{mode}/{query}.json")
    Call<List<GeocodingResponse>> getBatchCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("mode") String str2, @Path(SearchIntents.EXTRA_QUERY) String str3, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str4, @Query("country") String str5, @Query("proximity") String str6, @Query("types") String str7, @Query("autocomplete") Boolean bool, @Query("bbox") String str8, @Query(MapboxMap.QFE_LIMIT) String str9, @Query(bc.N) String str10, @Query("reverseMode") String str11, @Query("fuzzyMatch") Boolean bool2);

    @GET("/geocoding/v5/{mode}/{query}.json")
    Call<GeocodingResponse> getCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("mode") String str2, @Path(SearchIntents.EXTRA_QUERY) String str3, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str4, @Query("country") String str5, @Query("proximity") String str6, @Query("types") String str7, @Query("autocomplete") Boolean bool, @Query("bbox") String str8, @Query(MapboxMap.QFE_LIMIT) String str9, @Query(bc.N) String str10, @Query("reverseMode") String str11, @Query("fuzzyMatch") Boolean bool2, @Query("routing") Boolean bool3);
}
