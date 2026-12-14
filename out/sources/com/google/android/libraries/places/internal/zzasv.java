package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzasv extends zzass {
    private final OutputStream zzg;

    zzasv(OutputStream outputStream, int i7) {
        super(i7);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.zzg = outputStream;
    }

    private final void zzH() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    private final void zzI(int i7) throws IOException {
        if (this.zzb - this.zzc < i7) {
            zzH();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzJ() throws IOException {
        if (this.zzc > 0) {
            zzH();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzK(byte b7) throws IOException {
        if (this.zzc == this.zzb) {
            zzH();
        }
        zzc(b7);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzL(int i7, boolean z6) throws IOException {
        zzI(11);
        zzf(i7 << 3);
        zzc(z6 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzM(int i7, zzask zzaskVar) throws IOException {
        zzu((i7 << 3) | 2);
        zzu(zzaskVar.zzd());
        zzaskVar.zzh(this);
    }

    @Override // com.google.android.libraries.places.internal.zzasx, com.google.android.libraries.places.internal.zzarz
    public final void zza(byte[] bArr, int i7, int i8) throws IOException {
        zzr(bArr, 0, i8);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzh(int i7, int i8) throws IOException {
        zzI(14);
        zzf((i7 << 3) | 5);
        zzd(i8);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzi(int i7) throws IOException {
        zzI(4);
        zzd(i7);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzj(int i7, long j7) throws IOException {
        zzI(18);
        zzf((i7 << 3) | 1);
        zze(j7);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzk(long j7) throws IOException {
        zzI(8);
        zze(j7);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzl(int i7, int i8) throws IOException {
        zzI(20);
        zzf(i7 << 3);
        if (i8 >= 0) {
            zzf(i8);
        } else {
            zzg(i8);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzm(int i7) throws IOException {
        if (i7 >= 0) {
            zzu(i7);
        } else {
            zzw(i7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    final void zzn(int i7, zzavf zzavfVar, zzavt zzavtVar) throws IOException {
        zzu((i7 << 3) | 2);
        zzu(((zzart) zzavfVar).zzak(zzavtVar));
        zzavtVar.zzj(zzavfVar, this.zze);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzo(int i7, zzavf zzavfVar) throws IOException {
        zzu(11);
        zzt(2, i7);
        zzu(26);
        zzu(zzavfVar.zzaq());
        zzavfVar.zzaK(this);
        zzu(12);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzp(int i7, zzask zzaskVar) throws IOException {
        zzu(11);
        zzt(2, i7);
        zzM(3, zzaskVar);
        zzu(12);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzq(int i7, String str) throws IOException {
        zzu((i7 << 3) | 2);
        zzx(str);
    }

    public final void zzr(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = this.zzb;
        int i10 = this.zzc;
        int i11 = i9 - i10;
        if (i11 >= i8) {
            System.arraycopy(bArr, 0, this.zza, i10, i8);
            this.zzc += i8;
            this.zzd += i8;
            return;
        }
        System.arraycopy(bArr, 0, this.zza, i10, i11);
        this.zzc = this.zzb;
        this.zzd += i11;
        zzH();
        int i12 = i8 - i11;
        if (i12 <= this.zzb) {
            System.arraycopy(bArr, i11, this.zza, 0, i12);
            this.zzc = i12;
        } else {
            this.zzg.write(bArr, i11, i12);
        }
        this.zzd += i12;
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzs(int i7, int i8) throws IOException {
        zzu((i7 << 3) | i8);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzt(int i7, int i8) throws IOException {
        zzI(20);
        zzf(i7 << 3);
        zzf(i8);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzu(int i7) throws IOException {
        zzI(5);
        zzf(i7);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzv(int i7, long j7) throws IOException {
        zzI(20);
        zzf(i7 << 3);
        zzg(j7);
    }

    @Override // com.google.android.libraries.places.internal.zzasx
    public final void zzw(long j7) throws IOException {
        zzI(10);
        zzg(j7);
    }

    public final void zzx(String str) throws IOException {
        int iZzc;
        try {
            int length = str.length() * 3;
            int iZzB = zzasx.zzB(length);
            int i7 = iZzB + length;
            int i8 = this.zzb;
            if (i7 > i8) {
                byte[] bArr = new byte[length];
                int iZzb = zzaxc.zzb(str, bArr, 0, length);
                zzu(iZzb);
                zzr(bArr, 0, iZzb);
                return;
            }
            if (i7 > i8 - this.zzc) {
                zzH();
            }
            int iZzB2 = zzasx.zzB(str.length());
            int i9 = this.zzc;
            try {
                if (iZzB2 == iZzB) {
                    int i10 = i9 + iZzB2;
                    this.zzc = i10;
                    int iZzb2 = zzaxc.zzb(str, this.zza, i10, this.zzb - i10);
                    this.zzc = i9;
                    iZzc = (iZzb2 - i9) - iZzB2;
                    zzf(iZzc);
                    this.zzc = iZzb2;
                } else {
                    iZzc = zzaxc.zzc(str);
                    zzf(iZzc);
                    this.zzc = zzaxc.zzb(str, this.zza, this.zzc, iZzc);
                }
                this.zzd += iZzc;
            } catch (zzaxb e7) {
                this.zzd -= this.zzc - i9;
                this.zzc = i9;
                throw e7;
            } catch (ArrayIndexOutOfBoundsException e8) {
                throw new zzasu(e8);
            }
        } catch (zzaxb e9) {
            zzF(str, e9);
        }
    }
}
