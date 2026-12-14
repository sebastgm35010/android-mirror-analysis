package com.google.android.libraries.places.internal;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzaso extends zzasq {
    private final InputStream zzf;
    private final byte[] zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    /* synthetic */ zzaso(InputStream inputStream, int i7, zzasn zzasnVar) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        byte[] bArr = zzaud.zzd;
        this.zzf = inputStream;
        this.zzg = new byte[4096];
        this.zzh = 0;
        this.zzj = 0;
        this.zzl = 0;
    }

    private final List zzL(int i7) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i7 > 0) {
            int iMin = Math.min(i7, 4096);
            byte[] bArr = new byte[iMin];
            int i8 = 0;
            while (i8 < iMin) {
                int i9 = this.zzf.read(bArr, i8, iMin - i8);
                if (i9 == -1) {
                    throw zzauf.zzj();
                }
                this.zzl += i9;
                i8 += i9;
            }
            i7 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzM() {
        int i7 = this.zzh + this.zzi;
        this.zzh = i7;
        int i8 = this.zzl + i7;
        int i9 = this.zzm;
        if (i8 <= i9) {
            this.zzi = 0;
            return;
        }
        int i10 = i8 - i9;
        this.zzi = i10;
        this.zzh = i7 - i10;
    }

    private final void zzN(int i7) throws IOException {
        if (zzO(i7)) {
            return;
        }
        if (i7 <= (this.zzc - this.zzl) - this.zzj) {
            throw zzauf.zzj();
        }
        throw zzauf.zzi();
    }

    private final boolean zzO(int i7) throws IOException {
        int i8 = this.zzj;
        int i9 = i8 + i7;
        int i10 = this.zzh;
        if (i9 <= i10) {
            throw new IllegalStateException("refillBuffer() called when " + i7 + " bytes were already available in buffer");
        }
        int i11 = this.zzc;
        int i12 = this.zzl;
        if (i7 > (i11 - i12) - i8 || i12 + i8 + i7 > this.zzm) {
            return false;
        }
        if (i8 > 0) {
            if (i10 > i8) {
                byte[] bArr = this.zzg;
                System.arraycopy(bArr, i8, bArr, 0, i10 - i8);
            }
            i12 = this.zzl + i8;
            this.zzl = i12;
            i10 = this.zzh - i8;
            this.zzh = i10;
            this.zzj = 0;
        }
        try {
            int i13 = this.zzf.read(this.zzg, i10, Math.min(4096 - i10, (this.zzc - i12) - i10));
            if (i13 == 0 || i13 < -1 || i13 > 4096) {
                throw new IllegalStateException(String.valueOf(this.zzf.getClass()) + "#read(byte[]) returned invalid result: " + i13 + "\nThe InputStream implementation is buggy.");
            }
            if (i13 <= 0) {
                return false;
            }
            this.zzh += i13;
            zzM();
            if (this.zzh >= i7) {
                return true;
            }
            return zzO(i7);
        } catch (zzauf e7) {
            e7.zzk();
            throw e7;
        }
    }

    private final byte[] zzP(int i7, boolean z6) throws IOException {
        byte[] bArrZzQ = zzQ(i7);
        if (bArrZzQ != null) {
            return bArrZzQ;
        }
        int i8 = this.zzj;
        int i9 = this.zzh;
        int i10 = i9 - i8;
        this.zzl += i9;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzL = zzL(i7 - i10);
        byte[] bArr = new byte[i7];
        System.arraycopy(this.zzg, i8, bArr, 0, i10);
        for (byte[] bArr2 : listZzL) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i10, length);
            i10 += length;
        }
        return bArr;
    }

    private final byte[] zzQ(int i7) throws IOException {
        if (i7 == 0) {
            return zzaud.zzd;
        }
        int i8 = this.zzl;
        int i9 = this.zzj;
        int i10 = i8 + i9 + i7;
        if (i10 - this.zzc > 0) {
            throw zzauf.zzi();
        }
        int i11 = this.zzm;
        if (i10 > i11) {
            zzB((i11 - i8) - i9);
            throw zzauf.zzj();
        }
        int i12 = this.zzh - i9;
        int i13 = i7 - i12;
        if (i13 >= 4096) {
            try {
                if (i13 > this.zzf.available()) {
                    return null;
                }
            } catch (zzauf e7) {
                e7.zzk();
                throw e7;
            }
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.zzg, this.zzj, bArr, 0, i12);
        this.zzl += this.zzh;
        this.zzj = 0;
        this.zzh = 0;
        while (i12 < i7) {
            try {
                int i14 = this.zzf.read(bArr, i12, i7 - i12);
                if (i14 == -1) {
                    throw zzauf.zzj();
                }
                this.zzl += i14;
                i12 += i14;
            } catch (zzauf e8) {
                e8.zzk();
                throw e8;
            }
        }
        return bArr;
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final void zzA(int i7) {
        this.zzm = i7;
        zzM();
    }

    public final void zzB(int i7) throws IOException {
        int i8 = this.zzh;
        int i9 = this.zzj;
        int i10 = i8 - i9;
        if (i7 <= i10 && i7 >= 0) {
            this.zzj = i9 + i7;
            return;
        }
        if (i7 < 0) {
            throw zzauf.zzf();
        }
        int i11 = this.zzl;
        int i12 = i11 + i9;
        int i13 = this.zzm;
        if (i12 + i7 > i13) {
            zzB((i13 - i11) - i9);
            throw zzauf.zzj();
        }
        this.zzl = i12;
        this.zzh = 0;
        this.zzj = 0;
        while (i10 < i7) {
            try {
                long j7 = i7 - i10;
                try {
                    long jSkip = this.zzf.skip(j7);
                    if (jSkip < 0 || jSkip > j7) {
                        throw new IllegalStateException(String.valueOf(this.zzf.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i10 += (int) jSkip;
                    }
                } catch (zzauf e7) {
                    e7.zzk();
                    throw e7;
                }
            } catch (Throwable th) {
                this.zzl += i10;
                zzM();
                throw th;
            }
        }
        this.zzl += i10;
        zzM();
        if (i10 >= i7) {
            return;
        }
        int i14 = this.zzh;
        int i15 = i14 - this.zzj;
        this.zzj = i14;
        zzN(1);
        while (true) {
            int i16 = i7 - i15;
            int i17 = this.zzh;
            if (i16 <= i17) {
                this.zzj = i16;
                return;
            } else {
                i15 += i17;
                this.zzj = i17;
                zzN(1);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final boolean zzC() throws IOException {
        return this.zzj == this.zzh && !zzO(1);
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final boolean zzD() throws IOException {
        return zzr() != 0;
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final boolean zzE(int i7) throws IOException {
        int iZzm;
        int i8 = i7 & 7;
        int i9 = 0;
        if (i8 == 0) {
            if (this.zzh - this.zzj < 10) {
                while (i9 < 10) {
                    if (zza() < 0) {
                        i9++;
                    }
                }
                throw zzauf.zze();
            }
            while (i9 < 10) {
                byte[] bArr = this.zzg;
                int i10 = this.zzj;
                this.zzj = i10 + 1;
                if (bArr[i10] < 0) {
                    i9++;
                }
            }
            throw zzauf.zze();
            return true;
        }
        if (i8 == 1) {
            zzB(8);
            return true;
        }
        if (i8 == 2) {
            zzB(zzj());
            return true;
        }
        if (i8 != 3) {
            if (i8 == 4) {
                return false;
            }
            if (i8 != 5) {
                throw zzauf.zza();
            }
            zzB(4);
            return true;
        }
        do {
            iZzm = zzm();
            if (iZzm == 0) {
                break;
            }
        } while (zzE(iZzm));
        zzz(((i7 >>> 3) << 3) | 4);
        return true;
    }

    public final byte zza() throws IOException {
        if (this.zzj == this.zzh) {
            zzN(1);
        }
        byte[] bArr = this.zzg;
        int i7 = this.zzj;
        this.zzj = i7 + 1;
        return bArr[i7];
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final double zzb() throws IOException {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final float zzc() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzd() {
        return this.zzl + this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zze(int i7) throws zzauf {
        if (i7 < 0) {
            throw zzauf.zzf();
        }
        int i8 = this.zzl + this.zzj;
        int i9 = this.zzm;
        int i10 = i7 + i8;
        if (i10 > i9) {
            throw zzauf.zzj();
        }
        this.zzm = i10;
        zzM();
        return i9;
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzf() throws IOException {
        return zzj();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzg() throws IOException {
        return zzi();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzh() throws IOException {
        return zzj();
    }

    public final int zzi() throws IOException {
        int i7 = this.zzj;
        if (this.zzh - i7 < 4) {
            zzN(4);
            i7 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i7 + 4;
        int i8 = bArr[i7] & 255;
        int i9 = bArr[i7 + 1] & 255;
        int i10 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i9 << 8) | i8 | (i10 << 16);
    }

    public final int zzj() throws IOException {
        int i7;
        int i8 = this.zzj;
        int i9 = this.zzh;
        if (i9 != i8) {
            byte[] bArr = this.zzg;
            int i10 = i8 + 1;
            byte b7 = bArr[i8];
            if (b7 >= 0) {
                this.zzj = i10;
                return b7;
            }
            if (i9 - i10 >= 9) {
                int i11 = i8 + 2;
                int i12 = (bArr[i10] << 7) ^ b7;
                if (i12 < 0) {
                    i7 = i12 ^ (-128);
                } else {
                    int i13 = i8 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        i7 = i14 ^ 16256;
                    } else {
                        int i15 = i8 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            i7 = (-2080896) ^ i16;
                        } else {
                            i13 = i8 + 5;
                            byte b8 = bArr[i15];
                            int i17 = (i16 ^ (b8 << 28)) ^ 266354560;
                            if (b8 < 0) {
                                i15 = i8 + 6;
                                if (bArr[i13] < 0) {
                                    i13 = i8 + 7;
                                    if (bArr[i15] < 0) {
                                        i15 = i8 + 8;
                                        if (bArr[i13] < 0) {
                                            i13 = i8 + 9;
                                            if (bArr[i15] < 0) {
                                                int i18 = i8 + 10;
                                                if (bArr[i13] >= 0) {
                                                    i11 = i18;
                                                    i7 = i17;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i17;
                            }
                            i7 = i17;
                        }
                        i11 = i15;
                    }
                    i11 = i13;
                }
                this.zzj = i11;
                return i7;
            }
        }
        return (int) zzs();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzk() throws IOException {
        return zzi();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzl() throws IOException {
        return zzasq.zzF(zzj());
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzm() throws IOException {
        if (zzC()) {
            this.zzk = 0;
            return 0;
        }
        int iZzj = zzj();
        this.zzk = iZzj;
        if ((iZzj >>> 3) != 0) {
            return iZzj;
        }
        throw zzauf.zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final int zzn() throws IOException {
        return zzj();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final long zzo() throws IOException {
        return zzq();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final long zzp() throws IOException {
        return zzr();
    }

    public final long zzq() throws IOException {
        int i7 = this.zzj;
        if (this.zzh - i7 < 8) {
            zzN(8);
            i7 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i7 + 8;
        long j7 = bArr[i7];
        long j8 = (((long) bArr[i7 + 1]) & 255) << 8;
        long j9 = bArr[i7 + 2];
        long j10 = bArr[i7 + 3];
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (j7 & 255) | j8 | ((j9 & 255) << 16) | ((j10 & 255) << 24) | ((bArr[i7 + 4] & 255) << 32) | ((bArr[i7 + 5] & 255) << 40) | ((bArr[i7 + 6] & 255) << 48);
    }

    public final long zzr() throws IOException {
        long j7;
        long j8;
        int i7 = this.zzj;
        int i8 = this.zzh;
        if (i8 != i7) {
            byte[] bArr = this.zzg;
            int i9 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 >= 0) {
                this.zzj = i9;
                return b7;
            }
            if (i8 - i9 >= 9) {
                int i10 = i7 + 2;
                int i11 = (bArr[i9] << 7) ^ b7;
                if (i11 < 0) {
                    j7 = i11 ^ (-128);
                } else {
                    int i12 = i7 + 3;
                    int i13 = (bArr[i10] << 14) ^ i11;
                    if (i13 >= 0) {
                        j7 = i13 ^ 16256;
                    } else {
                        int i14 = i7 + 4;
                        int i15 = i13 ^ (bArr[i12] << 21);
                        if (i15 < 0) {
                            long j9 = (-2080896) ^ i15;
                            i10 = i14;
                            j7 = j9;
                        } else {
                            i12 = i7 + 5;
                            long j10 = (((long) bArr[i14]) << 28) ^ ((long) i15);
                            if (j10 >= 0) {
                                j7 = j10 ^ 266354560;
                            } else {
                                i10 = i7 + 6;
                                long j11 = (((long) bArr[i12]) << 35) ^ j10;
                                if (j11 < 0) {
                                    j8 = -34093383808L;
                                } else {
                                    int i16 = i7 + 7;
                                    long j12 = j11 ^ (((long) bArr[i10]) << 42);
                                    if (j12 >= 0) {
                                        j7 = j12 ^ 4363953127296L;
                                    } else {
                                        i10 = i7 + 8;
                                        j11 = j12 ^ (((long) bArr[i16]) << 49);
                                        if (j11 < 0) {
                                            j8 = -558586000294016L;
                                        } else {
                                            i16 = i7 + 9;
                                            long j13 = (j11 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j13 < 0) {
                                                i10 = i7 + 10;
                                                if (bArr[i16] >= 0) {
                                                    j7 = j13;
                                                }
                                            } else {
                                                j7 = j13;
                                            }
                                        }
                                    }
                                    i10 = i16;
                                }
                                j7 = j11 ^ j8;
                            }
                        }
                    }
                    i10 = i12;
                }
                this.zzj = i10;
                return j7;
            }
        }
        return zzs();
    }

    final long zzs() throws IOException {
        long j7 = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte bZza = zza();
            j7 |= ((long) (bZza & Ascii.DEL)) << i7;
            if ((bZza & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                return j7;
            }
        }
        throw zzauf.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final long zzt() throws IOException {
        return zzq();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final long zzu() throws IOException {
        return zzasq.zzH(zzr());
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final long zzv() throws IOException {
        return zzr();
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final zzask zzw() throws IOException {
        int iZzj = zzj();
        int i7 = this.zzh;
        int i8 = this.zzj;
        if (iZzj <= i7 - i8 && iZzj > 0) {
            zzask zzaskVarZzl = zzask.zzl(this.zzg, i8, iZzj);
            this.zzj += iZzj;
            return zzaskVarZzl;
        }
        if (iZzj == 0) {
            return zzask.zzb;
        }
        if (iZzj < 0) {
            throw zzauf.zzf();
        }
        byte[] bArrZzQ = zzQ(iZzj);
        if (bArrZzQ != null) {
            return zzask.zzl(bArrZzQ, 0, bArrZzQ.length);
        }
        int i9 = this.zzj;
        int i10 = this.zzh;
        int i11 = i10 - i9;
        this.zzl += i10;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzL = zzL(iZzj - i11);
        byte[] bArr = new byte[iZzj];
        System.arraycopy(this.zzg, i9, bArr, 0, i11);
        for (byte[] bArr2 : listZzL) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i11, length);
            i11 += length;
        }
        return new zzash(bArr);
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final String zzx() throws IOException {
        int iZzj = zzj();
        if (iZzj > 0) {
            int i7 = this.zzh;
            int i8 = this.zzj;
            if (iZzj <= i7 - i8) {
                String str = new String(this.zzg, i8, iZzj, zzaud.zzb);
                this.zzj += iZzj;
                return str;
            }
        }
        if (iZzj == 0) {
            return "";
        }
        if (iZzj < 0) {
            throw zzauf.zzf();
        }
        if (iZzj > this.zzh) {
            return new String(zzP(iZzj, false), zzaud.zzb);
        }
        zzN(iZzj);
        String str2 = new String(this.zzg, this.zzj, iZzj, zzaud.zzb);
        this.zzj += iZzj;
        return str2;
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final String zzy() throws IOException {
        byte[] bArrZzP;
        int iZzj = zzj();
        int i7 = this.zzj;
        int i8 = this.zzh;
        if (iZzj <= i8 - i7 && iZzj > 0) {
            bArrZzP = this.zzg;
            this.zzj = i7 + iZzj;
        } else {
            if (iZzj == 0) {
                return "";
            }
            if (iZzj < 0) {
                throw zzauf.zzf();
            }
            i7 = 0;
            if (iZzj <= i8) {
                zzN(iZzj);
                bArrZzP = this.zzg;
                this.zzj = iZzj;
            } else {
                bArrZzP = zzP(iZzj, false);
            }
        }
        return zzaxc.zzd(bArrZzP, i7, iZzj);
    }

    @Override // com.google.android.libraries.places.internal.zzasq
    public final void zzz(int i7) throws zzauf {
        if (this.zzk != i7) {
            throw zzauf.zzb();
        }
    }
}
