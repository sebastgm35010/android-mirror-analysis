package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzej extends zzel {
    private int zzb;
    private int zzc;
    private int zzd;

    /* synthetic */ zzej(byte[] bArr, int i7, int i8, boolean z6, zzek zzekVar) {
        super(null);
        this.zzd = Integer.MAX_VALUE;
        this.zzb = 0;
    }

    public final int zza(int i7) throws zzfq {
        int i8 = this.zzd;
        this.zzd = 0;
        int i9 = this.zzb + this.zzc;
        this.zzb = i9;
        if (i9 > 0) {
            this.zzc = i9;
            this.zzb = i9 - i9;
        } else {
            this.zzc = 0;
        }
        return i8;
    }
}
