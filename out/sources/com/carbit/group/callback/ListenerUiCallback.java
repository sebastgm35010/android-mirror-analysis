package com.carbit.group.callback;

import com.carbit.group.bean.socket.bcst.GroupDestinationChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupNameChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupPasswordChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberSettingChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberStatusBcst;
import com.carbit.group.bean.socket.bcst.ReportLocationBcst;
import com.carbit.group.bean.socket.ntf.DisconnectNtf;
import com.carbit.group.callback.ListenerUiCallback;
import com.carbit.group.core.UiHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0010¢\u0006\u0002\b\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0010¢\u0006\u0002\b\u000bJ\u0017\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0010¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0010¢\u0006\u0002\b\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u0010¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001aH\u0010¢\u0006\u0002\b\u001eJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!H\u0010¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%H\u0010¢\u0006\u0002\b&¨\u0006'"}, d2 = {"Lcom/carbit/group/callback/ListenerUiCallback;", "Lcom/carbit/group/callback/ListenCallback;", "()V", "_onDisconnectNtf", "", "disconnectNtf", "Lcom/carbit/group/bean/socket/ntf/DisconnectNtf;", "_onDisconnectNtf$module_group_sdk_release", "_onGroupDestinationChangedBcst", "groupDestinationChanged", "Lcom/carbit/group/bean/socket/bcst/GroupDestinationChangedBcst;", "_onGroupDestinationChangedBcst$module_group_sdk_release", "_onGroupDisconnect", "reason", "", "_onGroupDisconnect$module_group_sdk_release", "_onGroupNameChangedBcst", "groupNameChanged", "Lcom/carbit/group/bean/socket/bcst/GroupNameChangedBcst;", "_onGroupNameChangedBcst$module_group_sdk_release", "_onGroupPasswordChangedBcst", "groupPasswordChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupPasswordChangedBcst;", "_onGroupPasswordChangedBcst$module_group_sdk_release", "_onMemberJoinedBcst", "memberJoined", "Lcom/carbit/group/bean/socket/bcst/MemberStatusBcst;", "_onMemberJoinedBcst$module_group_sdk_release", "_onMemberLeftBcst", "memberLeft", "_onMemberLeftBcst$module_group_sdk_release", "_onMemberReportLocationBcst", "memberReportLocation", "Lcom/carbit/group/bean/socket/bcst/MemberReportLocationBcst;", "_onMemberReportLocationBcst$module_group_sdk_release", "_onMemberSettingChangedBcst", "memberSettingChanged", "Lcom/carbit/group/bean/socket/bcst/MemberSettingChangedBcst;", "_onMemberSettingChangedBcst$module_group_sdk_release", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ListenerUiCallback extends ListenCallback {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onDisconnectNtf$lambda-8, reason: not valid java name */
    public static final void m1348_onDisconnectNtf$lambda8(ListenerUiCallback this$0, DisconnectNtf disconnectNtf) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(disconnectNtf, "$disconnectNtf");
        this$0.onDisconnectNtf(disconnectNtf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onGroupDestinationChangedBcst$lambda-6, reason: not valid java name */
    public static final void m1349_onGroupDestinationChangedBcst$lambda6(ListenerUiCallback this$0, GroupDestinationChangedBcst groupDestinationChanged) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(groupDestinationChanged, "$groupDestinationChanged");
        this$0.onGroupDestinationChangedBcst(groupDestinationChanged);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onGroupDisconnect$lambda-0, reason: not valid java name */
    public static final void m1350_onGroupDisconnect$lambda0(ListenerUiCallback this$0, String str) {
        Intrinsics.j(this$0, "this$0");
        this$0.onGroupDisconnect(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onGroupNameChangedBcst$lambda-5, reason: not valid java name */
    public static final void m1351_onGroupNameChangedBcst$lambda5(ListenerUiCallback this$0, GroupNameChangedBcst groupNameChanged) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(groupNameChanged, "$groupNameChanged");
        this$0.onGroupNameChangedBcst(groupNameChanged);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onGroupPasswordChangedBcst$lambda-7, reason: not valid java name */
    public static final void m1352_onGroupPasswordChangedBcst$lambda7(ListenerUiCallback this$0, GroupPasswordChangedBcst groupPasswordChangedBcst) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(groupPasswordChangedBcst, "$groupPasswordChangedBcst");
        this$0.onGroupPasswordChangedBcst(groupPasswordChangedBcst);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onMemberJoinedBcst$lambda-1, reason: not valid java name */
    public static final void m1353_onMemberJoinedBcst$lambda1(ListenerUiCallback this$0, MemberStatusBcst memberJoined) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(memberJoined, "$memberJoined");
        this$0.onMemberJoinedBcst(memberJoined);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onMemberLeftBcst$lambda-2, reason: not valid java name */
    public static final void m1354_onMemberLeftBcst$lambda2(ListenerUiCallback this$0, MemberStatusBcst memberLeft) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(memberLeft, "$memberLeft");
        this$0.onMemberLeftBcst(memberLeft);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onMemberReportLocationBcst$lambda-3, reason: not valid java name */
    public static final void m1355_onMemberReportLocationBcst$lambda3(ListenerUiCallback this$0, ReportLocationBcst memberReportLocation) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(memberReportLocation, "$memberReportLocation");
        this$0.onMemberReportLocationBcst(memberReportLocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onMemberSettingChangedBcst$lambda-4, reason: not valid java name */
    public static final void m1356_onMemberSettingChangedBcst$lambda4(ListenerUiCallback this$0, MemberSettingChangedBcst memberSettingChanged) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(memberSettingChanged, "$memberSettingChanged");
        this$0.onMemberSettingChangedBcst(memberSettingChanged);
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onDisconnectNtf$module_group_sdk_release(@NotNull final DisconnectNtf disconnectNtf) {
        Intrinsics.j(disconnectNtf, "disconnectNtf");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.c
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1348_onDisconnectNtf$lambda8(this.f53350b, disconnectNtf);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onGroupDestinationChangedBcst$module_group_sdk_release(@NotNull final GroupDestinationChangedBcst groupDestinationChanged) {
        Intrinsics.j(groupDestinationChanged, "groupDestinationChanged");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.i
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1349_onGroupDestinationChangedBcst$lambda6(this.f53362b, groupDestinationChanged);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onGroupDisconnect$module_group_sdk_release(@Nullable final String reason) {
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.f
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1350_onGroupDisconnect$lambda0(this.f53356b, reason);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onGroupNameChangedBcst$module_group_sdk_release(@NotNull final GroupNameChangedBcst groupNameChanged) {
        Intrinsics.j(groupNameChanged, "groupNameChanged");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.g
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1351_onGroupNameChangedBcst$lambda5(this.f53358b, groupNameChanged);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onGroupPasswordChangedBcst$module_group_sdk_release(@NotNull final GroupPasswordChangedBcst groupPasswordChangedBcst) {
        Intrinsics.j(groupPasswordChangedBcst, "groupPasswordChangedBcst");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.b
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1352_onGroupPasswordChangedBcst$lambda7(this.f53348b, groupPasswordChangedBcst);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onMemberJoinedBcst$module_group_sdk_release(@NotNull final MemberStatusBcst memberJoined) {
        Intrinsics.j(memberJoined, "memberJoined");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.e
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1353_onMemberJoinedBcst$lambda1(this.f53354b, memberJoined);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onMemberLeftBcst$module_group_sdk_release(@NotNull final MemberStatusBcst memberLeft) {
        Intrinsics.j(memberLeft, "memberLeft");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.j
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1354_onMemberLeftBcst$lambda2(this.f53364b, memberLeft);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onMemberReportLocationBcst$module_group_sdk_release(@NotNull final ReportLocationBcst memberReportLocation) {
        Intrinsics.j(memberReportLocation, "memberReportLocation");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.h
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1355_onMemberReportLocationBcst$lambda3(this.f53360b, memberReportLocation);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void _onMemberSettingChangedBcst$module_group_sdk_release(@NotNull final MemberSettingChangedBcst memberSettingChanged) {
        Intrinsics.j(memberSettingChanged, "memberSettingChanged");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.d
            @Override // java.lang.Runnable
            public final void run() {
                ListenerUiCallback.m1356_onMemberSettingChangedBcst$lambda4(this.f53352b, memberSettingChanged);
            }
        });
    }
}
