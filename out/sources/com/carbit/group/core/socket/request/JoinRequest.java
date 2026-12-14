package com.carbit.group.core.socket.request;

import android.app.Application;
import com.carbit.group.bean.GroupDestination;
import com.carbit.group.bean.socket.GroupConnectResponse;
import com.carbit.group.core.LogUtil;
import com.carbit.group.core.socket.RespCallback;
import com.carbit.group.core.socket.SocketRequest;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/carbit/group/core/socket/request/JoinRequest;", "Lcom/carbit/group/core/socket/SocketRequest;", "Lcom/carbit/group/bean/socket/GroupConnectResponse;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "callback", "Lcom/carbit/group/core/socket/RespCallback;", "(Landroid/app/Application;Lcom/carbit/group/core/socket/RespCallback;)V", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "getRequestJson", "Lorg/json/JSONObject;", "onResponse", "", "json", "requestEvent", "responseEvent", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JoinRequest extends SocketRequest<GroupConnectResponse> {

    @NotNull
    private String token;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinRequest(@NotNull Application application, @NotNull RespCallback<GroupConnectResponse> callback) {
        super(application, callback);
        Intrinsics.j(application, "application");
        Intrinsics.j(callback, "callback");
        this.token = "";
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public JSONObject getRequestJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("token", getToken());
        } catch (Exception e7) {
            LogUtil.INSTANCE.stack(requestEvent(), e7);
        }
        return jSONObject;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    public void onResponse(@NotNull JSONObject json) {
        Intrinsics.j(json, "json");
        GroupConnectResponse groupConnectResponse = new GroupConnectResponse();
        try {
            String dest = json.optString("dest");
            Intrinsics.i(dest, "dest");
            if (dest.length() > 0) {
                groupConnectResponse.setDest(GroupDestination.INSTANCE.convertInstance(new JSONObject(dest)));
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        getCallback().onResponse(groupConnectResponse);
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public String requestEvent() {
        return "join";
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public String responseEvent() {
        return "joinResp";
    }

    public final void setToken(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.token = str;
    }
}
