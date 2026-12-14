package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsq {
    final /* synthetic */ zzbsu zza;
    private final int zzc;
    private int zzd;
    private int zze;
    private final zzbsp zzf;
    private final zzbwb zzb = new zzbwb();
    private boolean zzg = false;

    zzbsq(zzbsu zzbsuVar, int i7, int i8, zzbsp zzbspVar) {
        this.zza = zzbsuVar;
        this.zzc = i7;
        this.zzd = i8;
        this.zzf = zzbspVar;
    }

    final int zza() {
        return this.zze;
    }

    final int zzb(int i7) {
        if (i7 <= 0 || Integer.MAX_VALUE - i7 >= this.zzd) {
            int i8 = this.zzd + i7;
            this.zzd = i8;
            return i8;
        }
        throw new IllegalArgumentException("Window size overflow for stream: " + this.zzc);
    }

    final int zzc() {
        return Math.max(0, Math.min(this.zzd, (int) this.zzb.zzg())) - this.zze;
    }

    final int zzd() {
        return this.zzd;
    }

    final int zze() {
        return Math.min(this.zzd, this.zza.zzd.zzd);
    }

    final int zzf(int i7, zzbst zzbstVar) {
        int iMin = Math.min(i7, zze());
        int iZzg = 0;
        while (zzk() && iMin > 0) {
            zzbwb zzbwbVar = this.zzb;
            if (iMin >= zzbwbVar.zzg()) {
                iZzg += (int) zzbwbVar.zzg();
                zzj(zzbwbVar, (int) zzbwbVar.zzg(), this.zzg);
            } else {
                iZzg += iMin;
                zzj(zzbwbVar, iMin, false);
            }
            zzbstVar.zza++;
            iMin = Math.min(i7 - iZzg, zze());
        }
        return iZzg;
    }

    final void zzg(int i7) {
        this.zze += i7;
    }

    final void zzh() {
        this.zze = 0;
    }

    final void zzi(zzbwb zzbwbVar, int i7, boolean z6) {
        this.zzb.zzn(zzbwbVar, i7);
        this.zzg |= z6;
    }

    final void zzj(zzbwb zzbwbVar, int i7, boolean z6) {
        do {
            int iMin = Math.min(i7, this.zza.zzb.zzd());
            int i8 = -iMin;
            this.zza.zzd.zzb(i8);
            zzb(i8);
            try {
                boolean z7 = false;
                if (zzbwbVar.zzg() == iMin && z6) {
                    z7 = true;
                }
                this.zza.zzb.zzf(z7, this.zzc, zzbwbVar, iMin);
                this.zzf.zzs(iMin);
                i7 -= iMin;
            } catch (IOException e7) {
                throw new RuntimeException(e7);
            }
        } while (i7 > 0);
    }

    final boolean zzk() {
        return this.zzb.zzg() > 0;
    }
}
