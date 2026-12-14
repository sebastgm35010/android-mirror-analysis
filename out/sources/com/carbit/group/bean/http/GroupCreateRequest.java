package com.carbit.group.bean.http;

import com.carbit.group.bean.JoinType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/carbit/group/bean/http/GroupCreateRequest;", "", "name", "", "joinType", "Lcom/carbit/group/bean/JoinType;", "joinPasswd", "(Ljava/lang/String;Lcom/carbit/group/bean/JoinType;Ljava/lang/String;)V", "getJoinPasswd", "()Ljava/lang/String;", "getJoinType", "()Lcom/carbit/group/bean/JoinType;", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class GroupCreateRequest {

    @NotNull
    private final String joinPasswd;

    @NotNull
    private final JoinType joinType;

    @NotNull
    private final String name;

    public GroupCreateRequest() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GroupCreateRequest copy$default(GroupCreateRequest groupCreateRequest, String str, JoinType joinType, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = groupCreateRequest.name;
        }
        if ((i7 & 2) != 0) {
            joinType = groupCreateRequest.joinType;
        }
        if ((i7 & 4) != 0) {
            str2 = groupCreateRequest.joinPasswd;
        }
        return groupCreateRequest.copy(str, joinType, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JoinType getJoinType() {
        return this.joinType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJoinPasswd() {
        return this.joinPasswd;
    }

    @NotNull
    public final GroupCreateRequest copy(@NotNull String name, @NotNull JoinType joinType, @NotNull String joinPasswd) {
        Intrinsics.j(name, "name");
        Intrinsics.j(joinType, "joinType");
        Intrinsics.j(joinPasswd, "joinPasswd");
        return new GroupCreateRequest(name, joinType, joinPasswd);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupCreateRequest)) {
            return false;
        }
        GroupCreateRequest groupCreateRequest = (GroupCreateRequest) other;
        return Intrinsics.e(this.name, groupCreateRequest.name) && this.joinType == groupCreateRequest.joinType && Intrinsics.e(this.joinPasswd, groupCreateRequest.joinPasswd);
    }

    @NotNull
    public final String getJoinPasswd() {
        return this.joinPasswd;
    }

    @NotNull
    public final JoinType getJoinType() {
        return this.joinType;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.joinType.hashCode()) * 31) + this.joinPasswd.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupCreateRequest(name=" + this.name + ", joinType=" + this.joinType + ", joinPasswd=" + this.joinPasswd + ')';
    }

    public GroupCreateRequest(@NotNull String name, @NotNull JoinType joinType, @NotNull String joinPasswd) {
        Intrinsics.j(name, "name");
        Intrinsics.j(joinType, "joinType");
        Intrinsics.j(joinPasswd, "joinPasswd");
        this.name = name;
        this.joinType = joinType;
        this.joinPasswd = joinPasswd;
    }

    public /* synthetic */ GroupCreateRequest(String str, JoinType joinType, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? JoinType.ALLIN : joinType, (i7 & 4) != 0 ? "" : str2);
    }
}
