package com.carbit.group.bean.http;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/carbit/group/bean/http/SetUserSettingRequest;", "", "roomId", "", "nickName", "", HttpConstants.AVATAR, "(JLjava/lang/String;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getNickName", "setNickName", "getRoomId", "()J", "setRoomId", "(J)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SetUserSettingRequest {

    @NotNull
    private String avatar;

    @NotNull
    private String nickName;
    private long roomId;

    public SetUserSettingRequest(long j7, @NotNull String nickName, @NotNull String avatar) {
        Intrinsics.j(nickName, "nickName");
        Intrinsics.j(avatar, "avatar");
        this.roomId = j7;
        this.nickName = nickName;
        this.avatar = avatar;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final void setAvatar(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.avatar = str;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.nickName = str;
    }

    public final void setRoomId(long j7) {
        this.roomId = j7;
    }

    public /* synthetic */ SetUserSettingRequest(long j7, String str, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0L : j7, str, str2);
    }
}
