package com.google.android.libraries.places.internal;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzbmp extends FilterInputStream implements InputStreamRetargetInterface {
    private final int zza;
    private final zzbqo zzb;
    private long zzc;
    private long zzd;
    private long zze;

    zzbmp(InputStream inputStream, int i7, zzbqo zzbqoVar) {
        super(inputStream);
        this.zze = -1L;
        this.zza = i7;
        this.zzb = zzbqoVar;
    }

    private final void zza() {
        long j7 = this.zzd;
        long j8 = this.zzc;
        if (j7 > j8) {
            this.zzb.zzg(j7 - j8);
            this.zzc = this.zzd;
        }
    }

    private final void zzb() {
        long j7 = this.zzd;
        int i7 = this.zza;
        if (j7 <= i7) {
            return;
        }
        throw new zzbdq(zzbdo.zzj.zzg("Decompressed gRPC message exceeds maximum size " + i7), null);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i7) {
        ((FilterInputStream) this).in.mark(i7);
        this.zze = this.zzd;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i7 = ((FilterInputStream) this).in.read();
        if (i7 != -1) {
            this.zzd++;
        }
        zzb();
        zza();
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.zze == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.zzd = this.zze;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j7) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j7);
        this.zzd += jSkip;
        zzb();
        zza();
        return jSkip;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = ((FilterInputStream) this).in.read(bArr, i7, i8);
        if (i9 != -1) {
            this.zzd += (long) i9;
        }
        zzb();
        zza();
        return i9;
    }
}
