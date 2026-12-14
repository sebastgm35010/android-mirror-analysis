package com.mapbox.api.speech.v1;

import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.umeng.analytics.pro.bc;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface SpeechService {
    @GET("/voice/v1/speak/{text}")
    Call<ResponseBody> getCall(@Path("text") String str, @Query("textType") String str2, @Query(bc.N) String str3, @Query("outputFormat") String str4, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str5);
}
