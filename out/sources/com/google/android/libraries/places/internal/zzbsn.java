package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzbsn implements zzbra {
    private final zzbwb zza;
    private int zzb;
    private int zzc;

    zzbsn(zzbwb zzbwbVar, int i7) {
        this.zza = zzbwbVar;
        this.zzb = i7;
    }

    @Override // com.google.android.libraries.places.internal.zzbra
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbra
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbra
    public final void zzc(byte b7) {
        this.zza.zzm(b7);
        this.zzb--;
        this.zzc++;
    }

    @Override // com.google.android.libraries.places.internal.zzbra
    public final void zzd(byte[] bArr, int i7, int i8) {
        this.zza.zzl(bArr, i7, i8);
        this.zzb -= i8;
        this.zzc += i8;
    }

    final zzbwb zze() {
        return this.zza;
    }
}
