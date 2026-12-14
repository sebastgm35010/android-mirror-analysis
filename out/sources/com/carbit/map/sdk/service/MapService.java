package com.carbit.map.sdk.service;

import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponse;
import com.carbit.http.data.interceptor.CarbitInterceptor;
import com.carbit.map.sdk.entity.ExploreData;
import com.carbit.map.sdk.entity.ExploreRequest;
import com.carbit.map.sdk.entity.ExploreTrackData;
import com.carbit.map.sdk.entity.LoginData;
import com.carbit.map.sdk.entity.OfflineMapCheckUpdateRequest;
import com.carbit.map.sdk.entity.OfflineMapCheckUpdateResponse;
import com.carbit.map.sdk.entity.RateOrLikeRequest;
import com.carbit.map.sdk.entity.TrackRequest;
import com.carbit.map.sdk.entity.WayPointRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'J$\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H'J$\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H'J$\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H'J$\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H'J$\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H'J$\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H'J$\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H'J$\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H'¨\u0006\u0019"}, d2 = {"Lcom/carbit/map/sdk/service/MapService;", "", "checkUpdateOfflineMap", "Lretrofit2/Call;", "Lcom/carbit/http/data/ApiResponse;", "Lcom/carbit/map/sdk/entity/OfflineMapCheckUpdateResponse;", "data", "Lcom/carbit/http/data/ApiRequest;", "Lcom/carbit/map/sdk/entity/OfflineMapCheckUpdateRequest;", "getExplore", "Lcom/carbit/map/sdk/entity/ExploreData;", "Lcom/carbit/map/sdk/entity/ExploreRequest;", "getExplorePointInfo", "Lcom/carbit/map/sdk/entity/ExploreTrackData;", "Lcom/carbit/map/sdk/entity/WayPointRequest;", "getExploreTrackInfo", "Lcom/carbit/map/sdk/entity/TrackRequest;", "like", "Lcom/carbit/map/sdk/entity/RateOrLikeRequest;", HttpConstants.LOGIN, "Lcom/carbit/map/sdk/entity/LoginData;", "rate", "saveTrack", "saveWayPoint", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/carbit/map/sdk/service/MapService$Companion;", "", "()V", EasyDriveProp.VALUE, "", "mTrackBaseUrl", "getMTrackBaseUrl", "()Ljava/lang/String;", "setMTrackBaseUrl", "(Ljava/lang/String;)V", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static String mTrackBaseUrl = "http://smapboxapi.carbit.cn/";

        private Companion() {
        }

        @NotNull
        public final String getMTrackBaseUrl() {
            return mTrackBaseUrl;
        }

        public final void setMTrackBaseUrl(@NotNull String value) {
            Intrinsics.j(value, "value");
            CarbitInterceptor.trackBaseUrl = value;
            mTrackBaseUrl = value;
        }
    }

    @POST("/v1.0/check-for-update.json")
    @NotNull
    Call<ApiResponse<OfflineMapCheckUpdateResponse>> checkUpdateOfflineMap(@Body @NotNull ApiRequest<OfflineMapCheckUpdateRequest> data);

    @POST("/v1.0/user-track-and-way-point.json")
    @NotNull
    Call<ApiResponse<ExploreData>> getExplore(@Body @NotNull ApiRequest<ExploreRequest> data);

    @POST("/v1.0/user-track-and-way-point.json")
    @NotNull
    Call<ApiResponse<ExploreTrackData>> getExplorePointInfo(@Body @NotNull ApiRequest<WayPointRequest> data);

    @POST("/v1.0/user-track-and-way-point.json")
    @NotNull
    Call<ApiResponse<ExploreTrackData>> getExploreTrackInfo(@Body @NotNull ApiRequest<TrackRequest> data);

    @POST("/v1.0/user-track-and-way-point.json")
    @NotNull
    Call<ApiResponse<ExploreTrackData>> like(@Body @NotNull ApiRequest<RateOrLikeRequest> data);

    @POST("/v1.0/login.json")
    @NotNull
    Call<ApiResponse<LoginData>> login(@Body @NotNull ApiRequest<LoginData> data);

    @POST("/v1.0/user-track-and-way-point.json")
    @NotNull
    Call<ApiResponse<ExploreTrackData>> rate(@Body @NotNull ApiRequest<RateOrLikeRequest> data);

    @POST("/v1.0/user-track-and-way-point.json")
    @NotNull
    Call<ApiResponse<Object>> saveTrack(@Body @NotNull ApiRequest<TrackRequest> data);

    @POST("/v1.0/user-track-and-way-point.json")
    @NotNull
    Call<ApiResponse<Object>> saveWayPoint(@Body @NotNull ApiRequest<WayPointRequest> data);
}
