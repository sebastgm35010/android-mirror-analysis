package com.google.android.libraries.places.internal;

import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzbwr extends zzbvz {

    @NotNull
    private final Socket zzd;

    public zzbwr(@NotNull Socket socket) {
        Intrinsics.j(socket, "socket");
        this.zzd = socket;
    }
}
