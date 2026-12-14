package com.carbit.group.core.socket;

import com.carbit.group.core.socket.notify.DisconnectNotification;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m0.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/carbit/group/core/socket/NotificationFactory;", "", "Lm0/e;", "socket", "", "on", "(Lm0/e;)V", "Lcom/carbit/group/core/socket/notify/DisconnectNotification;", "disconnectNtf", "Lcom/carbit/group/core/socket/notify/DisconnectNotification;", "Lcom/carbit/group/core/socket/NotificationCallback;", "callback", "<init>", "(Lcom/carbit/group/core/socket/NotificationCallback;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1})
public final class NotificationFactory {

    @NotNull
    private final DisconnectNotification disconnectNtf;

    public NotificationFactory(@NotNull NotificationCallback callback) {
        Intrinsics.j(callback, "callback");
        this.disconnectNtf = new DisconnectNotification(callback);
    }

    public final void on(@Nullable e socket) {
    }
}
