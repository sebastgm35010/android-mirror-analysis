package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbnx extends zzbeg {
    int zza;
    final int zzb;
    final byte[] zzc;
    int zzd = -1;

    zzbnx(byte[] bArr, int i7, int i8) {
        zzmt.zzf(i7 >= 0, "offset must be >= 0");
        zzmt.zzf(i8 >= 0, "length must be >= 0");
        int i9 = i8 + i7;
        zzmt.zzf(i9 <= 0, "offset + length exceeds array boundary");
        this.zzc = bArr;
        this.zza = i7;
        this.zzb = i9;
    }

    @Override // com.google.android.libraries.places.internal.zzbeg, com.google.android.libraries.places.internal.zzbnv
    public final void zzb() {
        this.zzd = this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbeg, com.google.android.libraries.places.internal.zzbnv
    public final void zzc() {
        int i7 = this.zzd;
        if (i7 == -1) {
            throw new InvalidMarkException();
        }
        this.zza = i7;
    }

    @Override // com.google.android.libraries.places.internal.zzbeg, com.google.android.libraries.places.internal.zzbnv
    public final boolean zzd() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbnv
    public final int zze() {
        zza(1);
        int i7 = this.zza;
        this.zza = i7 + 1;
        return this.zzc[i7] & 255;
    }

    @Override // com.google.android.libraries.places.internal.zzbnv
    public final int zzf() {
        return this.zzb - this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbnv
    public final /* bridge */ /* synthetic */ zzbnv zzg(int i7) {
        zza(i7);
        int i8 = this.zza;
        this.zza = i8 + i7;
        return new zzbnx(this.zzc, i8, i7);
    }

    @Override // com.google.android.libraries.places.internal.zzbnv
    public final void zzi(ByteBuffer byteBuffer) {
        zzmt.zzc(byteBuffer, "dest");
        int iRemaining = byteBuffer.remaining();
        zza(iRemaining);
        byteBuffer.put(this.zzc, this.zza, iRemaining);
        this.zza += iRemaining;
    }

    @Override // com.google.android.libraries.places.internal.zzbnv
    public final void zzj(OutputStream outputStream, int i7) throws IOException {
        zza(i7);
        outputStream.write(this.zzc, this.zza, i7);
        this.zza += i7;
    }

    @Override // com.google.android.libraries.places.internal.zzbnv
    public final void zzk(byte[] bArr, int i7, int i8) {
        System.arraycopy(this.zzc, this.zza, bArr, i7, i8);
        this.zza += i8;
    }

    @Override // com.google.android.libraries.places.internal.zzbnv
    public final void zzl(int i7) {
        zza(i7);
        this.zza += i7;
    }
}
