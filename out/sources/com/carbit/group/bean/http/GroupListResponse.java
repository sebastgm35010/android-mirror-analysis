package com.carbit.group.bean.http;

import com.carbit.group.bean.Group;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/carbit/group/bean/http/GroupListResponse;", "", "roomList", "", "Lcom/carbit/group/bean/Group;", "(Ljava/util/List;)V", "getRoomList", "()Ljava/util/List;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupListResponse {

    @NotNull
    private final List<Group> roomList;

    public GroupListResponse(@NotNull List<Group> roomList) {
        Intrinsics.j(roomList, "roomList");
        this.roomList = roomList;
    }

    @NotNull
    public final List<Group> getRoomList() {
        return this.roomList;
    }
}
