package com.carbit.group.bean.socket.bcst;

import android.location.Location;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.carbit.group.bean.socket.bcst.MemberReportLocationBcst, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/carbit/group/bean/socket/bcst/MemberReportLocationBcst;", "", "()V", EasyDriveProp.LOC, "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "setLocation", "(Landroid/location/Location;)V", "userId", "", "getUserId", "()J", "setUserId", "(J)V", "toString", "", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReportLocationBcst {

    @Nullable
    private Location location;
    private long userId;

    @Nullable
    public final Location getLocation() {
        return this.location;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final void setLocation(@Nullable Location location) {
        this.location = location;
    }

    public final void setUserId(long j7) {
        this.userId = j7;
    }

    @NotNull
    public String toString() {
        return "ReportLocationBcst(userId=" + this.userId + ", location=" + this.location + ')';
    }
}
