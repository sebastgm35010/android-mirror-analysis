package com.carbit.group.core;

import android.annotation.SuppressLint;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.carbit.group.GroupOption;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.GroupDestination;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.OkResponse;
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
import com.carbit.group.callback.Error;
import com.carbit.group.callback.GlobalErrorCallback;
import com.carbit.group.callback.ResponseCallback;
import com.carbit.http.data.ApiService;
import com.carbit.http.data.ResponseTips;
import com.carbit.http.data.interceptor.GroupInterceptor;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 B2\u00020\u0001:\u0002ABB\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0003J\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00130\fH\u0016J\u001e\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00160\fH\u0016J\u0016\u0010\u0017\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0016J\u001e\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u001a2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001b0\fH\u0016J\u001e\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001d0\fH\u0016J&\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u001f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020 0\fH\u0016J\u001e\u0010!\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\"0\fH\u0016J\u0016\u0010#\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020$0\fH\u0016J&\u0010%\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010&\u001a\u00020'2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020(0\fH\u0016J&\u0010)\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020*2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020+0\fH\u0016J(\u0010,\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020/0\fH\u0016J&\u00100\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00101\u001a\u00020'2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002020\fH\u0016J&\u00103\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u0002042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002050\fH\u0016J\u001e\u00106\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002070\fH\u0016J\u001e\u00108\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002090\fH\u0016J\u0012\u0010:\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010;\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001e\u0010>\u001a\u00020\b2\u0006\u0010\t\u001a\u00020?2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020@0\fH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/carbit/group/core/RetrofitHttp;", "Lcom/carbit/group/core/BaseHttp;", "()V", "mGlobalErrorCallback", "Lcom/carbit/group/callback/GlobalErrorCallback;", "option", "Lcom/carbit/group/GroupOption;", "changeLocationSharing", "", "request", "Lcom/carbit/group/bean/http/LocationSharingRequest;", "callback", "Lcom/carbit/group/callback/ResponseCallback;", "Lcom/carbit/group/bean/http/LocationSharingResponse;", "createService", "Lcom/carbit/group/core/GroupService;", "getUserSetting", "id", "", "Lcom/carbit/group/bean/GroupUser;", HttpConstants.LOGIN, "Lcom/carbit/group/bean/http/LoginRequest;", "Lcom/carbit/group/bean/http/LoginResponse;", "logout", "Lcom/carbit/group/bean/http/LogoutResponse;", "roomCreate", "Lcom/carbit/group/bean/http/GroupCreateRequest;", "Lcom/carbit/group/bean/http/GroupCreateResponse;", "roomInfo", "Lcom/carbit/group/bean/http/GroupInfoResponse;", "roomJoin", "Lcom/carbit/group/bean/http/GroupJoinRequest;", "Lcom/carbit/group/bean/http/GroupJoinResponse;", "roomLeave", "Lcom/carbit/group/bean/http/GroupLeaveResponse;", "roomList", "Lcom/carbit/group/bean/http/GroupListResponse;", "roomParams", "params", "", "Lcom/carbit/group/bean/http/GroupSetParamsResponse;", "roomPrepare", "Lcom/carbit/group/bean/http/GroupIntoRequest;", "Lcom/carbit/group/bean/http/GroupIntoResponse;", "roomSetDestination", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "Lcom/carbit/group/bean/GroupDestination;", "Lcom/carbit/group/bean/http/GroupSetDestinationResponse;", "roomSetName", "name", "Lcom/carbit/group/bean/http/GroupSetNameResponse;", "roomSetPassword", "Lcom/carbit/group/bean/http/GroupSetPasswordRequest;", "Lcom/carbit/group/bean/http/GroupSetPasswordResponse;", "roomUserList", "Lcom/carbit/group/bean/http/UserListResponse;", "roomWsInfoPrepare", "Lcom/carbit/group/bean/http/GroupWsInfoResponse;", "setGlobalErrorCallback", "setLoginResponse", "response", "setOption", "setUserSetting", "Lcom/carbit/group/bean/http/SetUserSettingRequest;", "Lcom/carbit/group/bean/http/UserSettingResponse;", "CallbackInner", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RetrofitHttp implements BaseHttp {

    @NotNull
    private static final String TAG = "RetrofitHttp";

    @Nullable
    private GlobalErrorCallback mGlobalErrorCallback;
    private GroupOption option;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J0\u0010\r\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\n2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u000fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/carbit/group/core/RetrofitHttp$CallbackInner;", ExifInterface.GPS_DIRECTION_TRUE, "Lretrofit2/Callback;", "Lcom/carbit/group/bean/OkResponse;", "callback", "Lcom/carbit/group/callback/ResponseCallback;", "(Lcom/carbit/group/core/RetrofitHttp;Lcom/carbit/group/callback/ResponseCallback;)V", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Call;", bc.aO, "", "onResponse", "response", "Lretrofit2/Response;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class CallbackInner<T> implements Callback<OkResponse<T>> {

        @NotNull
        private final ResponseCallback<T> callback;
        final /* synthetic */ RetrofitHttp this$0;

        public CallbackInner(@NotNull RetrofitHttp this$0, ResponseCallback<T> callback) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(callback, "callback");
            this.this$0 = this$0;
            this.callback = callback;
        }

        @Override // retrofit2.Callback
        public void onFailure(@NotNull Call<OkResponse<T>> call, @NotNull Throwable t6) {
            Intrinsics.j(call, "call");
            Intrinsics.j(t6, "t");
            LogUtil.INSTANCE.stack(RetrofitHttp.TAG, t6);
            Function1<Throwable, Unit> showTips = ResponseTips.INSTANCE.getShowTips();
            if (showTips != null) {
                showTips.invoke(t6);
            }
            this.callback._onFailure$module_group_sdk_release(new ErrorResponse(Error.Code.ERROR_EXCEPTION, null));
        }

        @Override // retrofit2.Callback
        public void onResponse(@NotNull Call<OkResponse<T>> call, @NotNull Response<OkResponse<T>> response) {
            Intrinsics.j(call, "call");
            Intrinsics.j(response, "response");
            OkResponse<T> okResponseBody = response.body();
            if (okResponseBody == null) {
                okhttp3.Response responseRaw = response.raw();
                this.callback._onFailure$module_group_sdk_release(new ErrorResponse(responseRaw.code(), responseRaw.message()));
                return;
            }
            if (okResponseBody.success()) {
                this.callback._onResponse$module_group_sdk_release(okResponseBody.getContext());
                return;
            }
            int code = okResponseBody.getCode();
            GroupOption groupOption = this.this$0.option;
            if (groupOption == null) {
                Intrinsics.B("option");
                groupOption = null;
            }
            String message = Error.getMessage(groupOption.getApplication(), code);
            if (message == null) {
                message = okResponseBody.getMessage();
            }
            ErrorResponse errorResponse = new ErrorResponse(code, message);
            this.callback._onFailure$module_group_sdk_release(errorResponse);
            if (!GlobalErrorCallback.INSTANCE.getGLOBAL_ERROR_CODE_LIST().contains(Integer.valueOf(code)) || this.this$0.mGlobalErrorCallback == null) {
                return;
            }
            GlobalErrorCallback globalErrorCallback = this.this$0.mGlobalErrorCallback;
            Intrinsics.g(globalErrorCallback);
            globalErrorCallback._onGlobalError$module_group_sdk_release(errorResponse);
        }
    }

    @SuppressLint({"RestrictedApi"})
    private final GroupService createService() {
        GroupOption groupOption = this.option;
        if (groupOption == null) {
            Intrinsics.B("option");
            groupOption = null;
        }
        Object objCreate = ApiService.create(groupOption.getBaseUrl(), GroupService.class);
        Intrinsics.i(objCreate, "create(option.baseUrl, GroupService::class.java)");
        return (GroupService) objCreate;
    }

    @Override // com.carbit.group.core.BaseHttp
    public void changeLocationSharing(@NotNull LocationSharingRequest request, @NotNull ResponseCallback<LocationSharingResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        createService().changeLocationSharing(new GroupService.Context<>(request)).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void getUserSetting(long id, @NotNull ResponseCallback<GroupUser> callback) {
        Intrinsics.j(callback, "callback");
        createService().getUserSetting(new GroupService.Context<>(null)).enqueue(new CallbackInner(this, callback));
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
        request.setAppProject(groupOption.getProject());
        createService().login(new GroupService.Context<>(request)).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void logout(@NotNull ResponseCallback<LogoutResponse> callback) {
        Intrinsics.j(callback, "callback");
        createService().logout().enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomCreate(@NotNull GroupCreateRequest request, @NotNull ResponseCallback<GroupCreateResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        createService().roomCreate(new GroupService.Context<>(request)).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomInfo(long id, @NotNull ResponseCallback<GroupInfoResponse> callback) {
        Intrinsics.j(callback, "callback");
        createService().roomInfo(id).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomJoin(long id, @NotNull GroupJoinRequest request, @NotNull ResponseCallback<GroupJoinResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        createService().roomJoin(id, new GroupService.Context<>(request)).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomLeave(long id, @NotNull ResponseCallback<GroupLeaveResponse> callback) {
        Intrinsics.j(callback, "callback");
        createService().roomLeave(id).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomList(@NotNull ResponseCallback<GroupListResponse> callback) {
        Intrinsics.j(callback, "callback");
        createService().roomList().enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomParams(long id, @NotNull String params, @NotNull ResponseCallback<GroupSetParamsResponse> callback) {
        Intrinsics.j(params, "params");
        Intrinsics.j(callback, "callback");
        createService().roomParams(id, new GroupService.Context<>(new GroupSetParamsRequest(params))).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomPrepare(long id, @NotNull GroupIntoRequest request, @NotNull ResponseCallback<GroupIntoResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        createService().roomPrepare(id, new GroupService.Context<>(request)).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomSetDestination(long id, @Nullable GroupDestination destination, @NotNull ResponseCallback<GroupSetDestinationResponse> callback) {
        String requestJsonString;
        Intrinsics.j(callback, "callback");
        GroupService groupServiceCreateService = createService();
        String str = "";
        if (destination != null && (requestJsonString = destination.toRequestJsonString()) != null) {
            str = requestJsonString;
        }
        groupServiceCreateService.roomSetDestination(id, new GroupService.Context<>(new GroupSetDestinationRequest(str))).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomSetName(long id, @NotNull String name, @NotNull ResponseCallback<GroupSetNameResponse> callback) {
        Intrinsics.j(name, "name");
        Intrinsics.j(callback, "callback");
        createService().roomSetName(id, new GroupService.Context<>(new GroupSetNameRequest(name))).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomSetPassword(long id, @NotNull GroupSetPasswordRequest request, @NotNull ResponseCallback<GroupSetPasswordResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        createService().roomSetPassword(id, new GroupService.Context<>(request)).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomUserList(long id, @NotNull ResponseCallback<UserListResponse> callback) {
        Intrinsics.j(callback, "callback");
        createService().roomUserList(id).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void roomWsInfoPrepare(long id, @NotNull ResponseCallback<GroupWsInfoResponse> callback) {
        Intrinsics.j(callback, "callback");
        createService().roomWsInfoPrepare(id).enqueue(new CallbackInner(this, callback));
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setGlobalErrorCallback(@Nullable GlobalErrorCallback callback) {
        this.mGlobalErrorCallback = callback;
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setLoginResponse(@Nullable LoginResponse response) {
        if (response == null) {
            GroupInterceptor.Companion companion = GroupInterceptor.INSTANCE;
            companion.setToken("");
            companion.setUserId("");
        } else {
            GroupInterceptor.Companion companion2 = GroupInterceptor.INSTANCE;
            companion2.setToken(response.getToken());
            companion2.setUserId(String.valueOf(response.getUser().getUserId()));
        }
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setOption(@NotNull GroupOption option) {
        Intrinsics.j(option, "option");
        this.option = option;
        GroupInterceptor.Companion companion = GroupInterceptor.INSTANCE;
        companion.setBaseUrl(option.getBaseUrl());
        companion.setProject(option.getProject());
    }

    @Override // com.carbit.group.core.BaseHttp
    public void setUserSetting(@NotNull SetUserSettingRequest request, @NotNull ResponseCallback<UserSettingResponse> callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        createService().setUserSetting(new GroupService.Context<>(request)).enqueue(new CallbackInner(this, callback));
    }
}
