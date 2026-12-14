package com.carbit.group.core.socket;

import android.app.Application;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.socket.OnlineMembersResponse;
import com.carbit.group.bean.socket.ReportLocationResponse;
import com.carbit.group.callback.ResponseCallback;
import com.carbit.group.core.socket.request.JoinRequest;
import com.carbit.group.core.socket.request.OnlineMembersRequest;
import com.carbit.group.core.socket.request.ReportLocationRequest;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/carbit/group/core/socket/RequestFactory;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "webSocket", "Lcom/carbit/group/core/socket/WebSocket;", "(Landroid/app/Application;Lcom/carbit/group/core/socket/WebSocket;)V", "join", "Lcom/carbit/group/core/socket/request/JoinRequest;", "getJoin", "()Lcom/carbit/group/core/socket/request/JoinRequest;", "setJoin", "(Lcom/carbit/group/core/socket/request/JoinRequest;)V", "mOnlineMembersCallback", "Lcom/carbit/group/callback/ResponseCallback;", "Lcom/carbit/group/bean/socket/OnlineMembersResponse;", "getMOnlineMembersCallback", "()Lcom/carbit/group/callback/ResponseCallback;", "setMOnlineMembersCallback", "(Lcom/carbit/group/callback/ResponseCallback;)V", "mReportLocationCallback", "Lcom/carbit/group/bean/socket/ReportLocationResponse;", "getMReportLocationCallback", "setMReportLocationCallback", "onlineMembers", "Lcom/carbit/group/core/socket/request/OnlineMembersRequest;", "getOnlineMembers", "()Lcom/carbit/group/core/socket/request/OnlineMembersRequest;", "reportLocation", "Lcom/carbit/group/core/socket/request/ReportLocationRequest;", "getReportLocation", "()Lcom/carbit/group/core/socket/request/ReportLocationRequest;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RequestFactory {

    @NotNull
    private JoinRequest join;

    @Nullable
    private ResponseCallback<OnlineMembersResponse> mOnlineMembersCallback;

    @Nullable
    private ResponseCallback<ReportLocationResponse> mReportLocationCallback;

    @NotNull
    private final OnlineMembersRequest onlineMembers;

    @NotNull
    private final ReportLocationRequest reportLocation;

    public RequestFactory(@NotNull Application application, @NotNull WebSocket webSocket) {
        Intrinsics.j(application, "application");
        Intrinsics.j(webSocket, "webSocket");
        this.join = new JoinRequest(application, webSocket.getMJoinRespCallback$module_group_sdk_release());
        this.reportLocation = new ReportLocationRequest(application, new RespCallback<ReportLocationResponse>() { // from class: com.carbit.group.core.socket.RequestFactory$reportLocation$1
            @Override // com.carbit.group.core.socket.RespCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                ResponseCallback<ReportLocationResponse> mReportLocationCallback = this.this$0.getMReportLocationCallback();
                if (mReportLocationCallback != null) {
                    mReportLocationCallback._onFailure$module_group_sdk_release(error);
                }
                this.this$0.setMReportLocationCallback(null);
            }

            @Override // com.carbit.group.core.socket.RespCallback
            public void onResponse(@NotNull ReportLocationResponse response) {
                Intrinsics.j(response, "response");
                ResponseCallback<ReportLocationResponse> mReportLocationCallback = this.this$0.getMReportLocationCallback();
                if (mReportLocationCallback != null) {
                    mReportLocationCallback._onResponse$module_group_sdk_release(response);
                }
                this.this$0.setMReportLocationCallback(null);
            }
        });
        this.onlineMembers = new OnlineMembersRequest(application, new RespCallback<OnlineMembersResponse>() { // from class: com.carbit.group.core.socket.RequestFactory$onlineMembers$1
            @Override // com.carbit.group.core.socket.RespCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                ResponseCallback<OnlineMembersResponse> mOnlineMembersCallback = this.this$0.getMOnlineMembersCallback();
                if (mOnlineMembersCallback != null) {
                    mOnlineMembersCallback._onFailure$module_group_sdk_release(error);
                }
                this.this$0.setMOnlineMembersCallback(null);
            }

            @Override // com.carbit.group.core.socket.RespCallback
            public void onResponse(@NotNull OnlineMembersResponse response) {
                Intrinsics.j(response, "response");
                ResponseCallback<OnlineMembersResponse> mOnlineMembersCallback = this.this$0.getMOnlineMembersCallback();
                if (mOnlineMembersCallback != null) {
                    mOnlineMembersCallback._onResponse$module_group_sdk_release(response);
                }
                this.this$0.setMOnlineMembersCallback(null);
            }
        });
    }

    @NotNull
    public final JoinRequest getJoin() {
        return this.join;
    }

    @Nullable
    public final ResponseCallback<OnlineMembersResponse> getMOnlineMembersCallback() {
        return this.mOnlineMembersCallback;
    }

    @Nullable
    public final ResponseCallback<ReportLocationResponse> getMReportLocationCallback() {
        return this.mReportLocationCallback;
    }

    @NotNull
    public final OnlineMembersRequest getOnlineMembers() {
        return this.onlineMembers;
    }

    @NotNull
    public final ReportLocationRequest getReportLocation() {
        return this.reportLocation;
    }

    public final void setJoin(@NotNull JoinRequest joinRequest) {
        Intrinsics.j(joinRequest, "<set-?>");
        this.join = joinRequest;
    }

    public final void setMOnlineMembersCallback(@Nullable ResponseCallback<OnlineMembersResponse> responseCallback) {
        this.mOnlineMembersCallback = responseCallback;
    }

    public final void setMReportLocationCallback(@Nullable ResponseCallback<ReportLocationResponse> responseCallback) {
        this.mReportLocationCallback = responseCallback;
    }
}
