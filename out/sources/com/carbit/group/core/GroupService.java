package com.carbit.group.core;

import androidx.exifinterface.media.ExifInterface;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.OkResponse;
import com.carbit.group.bean.http.GetUserSettingRequest;
import com.carbit.group.bean.http.GroupCreateRequest;
import com.carbit.group.bean.http.GroupCreateResponse;
import com.carbit.group.bean.http.GroupInfoResponse;
import com.carbit.group.bean.http.GroupIntoRequest;
import com.carbit.group.bean.http.GroupIntoResponse;
import com.carbit.group.bean.http.GroupJoinRequest;
import com.carbit.group.bean.http.GroupJoinResponse;
import com.carbit.group.bean.http.GroupLeaveResponse;
import com.carbit.group.bean.http.GroupListResponse;
import com.carbit.group.bean.http.GroupSetDestinationRequest;
import com.carbit.group.bean.http.GroupSetDestinationResponse;
import com.carbit.group.bean.http.GroupSetNameRequest;
import com.carbit.group.bean.http.GroupSetNameResponse;
import com.carbit.group.bean.http.GroupSetParamsRequest;
import com.carbit.group.bean.http.GroupSetParamsResponse;
import com.carbit.group.bean.http.GroupSetPasswordRequest;
import com.carbit.group.bean.http.GroupSetPasswordResponse;
import com.carbit.group.bean.http.GroupWsInfoResponse;
import com.carbit.group.bean.http.LocationSharingRequest;
import com.carbit.group.bean.http.LocationSharingResponse;
import com.carbit.group.bean.http.LoginRequest;
import com.carbit.group.bean.http.LoginResponse;
import com.carbit.group.bean.http.LogoutResponse;
import com.carbit.group.bean.http.SetUserSettingRequest;
import com.carbit.group.bean.http.UserListResponse;
import com.carbit.group.bean.http.UserSettingResponse;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 62\u00020\u0001:\u000267J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'J$\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H'J$\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u00032\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H'J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00040\u0003H'J$\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H'J\u001e\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u0018H'J.\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0007H'J\u001e\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u0018H'J\u0014\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00040\u0003H'J.\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\"0\u0007H'J.\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020%0\u0007H'J.\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020(0\u0007H'J.\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020+0\u0007H'J.\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020.0\u0007H'J\u001e\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u0018H'J\u001e\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u00040\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u0018H'J$\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00040\u00032\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002050\u0007H'¨\u00068"}, d2 = {"Lcom/carbit/group/core/GroupService;", "", "changeLocationSharing", "Lretrofit2/Call;", "Lcom/carbit/group/bean/OkResponse;", "Lcom/carbit/group/bean/http/LocationSharingResponse;", "request", "Lcom/carbit/group/core/GroupService$Context;", "Lcom/carbit/group/bean/http/LocationSharingRequest;", "getUserSetting", "Lcom/carbit/group/bean/GroupUser;", "Lcom/carbit/group/bean/http/GetUserSettingRequest;", HttpConstants.LOGIN, "Lcom/carbit/group/bean/http/LoginResponse;", "context", "Lcom/carbit/group/bean/http/LoginRequest;", "logout", "Lcom/carbit/group/bean/http/LogoutResponse;", "roomCreate", "Lcom/carbit/group/bean/http/GroupCreateResponse;", "Lcom/carbit/group/bean/http/GroupCreateRequest;", "roomInfo", "Lcom/carbit/group/bean/http/GroupInfoResponse;", "id", "", "roomJoin", "Lcom/carbit/group/bean/http/GroupJoinResponse;", "Lcom/carbit/group/bean/http/GroupJoinRequest;", "roomLeave", "Lcom/carbit/group/bean/http/GroupLeaveResponse;", "roomList", "Lcom/carbit/group/bean/http/GroupListResponse;", "roomParams", "Lcom/carbit/group/bean/http/GroupSetParamsResponse;", "Lcom/carbit/group/bean/http/GroupSetParamsRequest;", "roomPrepare", "Lcom/carbit/group/bean/http/GroupIntoResponse;", "Lcom/carbit/group/bean/http/GroupIntoRequest;", "roomSetDestination", "Lcom/carbit/group/bean/http/GroupSetDestinationResponse;", "Lcom/carbit/group/bean/http/GroupSetDestinationRequest;", "roomSetName", "Lcom/carbit/group/bean/http/GroupSetNameResponse;", "Lcom/carbit/group/bean/http/GroupSetNameRequest;", "roomSetPassword", "Lcom/carbit/group/bean/http/GroupSetPasswordResponse;", "Lcom/carbit/group/bean/http/GroupSetPasswordRequest;", "roomUserList", "Lcom/carbit/group/bean/http/UserListResponse;", "roomWsInfoPrepare", "Lcom/carbit/group/bean/http/GroupWsInfoResponse;", "setUserSetting", "Lcom/carbit/group/bean/http/UserSettingResponse;", "Lcom/carbit/group/bean/http/SetUserSettingRequest;", "Companion", "Context", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface GroupService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String version = "v1.0";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/carbit/group/core/GroupService$Companion;", "", "()V", WiseOpenHianalyticsData.UNION_VERSION, "", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String version = "v1.0";

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0004R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/carbit/group/core/GroupService$Context;", ExifInterface.GPS_DIRECTION_TRUE, "", "context", "(Ljava/lang/Object;)V", "getContext", "()Ljava/lang/Object;", "Ljava/lang/Object;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Context<T> {

        @Nullable
        private final T context;

        public Context(@Nullable T t6) {
            this.context = t6;
        }

        @Nullable
        public final T getContext() {
            return this.context;
        }
    }

    @POST("/v1.0/user/changeLocationSharing.json")
    @NotNull
    Call<OkResponse<LocationSharingResponse>> changeLocationSharing(@Body @NotNull Context<LocationSharingRequest> request);

    @POST("/v1.0/user/getUserSetting.json")
    @NotNull
    Call<OkResponse<GroupUser>> getUserSetting(@Body @NotNull Context<GetUserSettingRequest> request);

    @POST("/v1.0/user/login.json")
    @NotNull
    Call<OkResponse<LoginResponse>> login(@Body @NotNull Context<LoginRequest> context);

    @POST("/v1.0/user/logOut.json")
    @NotNull
    Call<OkResponse<LogoutResponse>> logout();

    @POST("/v1.0/room/create.json")
    @NotNull
    Call<OkResponse<GroupCreateResponse>> roomCreate(@Body @NotNull Context<GroupCreateRequest> request);

    @POST("/v1.0/room/info/{id}.json")
    @NotNull
    Call<OkResponse<GroupInfoResponse>> roomInfo(@Path("id") long id);

    @POST("/v1.0/room/join/{id}.json")
    @NotNull
    Call<OkResponse<GroupJoinResponse>> roomJoin(@Path("id") long id, @Body @NotNull Context<GroupJoinRequest> request);

    @POST("/v1.0/room/leave/{id}.json")
    @NotNull
    Call<OkResponse<GroupLeaveResponse>> roomLeave(@Path("id") long id);

    @POST("/v1.0/room/list.json")
    @NotNull
    Call<OkResponse<GroupListResponse>> roomList();

    @POST("/v1.0/roomInfo/setParams/{id}.json")
    @NotNull
    Call<OkResponse<GroupSetParamsResponse>> roomParams(@Path("id") long id, @Body @NotNull Context<GroupSetParamsRequest> request);

    @POST("/v1.0/room/prepareRoom/{id}.json")
    @NotNull
    Call<OkResponse<GroupIntoResponse>> roomPrepare(@Path("id") long id, @Body @NotNull Context<GroupIntoRequest> request);

    @POST("/v1.0/roomInfo/setDestination/{id}.json")
    @NotNull
    Call<OkResponse<GroupSetDestinationResponse>> roomSetDestination(@Path("id") long id, @Body @NotNull Context<GroupSetDestinationRequest> request);

    @POST("/v1.0/roomInfo/setName/{id}.json")
    @NotNull
    Call<OkResponse<GroupSetNameResponse>> roomSetName(@Path("id") long id, @Body @NotNull Context<GroupSetNameRequest> request);

    @POST("/v1.0/roomInfo/setPassWord/{id}.json")
    @NotNull
    Call<OkResponse<GroupSetPasswordResponse>> roomSetPassword(@Path("id") long id, @Body @NotNull Context<GroupSetPasswordRequest> request);

    @POST("/v1.0/room/userList/{id}.json")
    @NotNull
    Call<OkResponse<UserListResponse>> roomUserList(@Path("id") long id);

    @POST("/v1.0/room/prepareRoomWsInfo/{id}.json")
    @NotNull
    Call<OkResponse<GroupWsInfoResponse>> roomWsInfoPrepare(@Path("id") long id);

    @POST("/v1.0/user/setUserSetting.json")
    @NotNull
    Call<OkResponse<UserSettingResponse>> setUserSetting(@Body @NotNull Context<SetUserSettingRequest> request);
}
