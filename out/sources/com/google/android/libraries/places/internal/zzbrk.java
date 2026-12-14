package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
final class zzbrk implements zzbts {
    private static final Logger zza = Logger.getLogger(zzbsf.class.getName());
    private final zzbrj zzb;
    private final zzbts zzc;
    private final zzbsi zzd = new zzbsi(Level.FINE, zzbsf.class);

    zzbrk(zzbrj zzbrjVar, zzbts zzbtsVar) {
        this.zzb = zzbrjVar;
        this.zzc = zzbtsVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zzc.close();
        } catch (IOException e7) {
            zza.logp(e7.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "io.grpc.okhttp.ExceptionHandlingFrameWriter", "close", "Failed closing connection", (Throwable) e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zza(zzbue zzbueVar) {
        this.zzd.zzi(2);
        try {
            this.zzc.zza(zzbueVar);
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzb(boolean z6, int i7, int i8) {
        long j7 = (((long) i7) << 32) | (((long) i8) & 4294967295L);
        if (z6) {
            this.zzd.zze(2, j7);
        } else {
            this.zzd.zzd(2, j7);
        }
        try {
            this.zzc.zzb(z6, i7, i8);
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzc(int i7, zzbtp zzbtpVar) {
        this.zzd.zzg(2, i7, zzbtpVar);
        try {
            this.zzc.zzc(i7, zzbtpVar);
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final int zzd() {
        return this.zzc.zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zze() {
        try {
            this.zzc.zze();
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzf(boolean z6, int i7, zzbwb zzbwbVar, int i8) {
        this.zzd.zza(2, i7, zzbwbVar, i8, z6);
        try {
            this.zzc.zzf(z6, i7, zzbwbVar, i8);
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzg() {
        try {
            this.zzc.zzg();
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzh(int i7, zzbtp zzbtpVar, byte[] bArr) {
        zzbwe zzbweVar = zzbwf.zza;
        this.zzd.zzb(2, 0, zzbtpVar, zzbwe.zzb(bArr));
        try {
            this.zzc.zzh(0, zzbtpVar, bArr);
            this.zzc.zzg();
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzi(zzbue zzbueVar) {
        this.zzd.zzh(2, zzbueVar);
        try {
            this.zzc.zzi(zzbueVar);
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzj(boolean z6, boolean z7, int i7, int i8, List list) {
        try {
            this.zzc.zzj(false, false, i7, 0, list);
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final void zzk(int i7, long j7) {
        this.zzd.zzj(2, i7, j7);
        try {
            this.zzc.zzk(i7, j7);
        } catch (IOException e7) {
            this.zzb.zzb(e7);
        }
    }
}
