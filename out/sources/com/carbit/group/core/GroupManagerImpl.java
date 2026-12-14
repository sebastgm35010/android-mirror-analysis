package com.carbit.group.core;

import android.annotation.SuppressLint;
import android.location.Location;
import androidx.core.util.Preconditions;
import com.carbit.group.GroupOption;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.GroupDestination;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.WsConnParams;
import com.carbit.group.bean.http.GroupCreateRequest;
import com.carbit.group.bean.http.GroupCreateResponse;
import com.carbit.group.bean.http.GroupInfoResponse;
import com.carbit.group.bean.http.GroupIntoRequest;
import com.carbit.group.bean.http.GroupIntoResponse;
import com.carbit.group.bean.http.GroupJoinRequest;
import com.carbit.group.bean.http.GroupJoinResponse;
import com.carbit.group.bean.http.GroupLeaveResponse;
import com.carbit.group.bean.http.GroupListResponse;
import com.carbit.group.bean.http.GroupSetDestinationResponse;
import com.carbit.group.bean.http.GroupSetNameResponse;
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
import com.carbit.group.bean.socket.GroupConnectResponse;
import com.carbit.group.bean.socket.OnlineMembersResponse;
import com.carbit.group.bean.socket.ReportLocationResponse;
import com.carbit.group.callback.GlobalErrorCallback;
import com.carbit.group.callback.ListenCallback;
import com.carbit.group.callback.ResponseCallback;
import com.carbit.group.core.socket.WebSocket;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0002\b\u0016J\u001c\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012J\u001e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012H\u0016J$\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020!0\u0012J\u0006\u0010\"\u001a\u00020\u000eJ\u0006\u0010#\u001a\u00020$J\u001e\u0010%\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020&2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012H\u0016J\u0016\u0010'\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020(0\u0012H\u0016J\u0006\u0010)\u001a\u00020\u000eJ\u001e\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020,2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u0012J\u001e\u0010.\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020/2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002000\u0012H\u0016J\u001e\u00101\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002020\u0012H\u0016J&\u00103\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u0002042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002050\u0012H\u0016J\u001e\u00106\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002070\u0012H\u0016J\u0016\u00108\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002090\u0012H\u0016J&\u0010:\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010;\u001a\u00020<2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020=0\u0012H\u0016J&\u0010>\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020?2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020@0\u0012H\u0016J(\u0010A\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010B\u001a\u0004\u0018\u00010C2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020D0\u0012H\u0016J&\u0010E\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010F\u001a\u00020<2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020G0\u0012H\u0016J&\u0010H\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020I2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020J0\u0012H\u0016J\u001e\u0010K\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020L0\u0012H\u0016J\u001e\u0010M\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020N0\u0012H\u0016J\u0012\u0010O\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010P\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010QJ\u0012\u0010R\u001a\u00020\u000e2\b\u0010S\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010T\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010U\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020V2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020W0\u0012H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/carbit/group/core/GroupManagerImpl;", "Lcom/carbit/group/core/BaseHttp;", "()V", "mGlobalErrorCallback", "Lcom/carbit/group/callback/GlobalErrorCallback;", "mHttp", "mInnerGlobalErrorCallback", "mMemoryCache", "Lcom/carbit/group/core/MemoryCache;", "mWebSocket", "Lcom/carbit/group/core/socket/WebSocket;", "option", "Lcom/carbit/group/GroupOption;", "changeLocationSharing", "", "request", "Lcom/carbit/group/bean/http/LocationSharingRequest;", "callback", "Lcom/carbit/group/callback/ResponseCallback;", "Lcom/carbit/group/bean/http/LocationSharingResponse;", "getLoginResponse", "Lcom/carbit/group/bean/http/LoginResponse;", "getLoginResponse$module_group_sdk_release", "getOnlineMembers", "id", "", "Lcom/carbit/group/bean/socket/OnlineMembersResponse;", "getUserSetting", "Lcom/carbit/group/bean/GroupUser;", "groupConnect", "groupId", "wsConnParams", "Lcom/carbit/group/bean/WsConnParams;", "Lcom/carbit/group/bean/socket/GroupConnectResponse;", "groupDisconnect", "isGroupConnected", "", HttpConstants.LOGIN, "Lcom/carbit/group/bean/http/LoginRequest;", "logout", "Lcom/carbit/group/bean/http/LogoutResponse;", "release", "reportLocation", EasyDriveProp.LOC, "Landroid/location/Location;", "Lcom/carbit/group/bean/socket/ReportLocationResponse;", "roomCreate", "Lcom/carbit/group/bean/http/GroupCreateRequest;", "Lcom/carbit/group/bean/http/GroupCreateResponse;", "roomInfo", "Lcom/carbit/group/bean/http/GroupInfoResponse;", "roomJoin", "Lcom/carbit/group/bean/http/GroupJoinRequest;", "Lcom/carbit/group/bean/http/GroupJoinResponse;", "roomLeave", "Lcom/carbit/group/bean/http/GroupLeaveResponse;", "roomList", "Lcom/carbit/group/bean/http/GroupListResponse;", "roomParams", "params", "", "Lcom/carbit/group/bean/http/GroupSetParamsResponse;", "roomPrepare", "Lcom/carbit/group/bean/http/GroupIntoRequest;", "Lcom/carbit/group/bean/http/GroupIntoResponse;", "roomSetDestination", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "Lcom/carbit/group/bean/GroupDestination;", "Lcom/carbit/group/bean/http/GroupSetDestinationResponse;", "roomSetName", "name", "Lcom/carbit/group/bean/http/GroupSetNameResponse;", "roomSetPassword", "Lcom/carbit/group/bean/http/GroupSetPasswordRequest;", "Lcom/carbit/group/bean/http/GroupSetPasswordResponse;", "roomUserList", "Lcom/carbit/group/bean/http/UserListResponse;", "roomWsInfoPrepare", "Lcom/carbit/group/bean/http/GroupWsInfoResponse;", "setGlobalErrorCallback", "setListenCallback", "Lcom/carbit/group/callback/ListenCallback;", "setLoginResponse", "response", "setOption", "setUserSetting", "Lcom/carbit/group/bean/http/SetUserSettingRequest;", "Lcom/carbit/group/bean/http/UserSettingResponse;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"RestrictedApi"})
public final class GroupManagerImpl implements BaseHttp {

