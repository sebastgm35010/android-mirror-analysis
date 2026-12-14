package com.carbit.group.bean.http;

import com.carbit.group.bean.GroupConfig;
import com.carbit.group.bean.GroupUser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/carbit/group/bean/http/LoginResponse;", "", "()V", "config", "Lcom/carbit/group/bean/GroupConfig;", "getConfig", "()Lcom/carbit/group/bean/GroupConfig;", "setConfig", "(Lcom/carbit/group/bean/GroupConfig;)V", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "user", "Lcom/carbit/group/bean/GroupUser;", "getUser", "()Lcom/carbit/group/bean/GroupUser;", "setUser", "(Lcom/carbit/group/bean/GroupUser;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LoginResponse {

    @Nullable
    private GroupConfig config;

    @NotNull
    private String token = "";
    public GroupUser user;

    @Nullable
    public final GroupConfig getConfig() {
        return this.config;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final GroupUser getUser() {
        GroupUser groupUser = this.user;
        if (groupUser != null) {
            return groupUser;
        }
        Intrinsics.B("user");
        return null;
    }

    public final void setConfig(@Nullable GroupConfig groupConfig) {
        this.config = groupConfig;
    }

    public final void setToken(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.token = str;
    }

    public final void setUser(@NotNull GroupUser groupUser) {
        Intrinsics.j(groupUser, "<set-?>");
        this.user = groupUser;
    }
}
