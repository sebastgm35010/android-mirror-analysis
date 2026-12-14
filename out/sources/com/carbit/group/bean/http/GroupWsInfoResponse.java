package com.carbit.group.bean.http;

import com.carbit.group.bean.WsConnParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/carbit/group/bean/http/GroupWsInfoResponse;", "", "roomId", "", "wsConnParams", "Lcom/carbit/group/bean/WsConnParams;", "(ILcom/carbit/group/bean/WsConnParams;)V", "getRoomId", "()I", "getWsConnParams", "()Lcom/carbit/group/bean/WsConnParams;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class GroupWsInfoResponse {
    private final int roomId;

    @NotNull
    private final WsConnParams wsConnParams;

    public GroupWsInfoResponse(int i7, @NotNull WsConnParams wsConnParams) {
        Intrinsics.j(wsConnParams, "wsConnParams");
        this.roomId = i7;
        this.wsConnParams = wsConnParams;
    }

    public static /* synthetic */ GroupWsInfoResponse copy$default(GroupWsInfoResponse groupWsInfoResponse, int i7, WsConnParams wsConnParams, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = groupWsInfoResponse.roomId;
        }
        if ((i8 & 2) != 0) {
            wsConnParams = groupWsInfoResponse.wsConnParams;
        }
        return groupWsInfoResponse.copy(i7, wsConnParams);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRoomId() {
        return this.roomId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WsConnParams getWsConnParams() {
        return this.wsConnParams;
    }

    @NotNull
    public final GroupWsInfoResponse copy(int roomId, @NotNull WsConnParams wsConnParams) {
        Intrinsics.j(wsConnParams, "wsConnParams");
        return new GroupWsInfoResponse(roomId, wsConnParams);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupWsInfoResponse)) {
            return false;
        }
        GroupWsInfoResponse groupWsInfoResponse = (GroupWsInfoResponse) other;
        return this.roomId == groupWsInfoResponse.roomId && Intrinsics.e(this.wsConnParams, groupWsInfoResponse.wsConnParams);
    }

    public final int getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final WsConnParams getWsConnParams() {
        return this.wsConnParams;
    }

    public int hashCode() {
        return (Integer.hashCode(this.roomId) * 31) + this.wsConnParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupWsInfoResponse(roomId=" + this.roomId + ", wsConnParams=" + this.wsConnParams + ')';
    }
}
