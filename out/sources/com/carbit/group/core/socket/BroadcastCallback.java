package com.carbit.group.core.socket;

import com.carbit.group.bean.socket.bcst.GroupDestinationChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupNameChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupParamsChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupPasswordChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberSettingChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberStatusBcst;
import com.carbit.group.bean.socket.bcst.ReportLocationBcst;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lcom/carbit/group/core/socket/BroadcastCallback;", "", "onGroupDestinationChanged", "", "bcst", "Lcom/carbit/group/bean/socket/bcst/GroupDestinationChangedBcst;", "onGroupNameChanged", "Lcom/carbit/group/bean/socket/bcst/GroupNameChangedBcst;", "onGroupParamsChanged", "Lcom/carbit/group/bean/socket/bcst/GroupParamsChangedBcst;", "onGroupPasswordChanged", "Lcom/carbit/group/bean/socket/bcst/GroupPasswordChangedBcst;", "onMemberJoined", "Lcom/carbit/group/bean/socket/bcst/MemberStatusBcst;", "onMemberLeft", "onMemberReportLocation", "Lcom/carbit/group/bean/socket/bcst/MemberReportLocationBcst;", "onMemberSettingChanged", "Lcom/carbit/group/bean/socket/bcst/MemberSettingChangedBcst;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface BroadcastCallback {
    void onGroupDestinationChanged(@NotNull GroupDestinationChangedBcst bcst);

    void onGroupNameChanged(@NotNull GroupNameChangedBcst bcst);

    void onGroupParamsChanged(@NotNull GroupParamsChangedBcst bcst);

    void onGroupPasswordChanged(@NotNull GroupPasswordChangedBcst bcst);

    void onMemberJoined(@NotNull MemberStatusBcst bcst);

    void onMemberLeft(@NotNull MemberStatusBcst bcst);

    void onMemberReportLocation(@NotNull ReportLocationBcst bcst);

    void onMemberSettingChanged(@NotNull MemberSettingChangedBcst bcst);
}
