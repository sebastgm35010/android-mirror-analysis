package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzbuc {
    private final zzbuc[] zza;
    private final int zzb;
    private final int zzc;

    zzbuc() {
        this.zza = new zzbuc[256];
        this.zzb = 0;
        this.zzc = 0;
    }

    zzbuc(int i7, int i8) {
        this.zza = null;
        this.zzb = i7;
        int i9 = i8 & 7;
        this.zzc = i9 == 0 ? 8 : i9;
    }
}
