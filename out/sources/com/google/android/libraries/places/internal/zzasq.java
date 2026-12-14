package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzasq {
    public static final /* synthetic */ int zze = 0;
    private static volatile int zzf = 100;
    int zza;
    final int zzb = zzf;
    int zzc = Integer.MAX_VALUE;
    zzasr zzd;

    /* synthetic */ zzasq(zzasp zzaspVar) {
    }

    public static int zzF(int i7) {
        return (i7 >>> 1) ^ (-(i7 & 1));
    }

    public static long zzH(long j7) {
        return (j7 >>> 1) ^ (-(1 & j7));
    }

    public static zzasq zzI(InputStream inputStream, int i7) {
        return new zzaso(inputStream, 4096, null);
    }

    public static zzasq zzJ(byte[] bArr, int i7, int i8) {
        return zzK(bArr, 0, i8, false);
    }

    static zzasq zzK(byte[] bArr, int i7, int i8, boolean z6) {
        zzasm zzasmVar = new zzasm(bArr, 0, i8, false, null);
        try {
            zzasmVar.zze(i8);
            return zzasmVar;
        } catch (zzauf e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    public abstract void zzA(int i7);

    public abstract boolean zzC() throws IOException;

    public abstract boolean zzD() throws IOException;

    public abstract boolean zzE(int i7) throws IOException;

    public final int zzG(int i7) {
        int i8 = this.zzc;
        this.zzc = Integer.MAX_VALUE;
        return i8;
    }

    public abstract double zzb() throws IOException;

    public abstract float zzc() throws IOException;

    public abstract int zzd();

    public abstract int zze(int i7) throws zzauf;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzk() throws IOException;

    public abstract int zzl() throws IOException;

    public abstract int zzm() throws IOException;

    public abstract int zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract long zzt() throws IOException;

    public abstract long zzu() throws IOException;

    public abstract long zzv() throws IOException;

    public abstract zzask zzw() throws IOException;

    public abstract String zzx() throws IOException;

    public abstract String zzy() throws IOException;

    public abstract void zzz(int i7) throws zzauf;
}
