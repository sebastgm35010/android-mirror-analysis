package com.carbit.group.bean.socket.bcst;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/carbit/group/bean/socket/bcst/MemberSettingChangedBcst;", "", "()V", HttpConstants.AVATAR, "", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "nickName", "getNickName", "setNickName", "userId", "", "getUserId", "()J", "setUserId", "(J)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MemberSettingChangedBcst {
    private long userId;

    @NotNull
    private String nickName = "";

    @NotNull
    private String avatar = "";

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final void setAvatar(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.avatar = str;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.nickName = str;
    }

    public final void setUserId(long j7) {
        this.userId = j7;
    }
}
