package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbsu {
    private final zzbsr zza;
    private final zzbts zzb;
    private int zzc;
    private final zzbsq zzd;

    public zzbsu(zzbsr zzbsrVar, zzbts zzbtsVar) {
        this.zza = zzbsrVar;
        zzmt.zzc(zzbtsVar, "frameWriter");
        this.zzb = zzbtsVar;
        this.zzc = 65535;
        this.zzd = new zzbsq(this, 0, 65535, null);
    }

    public final int zza(@Nullable zzbsq zzbsqVar, int i7) {
        if (zzbsqVar == null) {
            int iZzb = this.zzd.zzb(i7);
            zzg();
            return iZzb;
        }
        int iZzb2 = zzbsqVar.zzb(i7);
        zzbst zzbstVar = new zzbst(null);
        zzbsqVar.zzf(zzbsqVar.zze(), zzbstVar);
        if (!zzbstVar.zza()) {
            return iZzb2;
        }
        zzf();
        return iZzb2;
    }

    public final zzbsq zzc(zzbsp zzbspVar, int i7) {
        return new zzbsq(this, i7, this.zzc, zzbspVar);
    }

    public final void zze(boolean z6, zzbsq zzbsqVar, zzbwb zzbwbVar, boolean z7) {
        zzmt.zzc(zzbwbVar, "source");
        int iZze = zzbsqVar.zze();
        boolean zZzk = zzbsqVar.zzk();
        int iZzg = (int) zzbwbVar.zzg();
        if (zZzk || iZze < iZzg) {
            if (!zZzk && iZze > 0) {
                zzbsqVar.zzj(zzbwbVar, iZze, false);
            }
            zzbsqVar.zzi(zzbwbVar, (int) zzbwbVar.zzg(), z6);
        } else {
            zzbsqVar.zzj(zzbwbVar, iZzg, z6);
        }
        if (z7) {
            zzf();
        }
    }

    public final void zzf() {
        try {
            this.zzb.zzg();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public final void zzg() {
        int i7;
        zzbsq[] zzbsqVarArrZzV = this.zza.zzV();
        Collections.shuffle(Arrays.asList(zzbsqVarArrZzV));
        int length = zzbsqVarArrZzV.length;
        int iZzd = this.zzd.zzd();
        while (true) {
            i7 = 0;
            if (length <= 0 || iZzd <= 0) {
                break;
            }
            int iCeil = (int) Math.ceil(iZzd / length);
            for (int i8 = 0; i8 < length && iZzd > 0; i8++) {
                zzbsq zzbsqVar = zzbsqVarArrZzV[i8];
                int iMin = Math.min(iZzd, Math.min(zzbsqVar.zzc(), iCeil));
                if (iMin > 0) {
                    zzbsqVar.zzg(iMin);
                    iZzd -= iMin;
                }
                if (zzbsqVar.zzc() > 0) {
                    zzbsqVarArrZzV[i7] = zzbsqVar;
                    i7++;
                }
            }
            length = i7;
        }
        zzbst zzbstVar = new zzbst(null);
        zzbsq[] zzbsqVarArrZzV2 = this.zza.zzV();
        int length2 = zzbsqVarArrZzV2.length;
        while (i7 < length2) {
            zzbsq zzbsqVar2 = zzbsqVarArrZzV2[i7];
            zzbsqVar2.zzf(zzbsqVar2.zza(), zzbstVar);
            zzbsqVar2.zzh();
            i7++;
        }
        if (zzbstVar.zza()) {
            zzf();
        }
    }

    public final boolean zzh(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Invalid initial window size: " + i7);
        }
        int i8 = i7 - this.zzc;
        this.zzc = i7;
        for (zzbsq zzbsqVar : this.zza.zzV()) {
            zzbsqVar.zzb(i8);
        }
        return i8 > 0;
    }
}
