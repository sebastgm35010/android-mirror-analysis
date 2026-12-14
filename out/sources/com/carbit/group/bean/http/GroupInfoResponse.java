package com.carbit.group.bean.http;

import com.carbit.group.bean.Group;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/carbit/group/bean/http/GroupInfoResponse;", "", PlaceTypes.ROOM, "Lcom/carbit/group/bean/Group;", "(Lcom/carbit/group/bean/Group;)V", "getRoom", "()Lcom/carbit/group/bean/Group;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupInfoResponse {

    @NotNull
    private final Group room;

    public GroupInfoResponse(@NotNull Group room) {
        Intrinsics.j(room, "room");
        this.room = room;
    }

    @NotNull
    public final Group getRoom() {
        return this.room;
    }
}
