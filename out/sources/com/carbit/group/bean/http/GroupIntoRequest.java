package com.carbit.group.bean.http;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/carbit/group/bean/http/GroupIntoRequest;", "", "joinPasswd", "", "(Ljava/lang/String;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupIntoRequest {

    @NotNull
    private final String joinPasswd;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupIntoRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public GroupIntoRequest(@NotNull String joinPasswd) {
        Intrinsics.j(joinPasswd, "joinPasswd");
        this.joinPasswd = joinPasswd;
    }

    public /* synthetic */ GroupIntoRequest(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str);
    }
}
