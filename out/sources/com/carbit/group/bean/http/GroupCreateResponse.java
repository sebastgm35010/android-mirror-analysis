package com.carbit.group.bean.http;

import com.carbit.group.bean.Group;
import com.carbit.group.bean.WsConnParams;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/carbit/group/bean/http/GroupCreateResponse;", "", "wsConnParams", "Lcom/carbit/group/bean/WsConnParams;", PlaceTypes.ROOM, "Lcom/carbit/group/bean/Group;", "(Lcom/carbit/group/bean/WsConnParams;Lcom/carbit/group/bean/Group;)V", "getRoom", "()Lcom/carbit/group/bean/Group;", "getWsConnParams", "()Lcom/carbit/group/bean/WsConnParams;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupCreateResponse {

    @NotNull
    private final Group room;

    @NotNull
    private final WsConnParams wsConnParams;

    public GroupCreateResponse(@NotNull WsConnParams wsConnParams, @NotNull Group room) {
        Intrinsics.j(wsConnParams, "wsConnParams");
        Intrinsics.j(room, "room");
        this.wsConnParams = wsConnParams;
        this.room = room;
    }

    @NotNull
    public final Group getRoom() {
        return this.room;
    }

    @NotNull
    public final WsConnParams getWsConnParams() {
        return this.wsConnParams;
    }
}
