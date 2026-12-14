package com.google.android.libraries.places.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,331:1\n146#2,11:332\n146#2,11:343\n146#2,11:354\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n*L\n102#1:332,11\n108#1:343,11\n112#1:354,11\n*E\n"})
public final class zzbvx implements zzbwq {
    final /* synthetic */ zzbvz zza;
    final /* synthetic */ zzbwq zzb;

    zzbvx(zzbvz zzbvzVar, zzbwq zzbwqVar) {
        this.zza = zzbvzVar;
        this.zzb = zzbwqVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbwq, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // com.google.android.libraries.places.internal.zzbwq, java.io.Flushable
    public final void flush() {
        zzbvz zzbvzVar = this.zza;
        try {
            try {
                this.zzb.flush();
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
        return "AsyncTimeout.sink(" + this.zzb + ")";
    }

    @Override // com.google.android.libraries.places.internal.zzbwq
    public final void zzn(@NotNull zzbwb source, long j7) {
        Intrinsics.j(source, "source");
        zzbvv.zzb(source.zzg(), 0L, j7);
        while (true) {
            long j8 = 0;
            if (j7 <= 0) {
                return;
            }
            zzbwn zzbwnVar = source.zza;
            Intrinsics.g(zzbwnVar);
            while (j8 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                j8 += (long) (zzbwnVar.zzd - zzbwnVar.zzc);
                if (j8 >= j7) {
                    j8 = j7;
                    break;
                } else {
                    zzbwnVar = zzbwnVar.zzg;
                    Intrinsics.g(zzbwnVar);
                }
            }
            zzbvz zzbvzVar = this.zza;
            try {
                this.zzb.zzn(source, j8);
                Unit unit = Unit.f48771a;
                zzbvw.zza(zzbvz.zza, zzbvzVar);
                j7 -= j8;
            } catch (IOException e7) {
                throw e7;
            } finally {
                zzbvw.zza(zzbvz.zza, zzbvzVar);
            }
        }
    }
}
