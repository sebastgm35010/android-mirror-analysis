package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbwh {
    @NotNull
    public static final zzbwc zza(@NotNull zzbwq zzbwqVar) {
        Intrinsics.j(zzbwqVar, "<this>");
        return new zzbwk(zzbwqVar);
    }

    @NotNull
    public static final zzbwd zzb(@NotNull zzbws zzbwsVar) {
        Intrinsics.j(zzbwsVar, "<this>");
        return new zzbwl(zzbwsVar);
    }

    @NotNull
    public static final zzbwq zzc(@NotNull Socket socket) throws IOException {
        int i7 = zzbwi.zza;
        Intrinsics.j(socket, "<this>");
        zzbwr zzbwrVar = new zzbwr(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.i(outputStream, "getOutputStream(...)");
        zzbwj sink = new zzbwj(outputStream, zzbwrVar);
        Intrinsics.j(sink, "sink");
        return new zzbvx(zzbwrVar, sink);
    }

    @NotNull
    public static final zzbws zzd(@NotNull Socket socket) throws IOException {
        int i7 = zzbwi.zza;
        Intrinsics.j(socket, "<this>");
        zzbwr zzbwrVar = new zzbwr(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.i(inputStream, "getInputStream(...)");
        zzbwg source = new zzbwg(inputStream, zzbwrVar);
        Intrinsics.j(source, "source");
        return new zzbvy(zzbwrVar, source);
    }
}
