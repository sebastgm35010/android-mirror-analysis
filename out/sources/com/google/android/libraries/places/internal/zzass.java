package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzass extends zzasx {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    zzass(int i7) {
        super(null);
        if (i7 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i7, 20)];
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final int zzb() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    final void zzc(byte b7) {
        int i7 = this.zzc;
        this.zzc = i7 + 1;
        this.zza[i7] = b7;
        this.zzd++;
    }

    final void zzd(int i7) {
        int i8 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i8] = (byte) (i7 & 255);
        bArr[i8 + 1] = (byte) ((i7 >> 8) & 255);
        bArr[i8 + 2] = (byte) ((i7 >> 16) & 255);
        this.zzc = i8 + 4;
        bArr[i8 + 3] = (byte) ((i7 >> 24) & 255);
        this.zzd += 4;
    }

    final void zze(long j7) {
        int i7 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i7] = (byte) (j7 & 255);
        bArr[i7 + 1] = (byte) ((j7 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((j7 >> 16) & 255);
        bArr[i7 + 3] = (byte) (255 & (j7 >> 24));
        bArr[i7 + 4] = (byte) (((int) (j7 >> 32)) & 255);
        bArr[i7 + 5] = (byte) (((int) (j7 >> 40)) & 255);
        bArr[i7 + 6] = (byte) (((int) (j7 >> 48)) & 255);
        this.zzc = i7 + 8;
        bArr[i7 + 7] = (byte) (((int) (j7 >> 56)) & 255);
        this.zzd += 8;
    }

    final void zzf(int i7) {
        if (!zzasx.zzb) {
            while ((i7 & (-128)) != 0) {
                byte[] bArr = this.zza;
                int i8 = this.zzc;
                this.zzc = i8 + 1;
                bArr[i8] = (byte) ((i7 | 128) & 255);
                this.zzd++;
                i7 >>>= 7;
            }
            byte[] bArr2 = this.zza;
            int i9 = this.zzc;
            this.zzc = i9 + 1;
            bArr2[i9] = (byte) i7;
            this.zzd++;
            return;
        }
        long j7 = this.zzc;
        while ((i7 & (-128)) != 0) {
            byte[] bArr3 = this.zza;
            int i10 = this.zzc;
            this.zzc = i10 + 1;
            zzawx.zzn(bArr3, i10, (byte) ((i7 | 128) & 255));
            i7 >>>= 7;
        }
        byte[] bArr4 = this.zza;
        int i11 = this.zzc;
        this.zzc = i11 + 1;
        zzawx.zzn(bArr4, i11, (byte) i7);
        this.zzd += (int) (((long) this.zzc) - j7);
    }

    final void zzg(long j7) {
        if (zzasx.zzb) {
            long j8 = this.zzc;
            while (true) {
                int i7 = (int) j7;
                if ((j7 & (-128)) == 0) {
                    byte[] bArr = this.zza;
                    int i8 = this.zzc;
                    this.zzc = i8 + 1;
                    zzawx.zzn(bArr, i8, (byte) i7);
                    this.zzd += (int) (((long) this.zzc) - j8);
                    return;
                }
                byte[] bArr2 = this.zza;
                int i9 = this.zzc;
                this.zzc = i9 + 1;
                zzawx.zzn(bArr2, i9, (byte) ((i7 | 128) & 255));
                j7 >>>= 7;
            }
        } else {
            while (true) {
                int i10 = (int) j7;
                if ((j7 & (-128)) == 0) {
                    byte[] bArr3 = this.zza;
                    int i11 = this.zzc;
                    this.zzc = i11 + 1;
                    bArr3[i11] = (byte) i10;
                    this.zzd++;
                    return;
                }
                byte[] bArr4 = this.zza;
                int i12 = this.zzc;
                this.zzc = i12 + 1;
                bArr4[i12] = (byte) ((i10 | 128) & 255);
                this.zzd++;
                j7 >>>= 7;
            }
        }
    }
}
