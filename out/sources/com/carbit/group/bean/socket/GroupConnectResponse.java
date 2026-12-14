package com.carbit.group.bean.socket;

import com.carbit.group.bean.GroupDestination;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/carbit/group/bean/socket/GroupConnectResponse;", "Lcom/carbit/group/bean/socket/SocketResponse;", "()V", "dest", "Lcom/carbit/group/bean/GroupDestination;", "getDest", "()Lcom/carbit/group/bean/GroupDestination;", "setDest", "(Lcom/carbit/group/bean/GroupDestination;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupConnectResponse extends SocketResponse {

    @Nullable
    private GroupDestination dest;

    @Nullable
    public final GroupDestination getDest() {
        return this.dest;
    }

    public final void setDest(@Nullable GroupDestination groupDestination) {
        this.dest = groupDestination;
    }
}
