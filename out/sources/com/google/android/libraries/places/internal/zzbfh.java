package com.google.android.libraries.places.internal;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
final class zzbfh extends zzaym {
    private final zzbfi zza;
    private final zzbqt zzb;

    zzbfh(zzbfi zzbfiVar, zzbqt zzbqtVar) {
        zzmt.zzc(zzbfiVar, "tracer");
        this.zza = zzbfiVar;
        zzmt.zzc(zzbqtVar, "time");
        this.zzb = zzbqtVar;
    }

    private static Level zzc(int i7) {
        int i8 = i7 - 1;
        if (i8 != 1) {
            return (i8 == 2 || i8 == 3) ? Level.FINE : Level.FINEST;
        }
        return Level.FINER;
    }

    private final boolean zzd(int i7) {
        if (i7 == 1) {
            return false;
        }
        this.zza.zzd();
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzaym
    public final void zza(int i7, String str) {
        zzbap zzbapVarZza = this.zza.zza();
        Level levelZzc = zzc(i7);
        if (zzbfi.zza.isLoggable(levelZzc)) {
            zzbfi.zzb(zzbapVarZza, levelZzc, str);
        }
        zzd(i7);
    }

    @Override // com.google.android.libraries.places.internal.zzaym
    public final void zzb(int i7, String str, Object... objArr) {
        Level levelZzc = zzc(i7);
        zzd(i7);
        zza(i7, zzbfi.zza.isLoggable(levelZzc) ? MessageFormat.format(str, objArr) : null);
    }
}
