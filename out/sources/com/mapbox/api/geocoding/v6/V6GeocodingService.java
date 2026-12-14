package com.mapbox.api.geocoding.v6;

import com.google.common.net.HttpHeaders;
import com.mapbox.api.geocoding.v6.models.V6BatchResponse;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.api.geocoding.v6.models.V6Response;
import com.mapbox.maps.MapboxMap;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.umeng.analytics.pro.bc;
import net.easyconn.carman.common.stats.EasyDriveProp;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
interface V6GeocodingService {
    @POST("/search/geocode/v6/batch")
    Call<V6BatchResponse> batchGeocoding(@Header(HttpHeaders.USER_AGENT) String str, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str2, @Query("permanent") Boolean bool, @Body RequestBody requestBody);

    @GET("/search/geocode/v6/forward")
    Call<V6Response> forwardGeocoding(@Header(HttpHeaders.USER_AGENT) String str, @Query("q") String str2, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str3, @Query("permanent") Boolean bool, @Query("autocomplete") Boolean bool2, @Query("bbox") String str4, @Query("country") String str5, @Query(bc.N) String str6, @Query(MapboxMap.QFE_LIMIT) Integer num, @Query("proximity") String str7, @Query("types") String str8, @Query("worldview") String str9);

    @GET("/search/geocode/v6/reverse")
    Call<V6Response> reverseGeocoding(@Header(HttpHeaders.USER_AGENT) String str, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str2, @Query(EasyDriveProp.LIT) Double d7, @Query(EasyDriveProp.LAT) Double d8, @Query("permanent") Boolean bool, @Query("country") String str3, @Query(bc.N) String str4, @Query(MapboxMap.QFE_LIMIT) Integer num, @Query("types") String str5, @Query("worldview") String str6);

    @GET("/search/geocode/v6/forward")
    Call<V6Response> structureInputForwardGeocoding(@Header(HttpHeaders.USER_AGENT) String str, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str2, @Query("address_line1") String str3, @Query("address_number") String str4, @Query(V6FeatureType.STREET) String str5, @Query(V6FeatureType.BLOCK) String str6, @Query("place") String str7, @Query("region") String str8, @Query("postcode") String str9, @Query("locality") String str10, @Query("neighborhood") String str11, @Query("permanent") Boolean bool, @Query("autocomplete") Boolean bool2, @Query("bbox") String str12, @Query("country") String str13, @Query(bc.N) String str14, @Query(MapboxMap.QFE_LIMIT) Integer num, @Query("proximity") String str15, @Query("types") String str16, @Query("worldview") String str17);
}
