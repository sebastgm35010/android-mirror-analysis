package com.mapbox.api.isochrone;

import com.google.android.gms.common.Scopes;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface IsochroneService {
    @GET("/isochrone/v1/{user}/{profile}/{coordinates}")
    Call<FeatureCollection> getCall(@Path("user") String str, @Path(Scopes.PROFILE) String str2, @Path("coordinates") String str3, @Query("contours_minutes") String str4, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str5, @Query("contours_colors") String str6, @Query("polygons") Boolean bool, @Query("denoise") Float f7, @Query("generalize") Float f8);
}
