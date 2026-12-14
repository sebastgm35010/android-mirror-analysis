package com.carbit.group.bean.http;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/carbit/group/bean/http/GroupJoinRequest;", "", "joinPasswd", "", "(Ljava/lang/String;)V", "getJoinPasswd", "()Ljava/lang/String;", "setJoinPasswd", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupJoinRequest {

    @Nullable
    private String joinPasswd;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupJoinRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    public final String getJoinPasswd() {
        return this.joinPasswd;
    }

    public final void setJoinPasswd(@Nullable String str) {
        this.joinPasswd = str;
    }

    public GroupJoinRequest(@Nullable String str) {
        this.joinPasswd = str;
    }

    public /* synthetic */ GroupJoinRequest(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str);
    }
}
