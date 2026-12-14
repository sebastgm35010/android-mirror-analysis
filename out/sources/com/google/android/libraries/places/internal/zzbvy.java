package com.google.android.libraries.places.internal;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,331:1\n146#2,11:332\n146#2,11:343\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n*L\n128#1:332,11\n132#1:343,11\n*E\n"})
public final class zzbvy implements zzbws {
    final /* synthetic */ zzbvz zza;
    final /* synthetic */ zzbws zzb;

    zzbvy(zzbvz zzbvzVar, zzbws zzbwsVar) {
        this.zza = zzbvzVar;
        this.zzb = zzbwsVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbws, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        zzbvz zzbvzVar = this.zza;
        try {
            try {
                this.zzb.close();
                Unit unit = Unit.f48771a;
                zzbvw.zza(zzbvz.zza, zzbvzVar);
            } catch (IOException e7) {
                zzbvw.zza(zzbvz.zza, zzbvzVar);
                throw e7;
            }
        } catch (Throwable th) {
            zzbvw.zza(zzbvz.zza, zzbvzVar);
            throw th;
        }
    }

    @NotNull
    public final String toString() {
        return "AsyncTimeout.source(" + this.zzb + ")";
    }

    @Override // com.google.android.libraries.places.internal.zzbws
    public final long zza(@NotNull zzbwb sink, long j7) {
        Intrinsics.j(sink, "sink");
        zzbvz zzbvzVar = this.zza;
        try {
            try {
                long jZza = this.zzb.zza(sink, j7);
                zzbvw.zza(zzbvz.zza, zzbvzVar);
                return jZza;
            } catch (IOException e7) {
                zzbvw.zza(zzbvz.zza, zzbvzVar);
                throw e7;
            }
        } catch (Throwable th) {
            zzbvw.zza(zzbvz.zza, zzbvzVar);
            throw th;
        }
    }
}
