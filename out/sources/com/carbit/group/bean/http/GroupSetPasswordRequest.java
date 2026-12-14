package com.carbit.group.bean.http;

import com.carbit.group.bean.JoinType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/carbit/group/bean/http/GroupSetPasswordRequest;", "", "joinType", "Lcom/carbit/group/bean/JoinType;", "joinPasswd", "", "(Lcom/carbit/group/bean/JoinType;Ljava/lang/String;)V", "getJoinPasswd", "()Ljava/lang/String;", "getJoinType", "()Lcom/carbit/group/bean/JoinType;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupSetPasswordRequest {

    @NotNull
    private final String joinPasswd;

    @NotNull
    private final JoinType joinType;

    public GroupSetPasswordRequest(@NotNull JoinType joinType, @NotNull String joinPasswd) {
        Intrinsics.j(joinType, "joinType");
        Intrinsics.j(joinPasswd, "joinPasswd");
        this.joinType = joinType;
        this.joinPasswd = joinPasswd;
    }

    @NotNull
    public final String getJoinPasswd() {
        return this.joinPasswd;
    }

    @NotNull
    public final JoinType getJoinType() {
        return this.joinType;
    }
}
