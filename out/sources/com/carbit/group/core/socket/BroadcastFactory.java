package com.carbit.group.core.socket;

import com.carbit.group.core.socket.broadcast.DestinationChangedBroadcast;
import com.carbit.group.core.socket.broadcast.MemberJoinedBroadcast;
import com.carbit.group.core.socket.broadcast.MemberLeftBroadcast;
import com.carbit.group.core.socket.broadcast.MemberSettingChangedBroadcast;
import com.carbit.group.core.socket.broadcast.NameChangedBroadcast;
import com.carbit.group.core.socket.broadcast.ParamsChangedBroadcast;
import com.carbit.group.core.socket.broadcast.PasswordChangedBroadcast;
import com.carbit.group.core.socket.broadcast.ReportLocationBroadcast;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m0.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/carbit/group/core/socket/BroadcastFactory;", "", "Lm0/e;", "socket", "", "on", "(Lm0/e;)V", "Lcom/carbit/group/core/socket/broadcast/ReportLocationBroadcast;", "reportLocation", "Lcom/carbit/group/core/socket/broadcast/ReportLocationBroadcast;", "Lcom/carbit/group/core/socket/broadcast/NameChangedBroadcast;", "nameChangedBroadcast", "Lcom/carbit/group/core/socket/broadcast/NameChangedBroadcast;", "Lcom/carbit/group/core/socket/broadcast/DestinationChangedBroadcast;", "destinationChangedBroadcast", "Lcom/carbit/group/core/socket/broadcast/DestinationChangedBroadcast;", "Lcom/carbit/group/core/socket/broadcast/PasswordChangedBroadcast;", "passwordChangedBroadcast", "Lcom/carbit/group/core/socket/broadcast/PasswordChangedBroadcast;", "Lcom/carbit/group/core/socket/broadcast/ParamsChangedBroadcast;", "paramsChangedBroadcast", "Lcom/carbit/group/core/socket/broadcast/ParamsChangedBroadcast;", "Lcom/carbit/group/core/socket/broadcast/MemberSettingChangedBroadcast;", "memberSettingChanged", "Lcom/carbit/group/core/socket/broadcast/MemberSettingChangedBroadcast;", "Lcom/carbit/group/core/socket/broadcast/MemberJoinedBroadcast;", "memberJoined", "Lcom/carbit/group/core/socket/broadcast/MemberJoinedBroadcast;", "Lcom/carbit/group/core/socket/broadcast/MemberLeftBroadcast;", "memberLeft", "Lcom/carbit/group/core/socket/broadcast/MemberLeftBroadcast;", "Lcom/carbit/group/core/socket/BroadcastCallback;", "callback", "<init>", "(Lcom/carbit/group/core/socket/BroadcastCallback;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1})
public final class BroadcastFactory {

    @NotNull
    private final DestinationChangedBroadcast destinationChangedBroadcast;

    @NotNull
    private final MemberJoinedBroadcast memberJoined;

    @NotNull
    private final MemberLeftBroadcast memberLeft;

    @NotNull
    private final MemberSettingChangedBroadcast memberSettingChanged;

    @NotNull
    private final NameChangedBroadcast nameChangedBroadcast;

    @NotNull
    private final ParamsChangedBroadcast paramsChangedBroadcast;

    @NotNull
    private final PasswordChangedBroadcast passwordChangedBroadcast;

    @NotNull
    private final ReportLocationBroadcast reportLocation;

    public BroadcastFactory(@NotNull BroadcastCallback callback) {
        Intrinsics.j(callback, "callback");
        this.reportLocation = new ReportLocationBroadcast(callback);
        this.nameChangedBroadcast = new NameChangedBroadcast(callback);
        this.destinationChangedBroadcast = new DestinationChangedBroadcast(callback);
        this.passwordChangedBroadcast = new PasswordChangedBroadcast(callback);
        this.paramsChangedBroadcast = new ParamsChangedBroadcast(callback);
        this.memberSettingChanged = new MemberSettingChangedBroadcast(callback);
        this.memberJoined = new MemberJoinedBroadcast(callback);
        this.memberLeft = new MemberLeftBroadcast(callback);
    }

    public final void on(@Nullable e socket) {
        if (socket == null) {
            return;
        }
        socket.e(this.reportLocation.event(), this.reportLocation);
        socket.e(this.nameChangedBroadcast.event(), this.nameChangedBroadcast);
        socket.e(this.destinationChangedBroadcast.event(), this.destinationChangedBroadcast);
        socket.e(this.passwordChangedBroadcast.event(), this.passwordChangedBroadcast);
        socket.e(this.paramsChangedBroadcast.event(), this.paramsChangedBroadcast);
        socket.e(this.memberSettingChanged.event(), this.memberSettingChanged);
        socket.e(this.memberJoined.event(), this.memberJoined);
        socket.e(this.memberLeft.event(), this.memberLeft);
    }
}
