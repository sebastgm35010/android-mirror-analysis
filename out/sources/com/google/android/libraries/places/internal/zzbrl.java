package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class zzbrl implements zzbts {
    private final zzbts zza;

    public zzbrl(zzbts zzbtsVar) {
        this.zza = zzbtsVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public void zza(zzbue zzbueVar) throws IOException {
        this.zza.zza(zzbueVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public void zzb(boolean z6, int i7, int i8) throws IOException {
        this.zza.zzb(z6, i7, i8);
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public void zzc(int i7, zzbtp zzbtpVar) throws IOException {
        this.zza.zzc(i7, zzbtpVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final int zzd() {
        return this.zza.zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zze() throws IOException {
        this.zza.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzf(boolean z6, int i7, zzbwb zzbwbVar, int i8) throws IOException {
        this.zza.zzf(z6, i7, zzbwbVar, i8);
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzg() throws IOException {
        this.zza.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzh(int i7, zzbtp zzbtpVar, byte[] bArr) throws IOException {
        this.zza.zzh(0, zzbtpVar, bArr);
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzi(zzbue zzbueVar) throws IOException {
        this.zza.zzi(zzbueVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzj(boolean z6, boolean z7, int i7, int i8, List list) throws IOException {
        this.zza.zzj(false, false, i7, 0, list);
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzk(int i7, long j7) throws IOException {
        this.zza.zzk(i7, j7);
    }
}
