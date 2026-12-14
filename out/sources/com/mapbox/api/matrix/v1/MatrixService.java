package com.mapbox.api.matrix.v1;

import com.google.android.gms.common.Scopes;
import com.google.common.net.HttpHeaders;
import com.mapbox.api.matrix.v1.models.MatrixResponse;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface MatrixService {
    @GET("directions-matrix/v1/{user}/{profile}/{coordinates}")
    Call<MatrixResponse> getCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("user") String str2, @Path(Scopes.PROFILE) String str3, @Path("coordinates") String str4, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str5, @Query("annotations") String str6, @Query("approaches") String str7, @Query("destinations") String str8, @Query("sources") String str9);
}
