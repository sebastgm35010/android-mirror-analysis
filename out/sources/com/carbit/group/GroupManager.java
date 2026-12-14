package com.carbit.group;

import android.annotation.SuppressLint;
import android.location.Location;
import com.carbit.group.bean.GroupDestination;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.WsConnParams;
import com.carbit.group.bean.http.GroupCreateRequest;
import com.carbit.group.bean.http.GroupCreateResponse;
import com.carbit.group.bean.http.GroupInfoResponse;
import com.carbit.group.bean.http.GroupJoinRequest;
import com.carbit.group.bean.http.GroupJoinResponse;
import com.carbit.group.bean.http.GroupSetDestinationResponse;
import com.carbit.group.bean.http.GroupSetNameResponse;
import com.carbit.group.bean.http.GroupSetParamsResponse;
import com.carbit.group.bean.http.GroupSetPasswordRequest;
import com.carbit.group.bean.http.GroupSetPasswordResponse;
import com.carbit.group.bean.http.LoginRequest;
import com.carbit.group.bean.http.LoginResponse;
import com.carbit.group.bean.http.LogoutResponse;
import com.carbit.group.bean.http.SetUserSettingRequest;
import com.carbit.group.bean.http.UserSettingResponse;
import com.carbit.group.bean.socket.GroupConnectResponse;
import com.carbit.group.bean.socket.OnlineMembersResponse;
import com.carbit.group.bean.socket.ReportLocationResponse;
import com.carbit.group.callback.GlobalErrorCallback;
import com.carbit.group.callback.ListenCallback;
import com.carbit.group.callback.LogCallback;
import com.carbit.group.callback.ResponseCallback;
import com.carbit.group.core.GroupManagerImpl;
import com.carbit.group.core.LogUtil;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0014\u0010\u000f\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\rJ$\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00150\rJ\u001c\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00190\rJ\u001c\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001b0\rJ\u0006\u0010\u001c\u001a\u00020\tJ&\u0010\u001d\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001b0\rJ\u001c\u0010 \u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020!0\rJ&\u0010\"\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010$2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020%0\rJ$\u0010&\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020$2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020(0\rJ$\u0010)\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020$2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020+0\rJ$\u0010,\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020-2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020.0\rJ\u0006\u0010/\u001a\u000200J\u001c\u00101\u001a\u00020\t2\u0006\u0010\u0017\u001a\u0002022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rJ\u0014\u00103\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002040\rJ\u0006\u00105\u001a\u00020\tJ\u000e\u00106\u001a\u00020\t2\u0006\u00107\u001a\u000208J\u001e\u00106\u001a\u00020\t2\u0006\u00107\u001a\u0002082\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\rJ\u0010\u0010:\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010;J\u0010\u0010<\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010=J\u0010\u0010>\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010?J\u000e\u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u000200J\u0010\u0010B\u001a\u00020\t2\b\u0010C\u001a\u0004\u0018\u00010\u0007J\u000e\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020FJ\u001c\u0010G\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020H2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020I0\rR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/carbit/group/GroupManager;", "", "()V", "mImpl", "Lcom/carbit/group/core/GroupManagerImpl;", "getImpl", "getLoginResponse", "Lcom/carbit/group/bean/http/LoginResponse;", "getOnlineMembers", "", "id", "", "callback", "Lcom/carbit/group/callback/ResponseCallback;", "Lcom/carbit/group/bean/socket/OnlineMembersResponse;", "getUserSetting", "Lcom/carbit/group/bean/GroupUser;", "groupConnect", "groupId", "wsConnParams", "Lcom/carbit/group/bean/WsConnParams;", "Lcom/carbit/group/bean/socket/GroupConnectResponse;", "groupCreate", "request", "Lcom/carbit/group/bean/http/GroupCreateRequest;", "Lcom/carbit/group/bean/http/GroupCreateResponse;", "groupDeleteDestination", "Lcom/carbit/group/bean/http/GroupSetDestinationResponse;", "groupDisconnect", "groupEditDestination", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "Lcom/carbit/group/bean/GroupDestination;", "groupInfo", "Lcom/carbit/group/bean/http/GroupInfoResponse;", "groupJoin", "joinPasswd", "", "Lcom/carbit/group/bean/http/GroupJoinResponse;", "groupParams", "params", "Lcom/carbit/group/bean/http/GroupSetParamsResponse;", "groupSetName", "name", "Lcom/carbit/group/bean/http/GroupSetNameResponse;", "groupSetPassword", "Lcom/carbit/group/bean/http/GroupSetPasswordRequest;", "Lcom/carbit/group/bean/http/GroupSetPasswordResponse;", "isGroupConnected", "", HttpConstants.LOGIN, "Lcom/carbit/group/bean/http/LoginRequest;", "logout", "Lcom/carbit/group/bean/http/LogoutResponse;", "release", "reportLocation", EasyDriveProp.LOC, "Landroid/location/Location;", "Lcom/carbit/group/bean/socket/ReportLocationResponse;", "setGlobalErrorCallback", "Lcom/carbit/group/callback/GlobalErrorCallback;", "setListenCallback", "Lcom/carbit/group/callback/ListenCallback;", "setLogCallback", "Lcom/carbit/group/callback/LogCallback;", "setLogPrint", "print", "setLoginResponse", "response", "setOption", "option", "Lcom/carbit/group/GroupOption;", "setUserSetting", "Lcom/carbit/group/bean/http/SetUserSettingRequest;", "Lcom/carbit/group/bean/http/UserSettingResponse;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupManager {

    @NotNull
    public static final GroupManager INSTANCE = new GroupManager();

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static GroupManagerImpl mImpl;

    private GroupManager() {
    }

    private final GroupManagerImpl getImpl() {
        if (mImpl == null) {
            synchronized (GroupManagerImpl.class) {
                try {
                    if (mImpl == null) {
                        mImpl = new GroupManagerImpl();
                    }
                    Unit unit = Unit.f48771a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        GroupManagerImpl groupManagerImpl = mImpl;
        Intrinsics.g(groupManagerImpl);
        return groupManagerImpl;
    }

    @Nullable
    public final LoginResponse getLoginResponse() {
        return getImpl().getLoginResponse$module_group_sdk_release();
    }

    public final void getOnlineMembers(long id, @NotNull ResponseCallback<OnlineMembersResponse> callback) {
        Intrinsics.j(callback, "callback");
        getImpl().getOnlineMembers(id, callback);
    }

    public final void getUserSetting(@NotNull ResponseCallback<GroupUser> callback) {
        Intrinsics.j(callback, "callback");
        getImpl().getUserSetting(0L, callback);
    }

    public final void groupConnect(long groupId, @NotNull WsConnParams wsConnParams, @NotNull ResponseCallback<GroupConnectResponse> callback) {
        Intrinsics.j(wsConnParams, "wsConnParams");
        Intrinsics.j(callback, "callback");
        getImpl().groupConnect(groupId, wsConnParams, callback);
    }

    public final void groupCreate(@NotNull GroupCreateRequest request, @NotNull ResponseCallback<GroupCreateResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        getImpl().roomCreate(request, callback);
    }

    public final void groupDeleteDestination(long id, @NotNull ResponseCallback<GroupSetDestinationResponse> callback) {
        Intrinsics.j(callback, "callback");
        getImpl().roomSetDestination(id, null, callback);
    }

    public final void groupDisconnect() {
        getImpl().groupDisconnect();
    }

    public final void groupEditDestination(long id, @Nullable GroupDestination destination, @NotNull ResponseCallback<GroupSetDestinationResponse> callback) {
        Intrinsics.j(callback, "callback");
        getImpl().roomSetDestination(id, destination, callback);
    }

    public final void groupInfo(long id, @NotNull ResponseCallback<GroupInfoResponse> callback) {
        Intrinsics.j(callback, "callback");
        getImpl().roomInfo(id, callback);
    }

    public final void groupJoin(long id, @Nullable String joinPasswd, @NotNull ResponseCallback<GroupJoinResponse> callback) {
        Intrinsics.j(callback, "callback");
        getImpl().roomJoin(id, new GroupJoinRequest(joinPasswd), callback);
    }

    public final void groupParams(long id, @NotNull String params, @NotNull ResponseCallback<GroupSetParamsResponse> callback) {
        Intrinsics.j(params, "params");
        Intrinsics.j(callback, "callback");
        getImpl().roomParams(id, params, callback);
    }

    public final void groupSetName(long id, @NotNull String name, @NotNull ResponseCallback<GroupSetNameResponse> callback) {
        Intrinsics.j(name, "name");
        Intrinsics.j(callback, "callback");
        getImpl().roomSetName(id, name, callback);
    }

    public final void groupSetPassword(long id, @NotNull GroupSetPasswordRequest request, @NotNull ResponseCallback<GroupSetPasswordResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        getImpl().roomSetPassword(id, request, callback);
    }

    public final boolean isGroupConnected() {
        return getImpl().isGroupConnected();
    }

    public final void login(@NotNull LoginRequest request, @NotNull ResponseCallback<LoginResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        getImpl().login(request, callback);
    }

    public final void logout(@NotNull ResponseCallback<LogoutResponse> callback) {
        Intrinsics.j(callback, "callback");
        getImpl().logout(callback);
    }

    public final void release() {
        GroupManagerImpl groupManagerImpl = mImpl;
        if (groupManagerImpl != null) {
            Intrinsics.g(groupManagerImpl);
            groupManagerImpl.release();
            mImpl = null;
        }
    }

    public final void reportLocation(@NotNull Location location) {
        Intrinsics.j(location, "location");
        getImpl().reportLocation(location, null);
    }

    public final void setGlobalErrorCallback(@Nullable GlobalErrorCallback callback) {
        getImpl().setGlobalErrorCallback(callback);
    }

    public final void setListenCallback(@Nullable ListenCallback callback) {
        getImpl().setListenCallback(callback);
    }

    public final void setLogCallback(@Nullable LogCallback callback) {
        LogUtil.INSTANCE.setLogCallback(callback);
    }

    public final void setLogPrint(boolean print) {
        LogUtil.INSTANCE.setPrint(print);
    }

    public final void setLoginResponse(@Nullable LoginResponse response) {
        getImpl().setLoginResponse(response);
    }

    public final void setOption(@NotNull GroupOption option) {
        Intrinsics.j(option, "option");
        getImpl().setOption(option);
    }

    public final void setUserSetting(@NotNull SetUserSettingRequest request, @NotNull ResponseCallback<UserSettingResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        getImpl().setUserSetting(request, callback);
    }

    public final void reportLocation(@NotNull Location location, @Nullable ResponseCallback<ReportLocationResponse> callback) {
        Intrinsics.j(location, "location");
        getImpl().reportLocation(location, callback);
    }
}
