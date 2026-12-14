package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbue {
    private int zza;
    private final int[] zzb = new int[10];

    public final int zza(int i7) {
        return this.zzb[i7];
    }

    final int zzb() {
        if ((this.zza & 2) != 0) {
            return this.zzb[1];
        }
        return -1;
    }

    final int zzc(int i7) {
        return (this.zza & 32) != 0 ? this.zzb[5] : i7;
    }

    final int zzd() {
        return Integer.bitCount(this.zza);
    }

    public final zzbue zze(int i7, int i8, int i9) {
        if (i7 >= 10) {
            return this;
        }
        this.zza = (1 << i7) | this.zza;
        this.zzb[i7] = i9;
        return this;
    }

    public final boolean zzf(int i7) {
        return ((1 << i7) & this.zza) != 0;
    }
}
