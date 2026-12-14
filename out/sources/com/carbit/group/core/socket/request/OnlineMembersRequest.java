package com.carbit.group.core.socket.request;

import android.app.Application;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.socket.OnlineMembersResponse;
import com.carbit.group.core.LogUtil;
import com.carbit.group.core.socket.RespCallback;
import com.carbit.group.core.socket.SocketRequest;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/carbit/group/core/socket/request/OnlineMembersRequest;", "Lcom/carbit/group/core/socket/SocketRequest;", "Lcom/carbit/group/bean/socket/OnlineMembersResponse;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "callback", "Lcom/carbit/group/core/socket/RespCallback;", "(Landroid/app/Application;Lcom/carbit/group/core/socket/RespCallback;)V", "roomId", "", "getRoomId", "()J", "setRoomId", "(J)V", "getRequestJson", "Lorg/json/JSONObject;", "onResponse", "", "json", "requestEvent", "", "responseEvent", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OnlineMembersRequest extends SocketRequest<OnlineMembersResponse> {
    private long roomId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineMembersRequest(@NotNull Application application, @NotNull RespCallback<OnlineMembersResponse> callback) {
        super(application, callback);
        Intrinsics.j(application, "application");
        Intrinsics.j(callback, "callback");
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public JSONObject getRequestJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (getRoomId() > 0) {
                jSONObject.put("roomId", getRoomId());
            }
        } catch (Exception e7) {
            LogUtil.INSTANCE.stack(requestEvent(), e7);
        }
        return jSONObject;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    public void onResponse(@NotNull JSONObject json) {
        Intrinsics.j(json, "json");
        OnlineMembersResponse onlineMembersResponse = new OnlineMembersResponse();
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("onlineList");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null) {
                        GroupUser groupUser = new GroupUser();
                        groupUser.setUserId(jSONObjectOptJSONObject.optLong("userId"));
                        String strOptString = jSONObjectOptJSONObject.optString("nickName");
                        Intrinsics.i(strOptString, "_userJson.optString(\"nickName\")");
                        groupUser.setNickName(strOptString);
                        String strOptString2 = jSONObjectOptJSONObject.optString(HttpConstants.AVATAR);
                        Intrinsics.i(strOptString2, "_userJson.optString(\"avatar\")");
                        groupUser.setAvatar(strOptString2);
                        Unit unit = Unit.f48771a;
                        arrayList.add(groupUser);
                    }
                    if (i8 >= length) {
                        break;
                    } else {
                        i7 = i8;
                    }
                }
            }
            onlineMembersResponse.setOnlineList(arrayList);
        }
        getCallback().onResponse(onlineMembersResponse);
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public String requestEvent() {
        return "getOnlineMembers";
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public String responseEvent() {
        return "getOnlineMembersResp";
    }

    public final void setRoomId(long j7) {
        this.roomId = j7;
    }
}
