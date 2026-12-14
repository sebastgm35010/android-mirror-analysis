package com.carbit.group.bean.socket.bcst;

import com.carbit.group.bean.GroupUser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/carbit/group/bean/socket/bcst/MemberLocationSharingBcst;", "", "()V", "groupUser", "Lcom/carbit/group/bean/GroupUser;", "getGroupUser", "()Lcom/carbit/group/bean/GroupUser;", "setGroupUser", "(Lcom/carbit/group/bean/GroupUser;)V", "locationSharing", "", "getLocationSharing", "()J", "setLocationSharing", "(J)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MemberLocationSharingBcst {
    public GroupUser groupUser;
    private long locationSharing;

    @NotNull
    public final GroupUser getGroupUser() {
        GroupUser groupUser = this.groupUser;
        if (groupUser != null) {
            return groupUser;
        }
        Intrinsics.B("groupUser");
        return null;
    }

    public final long getLocationSharing() {
        return this.locationSharing;
    }

    public final void setGroupUser(@NotNull GroupUser groupUser) {
        Intrinsics.j(groupUser, "<set-?>");
        this.groupUser = groupUser;
    }

    public final void setLocationSharing(long j7) {
        this.locationSharing = j7;
    }
}
