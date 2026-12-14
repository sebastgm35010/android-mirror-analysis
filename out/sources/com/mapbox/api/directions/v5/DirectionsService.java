package com.mapbox.api.directions.v5;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.Scopes;
import com.google.common.net.HttpHeaders;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.umeng.analytics.pro.bc;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
interface DirectionsService {
    @GET("directions/v5/{user}/{profile}/{coordinates}")
    Call<DirectionsResponse> getCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("user") String str2, @Path(Scopes.PROFILE) String str3, @Path("coordinates") String str4, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str5, @Query("alternatives") Boolean bool, @Query("geometries") String str6, @Query("overview") String str7, @Query("radiuses") String str8, @Query("steps") Boolean bool2, @Query("bearings") String str9, @Query("avoid_maneuver_radius") Double d7, @Query("layers") String str10, @Query("continue_straight") Boolean bool3, @Query("annotations") String str11, @Query(bc.N) String str12, @Query("roundabout_exits") Boolean bool4, @Query("voice_instructions") Boolean bool5, @Query("banner_instructions") Boolean bool6, @Query("voice_units") String str13, @Query("exclude") String str14, @Query("include") String str15, @Query("approaches") String str16, @Query(Constants.RouteResponse.KEY_WAYPOINTS) String str17, @Query("waypoint_names") String str18, @Query("waypoint_targets") String str19, @Query("enable_refresh") Boolean bool7, @Query("walking_speed") Double d8, @Query("walkway_bias") Double d9, @Query("alley_bias") Double d10, @Query("snapping_include_closures") String str20, @Query("snapping_include_static_closures") String str21, @Query("arrive_by") String str22, @Query("depart_at") String str23, @Query("max_height") Double d11, @Query("max_width") Double d12, @Query("max_weight") Double d13, @Query("compute_toll_cost") Boolean bool8, @Query("waypoints_per_route") Boolean bool9, @Query(TtmlNode.TAG_METADATA) Boolean bool10, @Query("payment_methods") String str24, @Query("suppress_voice_instruction_local_names") Boolean bool11);

    @FormUrlEncoded
    @POST("directions/v5/{user}/{profile}")
    Call<DirectionsResponse> postCall(@Header(HttpHeaders.USER_AGENT) String str, @Path("user") String str2, @Path(Scopes.PROFILE) String str3, @Field("coordinates") String str4, @Query(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM) String str5, @Field("alternatives") Boolean bool, @Field("geometries") String str6, @Field("overview") String str7, @Field("radiuses") String str8, @Field("steps") Boolean bool2, @Field("bearings") String str9, @Field("avoid_maneuver_radius") Double d7, @Field("layers") String str10, @Field("continue_straight") Boolean bool3, @Field("annotations") String str11, @Field(bc.N) String str12, @Field("roundabout_exits") Boolean bool4, @Field("voice_instructions") Boolean bool5, @Field("banner_instructions") Boolean bool6, @Field("voice_units") String str13, @Field("exclude") String str14, @Field("include") String str15, @Field("approaches") String str16, @Field(Constants.RouteResponse.KEY_WAYPOINTS) String str17, @Field("waypoint_names") String str18, @Field("waypoint_targets") String str19, @Field("enable_refresh") Boolean bool7, @Field("walking_speed") Double d8, @Field("walkway_bias") Double d9, @Field("alley_bias") Double d10, @Field("snapping_include_closures") String str20, @Field("snapping_include_static_closures") String str21, @Field("arrive_by") String str22, @Field("depart_at") String str23, @Field("max_height") Double d11, @Field("max_width") Double d12, @Field("max_weight") Double d13, @Field("compute_toll_cost") Boolean bool8, @Field("waypoints_per_route") Boolean bool9, @Field(TtmlNode.TAG_METADATA) Boolean bool10, @Field("payment_methods") String str24, @Field("suppress_voice_instruction_local_names") Boolean bool11);
}