    @Nullable
    private GlobalErrorCallback mGlobalErrorCallback;

    @NotNull
    private final BaseHttp mHttp;

    @NotNull
    private final WebSocket mWebSocket;
    private GroupOption option;

    @NotNull
    private final MemoryCache mMemoryCache = new MemoryCache();

    @NotNull
    private final GlobalErrorCallback mInnerGlobalErrorCallback = new GlobalErrorCallback() { // from class: com.carbit.group.core.GroupManagerImpl$mInnerGlobalErrorCallback$1
        @Override // com.carbit.group.callback.GlobalErrorCallback
        public void onGlobalError(@NotNull ErrorResponse error) {
            Intrinsics.j(error, "error");
            if (error.getCode() == 1015) {
                this.this$0.mMemoryCache.setLoginResponse(null);
                this.this$0.mHttp.setLoginResponse(null);
            }
            GlobalErrorCallback globalErrorCallback = this.this$0.mGlobalErrorCallback;
            if (globalErrorCallback == null) {
                return;
            }
            globalErrorCallback._onGlobalError$module_group_sdk_release(error);
        }
    };

    public GroupManagerImpl() {
        BaseHttp urlConnectHttp;
        try {
            urlConnectHttp = new RetrofitHttp();
        } catch (Exception unused) {
            urlConnectHttp = new UrlConnectHttp();
        }
        this.mHttp = urlConnectHttp;
        this.mWebSocket = new WebSocket(this.mMemoryCache);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void changeLocationSharing(@NotNull LocationSharingRequest request, @NotNull ResponseCallback<LocationSharingResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        Preconditions.checkNotNull(request);
        this.mHttp.changeLocationSharing(request, callback);
    }

    @Nullable
    public final LoginResponse getLoginResponse$module_group_sdk_release() {
        return this.mMemoryCache.getLoginResponse();
    }

    public final void getOnlineMembers(long id, @NotNull ResponseCallback<OnlineMembersResponse> callback) {
        Intrinsics.j(callback, "callback");
        this.mWebSocket.getOnlineMembers(id, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void getUserSetting(long id, @NotNull ResponseCallback<GroupUser> callback) {
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        this.mHttp.getUserSetting(id, callback);
    }

    public final void groupConnect(long groupId, @NotNull WsConnParams wsConnParams, @NotNull ResponseCallback<GroupConnectResponse> callback) {
        Intrinsics.j(wsConnParams, "wsConnParams");
        Intrinsics.j(callback, "callback");
        Preconditions.checkNotNull(wsConnParams);
        Preconditions.checkNotNull(callback);
        this.mWebSocket.groupConnect(groupId, wsConnParams, callback);
    }

    public final void groupDisconnect() {
        this.mWebSocket.groupDisconnect();
    }

    public final boolean isGroupConnected() {
        return this.mWebSocket.isConnected();
    }

    @Override // com.carbit.group.core.BaseHttp
    public void login(@NotNull LoginRequest request, @NotNull ResponseCallback<LoginResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        Preconditions.checkNotNull(request);
        this.mHttp.login(request, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void logout(@NotNull final ResponseCallback<LogoutResponse> callback) {
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        this.mHttp.logout(new ResponseCallback<LogoutResponse>() { // from class: com.carbit.group.core.GroupManagerImpl.logout.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                callback._onFailure$module_group_sdk_release(error);
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable LogoutResponse response) {
                GroupManagerImpl.this.setLoginResponse(null);
                callback._onResponse$module_group_sdk_release(response);
            }
        });
    }

    public final void release() {
        this.mWebSocket.release();
    }

    public final void reportLocation(@NotNull Location location, @Nullable ResponseCallback<ReportLocationResponse> callback) {
        Intrinsics.j(location, "location");
        this.mWebSocket.reportLocation(location, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomCreate(@NotNull GroupCreateRequest request, @NotNull ResponseCallback<GroupCreateResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        Preconditions.checkNotNull(request);
        this.mHttp.roomCreate(request, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomInfo(long id, @NotNull ResponseCallback<GroupInfoResponse> callback) {
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        this.mHttp.roomInfo(id, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomJoin(long id, @NotNull GroupJoinRequest request, @NotNull ResponseCallback<GroupJoinResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        Preconditions.checkNotNull(request);
        this.mHttp.roomJoin(id, request, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomLeave(long id, @NotNull ResponseCallback<GroupLeaveResponse> callback) {
        Intrinsics.j(callback, "callback");
        this.mHttp.roomLeave(id, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomList(@NotNull ResponseCallback<GroupListResponse> callback) {
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        this.mHttp.roomList(callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomParams(long id, @NotNull String params, @NotNull ResponseCallback<GroupSetParamsResponse> callback) {
        Intrinsics.j(params, "params");
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        this.mHttp.roomParams(id, params, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomPrepare(long id, @NotNull GroupIntoRequest request, @NotNull ResponseCallback<GroupIntoResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        Preconditions.checkNotNull(request);
        this.mHttp.roomPrepare(id, request, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomSetDestination(long id, @Nullable GroupDestination destination, @NotNull ResponseCallback<GroupSetDestinationResponse> callback) {
        Intrinsics.j(callback, "callback");
        this.mHttp.roomSetDestination(id, destination, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomSetName(long id, @NotNull String name, @NotNull ResponseCallback<GroupSetNameResponse> callback) {
        Intrinsics.j(name, "name");
        Intrinsics.j(callback, "callback");
        this.mHttp.roomSetName(id, name, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomSetPassword(long id, @NotNull GroupSetPasswordRequest request, @NotNull ResponseCallback<GroupSetPasswordResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        Preconditions.checkNotNull(request);
        this.mHttp.roomSetPassword(id, request, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomUserList(long id, @NotNull ResponseCallback<UserListResponse> callback) {
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        this.mHttp.roomUserList(id, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomWsInfoPrepare(long id, @NotNull ResponseCallback<GroupWsInfoResponse> callback) {
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        this.mHttp.roomWsInfoPrepare(id, callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setGlobalErrorCallback(@Nullable GlobalErrorCallback callback) {
        this.mGlobalErrorCallback = callback;
    }

    public final void setListenCallback(@Nullable ListenCallback callback) {
        this.mWebSocket.setListenCallback(callback);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setLoginResponse(@Nullable LoginResponse response) {
        this.mMemoryCache.setLoginResponse(response);
        this.mHttp.setLoginResponse(response);
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setOption(@NotNull GroupOption option) {
        Intrinsics.j(option, "option");
        Preconditions.checkNotNull(option);
        this.option = option;
        this.mMemoryCache.setApplication(option.getApplication());
        this.mHttp.setOption(option);
        this.mWebSocket.setOption(option);
        this.mHttp.setGlobalErrorCallback(this.mInnerGlobalErrorCallback);
        this.mHttp.setLoginResponse(this.mMemoryCache.getLoginResponse());
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setUserSetting(@NotNull SetUserSettingRequest request, @NotNull ResponseCallback<UserSettingResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Preconditions.checkNotNull(groupOption);
        Preconditions.checkNotNull(request);
        if (request.getRoomId() == 0 && this.mWebSocket.isConnected()) {
            request.setRoomId(this.mWebSocket.getRoomId());
        }
        this.mHttp.setUserSetting(request, callback);
    }
}
