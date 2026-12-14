package com.mapbox.api.tilequery;

import com.google.android.gms.actions.SearchIntents;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.MapboxMap;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface TilequeryService {
    @GET("/v4/{tilesetIds}/tilequery/{query}.json")
    Call<List<FeatureCollection>> getBatchCall(@Path("tilesetIds") String str, @Path(SearchIntents.EXTRA_QUERY) String str2, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str3, @Query("radius") Integer num, @Query(MapboxMap.QFE_LIMIT) Integer num2, @Query("dedupe") Boolean bool, @Query("geometry") String str4, @Query("layers") String str5);

    @GET("/v4/{tilesetIds}/tilequery/{query}.json")
    Call<FeatureCollection> getCall(@Path("tilesetIds") String str, @Path(SearchIntents.EXTRA_QUERY) String str2, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str3, @Query("radius") Integer num, @Query(MapboxMap.QFE_LIMIT) Integer num2, @Query("dedupe") Boolean bool, @Query("geometry") String str4, @Query("layers") String str5);
}
