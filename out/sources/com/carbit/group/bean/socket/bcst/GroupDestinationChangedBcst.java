package com.carbit.group.bean.socket.bcst;

import com.carbit.group.bean.DestinationChangeType;
import com.carbit.group.bean.GroupDestination;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/carbit/group/bean/socket/bcst/GroupDestinationChangedBcst;", "", "()V", "dest", "Lcom/carbit/group/bean/GroupDestination;", "getDest", "()Lcom/carbit/group/bean/GroupDestination;", "setDest", "(Lcom/carbit/group/bean/GroupDestination;)V", "roomId", "", "getRoomId", "()J", "setRoomId", "(J)V", "type", "Lcom/carbit/group/bean/DestinationChangeType;", "getType", "()Lcom/carbit/group/bean/DestinationChangeType;", "setType", "(Lcom/carbit/group/bean/DestinationChangeType;)V", "userId", "getUserId", "setUserId", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupDestinationChangedBcst {

    @Nullable
    private GroupDestination dest;
    private long roomId;

    @NotNull
    private DestinationChangeType type = DestinationChangeType.EDIT;
    private long userId;

    @Nullable
    public final GroupDestination getDest() {
        return this.dest;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final DestinationChangeType getType() {
        return this.type;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final void setDest(@Nullable GroupDestination groupDestination) {
        this.dest = groupDestination;
    }

    public final void setRoomId(long j7) {
        this.roomId = j7;
    }

    public final void setType(@NotNull DestinationChangeType destinationChangeType) {
        Intrinsics.j(destinationChangeType, "<set-?>");
        this.type = destinationChangeType;
    }

    public final void setUserId(long j7) {
        this.userId = j7;
    }
}
