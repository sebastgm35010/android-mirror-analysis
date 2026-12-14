package com.mapbox.api.routetiles.v1;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
public interface RouteTilesService {
    @GET("route-tiles/v1/{coordinates}")
    Call<ResponseBody> getCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("coordinates") String str2, @Query(WiseOpenHianalyticsData.UNION_VERSION) String str3, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str4);
}
