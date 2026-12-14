package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzeg extends zzei {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    /* synthetic */ zzeg(byte[] bArr, int i7, int i8, boolean z6, zzef zzefVar) {
        super(null);
        this.zze = Integer.MAX_VALUE;
        this.zzb = bArr;
        this.zzc = 0;
    }

    public final int zza(int i7) throws zzfa {
        int i8 = this.zze;
        this.zze = 0;
        int i9 = this.zzc + this.zzd;
        this.zzc = i9;
        if (i9 > 0) {
            this.zzd = i9;
            this.zzc = i9 - i9;
        } else {
            this.zzd = 0;
        }
        return i8;
    }
}
