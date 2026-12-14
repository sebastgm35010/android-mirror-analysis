package com.carbit.group.callback;

import com.carbit.group.bean.socket.bcst.GroupDestinationChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupNameChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupParamsChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupPasswordChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberSettingChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberStatusBcst;
import com.carbit.group.bean.socket.bcst.ReportLocationBcst;
import com.carbit.group.bean.socket.ntf.DisconnectNtf;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0010¢\u0006\u0002\b\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0010¢\u0006\u0002\b\u000bJ\u0017\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0010¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0010¢\u0006\u0002\b\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u0010¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001eH\u0010¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001eH\u0010¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%H\u0010¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)H\u0010¢\u0006\u0002\b*J\u0010\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH&J\u0012\u0010-\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010/\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u00100\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u00101\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0010\u00102\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001eH&J\u0010\u00103\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%H&J\u0010\u00104\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)H&¨\u00065"}, d2 = {"Lcom/carbit/group/callback/ListenCallback;", "", "()V", "_onDisconnectNtf", "", "disconnectNtf", "Lcom/carbit/group/bean/socket/ntf/DisconnectNtf;", "_onDisconnectNtf$module_group_sdk_release", "_onGroupDestinationChangedBcst", "groupDestinationChanged", "Lcom/carbit/group/bean/socket/bcst/GroupDestinationChangedBcst;", "_onGroupDestinationChangedBcst$module_group_sdk_release", "_onGroupDisconnect", "reason", "", "_onGroupDisconnect$module_group_sdk_release", "_onGroupNameChangedBcst", "groupNameChanged", "Lcom/carbit/group/bean/socket/bcst/GroupNameChangedBcst;", "_onGroupNameChangedBcst$module_group_sdk_release", "_onGroupParamsChangedBcst", "groupParamsChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupParamsChangedBcst;", "_onGroupParamsChangedBcst$module_group_sdk_release", "_onGroupPasswordChangedBcst", "groupPasswordChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupPasswordChangedBcst;", "_onGroupPasswordChangedBcst$module_group_sdk_release", "_onMemberJoinedBcst", "memberJoined", "Lcom/carbit/group/bean/socket/bcst/MemberStatusBcst;", "_onMemberJoinedBcst$module_group_sdk_release", "_onMemberLeftBcst", "memberLeft", "_onMemberLeftBcst$module_group_sdk_release", "_onMemberReportLocationBcst", "memberReportLocation", "Lcom/carbit/group/bean/socket/bcst/MemberReportLocationBcst;", "_onMemberReportLocationBcst$module_group_sdk_release", "_onMemberSettingChangedBcst", "memberSettingChanged", "Lcom/carbit/group/bean/socket/bcst/MemberSettingChangedBcst;", "_onMemberSettingChangedBcst$module_group_sdk_release", "onDisconnectNtf", "onGroupDestinationChangedBcst", "onGroupDisconnect", "onGroupNameChangedBcst", "onGroupParamsChangedBcst", "onGroupPasswordChangedBcst", "onMemberJoinedBcst", "onMemberLeftBcst", "onMemberReportLocationBcst", "onMemberSettingChangedBcst", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ListenCallback {
    public void _onDisconnectNtf$module_group_sdk_release(@NotNull DisconnectNtf disconnectNtf) {
        Intrinsics.j(disconnectNtf, "disconnectNtf");
        onDisconnectNtf(disconnectNtf);
    }

    public void _onGroupDestinationChangedBcst$module_group_sdk_release(@NotNull GroupDestinationChangedBcst groupDestinationChanged) {
        Intrinsics.j(groupDestinationChanged, "groupDestinationChanged");
        onGroupDestinationChangedBcst(groupDestinationChanged);
    }

    public void _onGroupDisconnect$module_group_sdk_release(@Nullable String reason) {
        onGroupDisconnect(reason);
    }

    public void _onGroupNameChangedBcst$module_group_sdk_release(@NotNull GroupNameChangedBcst groupNameChanged) {
        Intrinsics.j(groupNameChanged, "groupNameChanged");
        onGroupNameChangedBcst(groupNameChanged);
    }

    public void _onGroupParamsChangedBcst$module_group_sdk_release(@NotNull GroupParamsChangedBcst groupParamsChangedBcst) {
        Intrinsics.j(groupParamsChangedBcst, "groupParamsChangedBcst");
        onGroupParamsChangedBcst(groupParamsChangedBcst);
    }

    public void _onGroupPasswordChangedBcst$module_group_sdk_release(@NotNull GroupPasswordChangedBcst groupPasswordChangedBcst) {
        Intrinsics.j(groupPasswordChangedBcst, "groupPasswordChangedBcst");
        onGroupPasswordChangedBcst(groupPasswordChangedBcst);
    }

    public void _onMemberJoinedBcst$module_group_sdk_release(@NotNull MemberStatusBcst memberJoined) {
        Intrinsics.j(memberJoined, "memberJoined");
        onMemberJoinedBcst(memberJoined);
    }

    public void _onMemberLeftBcst$module_group_sdk_release(@NotNull MemberStatusBcst memberLeft) {
        Intrinsics.j(memberLeft, "memberLeft");
        onMemberLeftBcst(memberLeft);
    }

    public void _onMemberReportLocationBcst$module_group_sdk_release(@NotNull ReportLocationBcst memberReportLocation) {
        Intrinsics.j(memberReportLocation, "memberReportLocation");
        onMemberReportLocationBcst(memberReportLocation);
    }

    public void _onMemberSettingChangedBcst$module_group_sdk_release(@NotNull MemberSettingChangedBcst memberSettingChanged) {
        Intrinsics.j(memberSettingChanged, "memberSettingChanged");
        onMemberSettingChangedBcst(memberSettingChanged);
    }

    public abstract void onDisconnectNtf(@NotNull DisconnectNtf disconnectNtf);

    public abstract void onGroupDestinationChangedBcst(@NotNull GroupDestinationChangedBcst groupDestinationChanged);

    public abstract void onGroupDisconnect(@Nullable String reason);

    public abstract void onGroupNameChangedBcst(@NotNull GroupNameChangedBcst groupNameChanged);

    public abstract void onGroupParamsChangedBcst(@NotNull GroupParamsChangedBcst groupParamsChangedBcst);

    public abstract void onGroupPasswordChangedBcst(@NotNull GroupPasswordChangedBcst groupPasswordChangedBcst);

    public abstract void onMemberJoinedBcst(@NotNull MemberStatusBcst memberJoined);

    public abstract void onMemberLeftBcst(@NotNull MemberStatusBcst memberLeft);

    public abstract void onMemberReportLocationBcst(@NotNull ReportLocationBcst memberReportLocation);

    public abstract void onMemberSettingChangedBcst(@NotNull MemberSettingChangedBcst memberSettingChanged);
}
