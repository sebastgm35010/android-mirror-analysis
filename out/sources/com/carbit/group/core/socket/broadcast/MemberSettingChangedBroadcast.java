package com.carbit.group.core.socket.broadcast;

import androidx.core.app.NotificationCompat;
import com.carbit.group.core.socket.BroadcastCallback;
import com.carbit.group.core.socket.ParseUtil;
import com.carbit.group.core.socket.SocketBroadcast;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/carbit/group/core/socket/broadcast/MemberSettingChangedBroadcast;", "Lcom/carbit/group/core/socket/SocketBroadcast;", "callback", "Lcom/carbit/group/core/socket/BroadcastCallback;", "(Lcom/carbit/group/core/socket/BroadcastCallback;)V", NotificationCompat.CATEGORY_EVENT, "", "onBroadcast", "", "json", "Lorg/json/JSONObject;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MemberSettingChangedBroadcast extends SocketBroadcast {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemberSettingChangedBroadcast(@NotNull BroadcastCallback callback) {
        super(callback);
        Intrinsics.j(callback, "callback");
    }

    @Override // com.carbit.group.core.socket.SocketBroadcast
    @NotNull
    public String event() {
        return "userSettingChangedBcst";
    }

    @Override // com.carbit.group.core.socket.SocketBroadcast
    public void onBroadcast(@NotNull JSONObject json) {
        Intrinsics.j(json, "json");
        getCallback().onMemberSettingChanged(ParseUtil.INSTANCE.parseMemberSettingChangedBcst(json));
    }
}
