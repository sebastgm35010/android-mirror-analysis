package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzawo {
    private static final zzawo zza = new zzawo(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzawo(int i7, int[] iArr, Object[] objArr, boolean z6) {
        this.zze = -1;
        this.zzb = i7;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z6;
    }

    public static zzawo zzc() {
        return zza;
    }

    static zzawo zze(zzawo zzawoVar, zzawo zzawoVar2) {
        int i7 = zzawoVar.zzb + zzawoVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzawoVar.zzc, i7);
        System.arraycopy(zzawoVar2.zzc, 0, iArrCopyOf, zzawoVar.zzb, zzawoVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzawoVar.zzd, i7);
        System.arraycopy(zzawoVar2.zzd, 0, objArrCopyOf, zzawoVar.zzb, zzawoVar2.zzb);
        return new zzawo(i7, iArrCopyOf, objArrCopyOf, true);
    }

    static zzawo zzf() {
        return new zzawo(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i7) {
        int[] iArr = this.zzc;
        if (i7 > iArr.length) {
            int i8 = this.zzb;
            int i9 = i8 + (i8 / 2);
            if (i9 >= i7) {
                i7 = i9;
            }
            if (i7 < 8) {
                i7 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i7);
            this.zzd = Arrays.copyOf(this.zzd, i7);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzawo)) {
            return false;
        }
        zzawo zzawoVar = (zzawo) obj;
        int i7 = this.zzb;
        if (i7 == zzawoVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzawoVar.zzc;
            for (int i8 = 0; i8 < i7; i8++) {
                if (iArr[i8] == iArr2[i8]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzawoVar.zzd;
            int i9 = this.zzb;
            for (int i10 = 0; i10 < i9; i10++) {
                if (objArr[i10].equals(objArr2[i10])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.zzb;
        int i8 = i7 + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i7; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = ((i8 * 31) + i9) * 31;
        Object[] objArr = this.zzd;
        int i12 = this.zzb;
        for (int i13 = 0; i13 < i12; i13++) {
            iHashCode = (iHashCode * 31) + objArr[i13].hashCode();
        }
        return i11 + iHashCode;
    }

    public final int zza() {
        int iZzB;
        int iZzC;
        int iZzB2;
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            int i10 = this.zzc[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 == 1) {
                    ((Long) this.zzd[i9]).longValue();
                    iZzB2 = zzasx.zzB(i11 << 3) + 8;
                } else if (i12 == 2) {
                    int i13 = i11 << 3;
                    zzask zzaskVar = (zzask) this.zzd[i9];
                    int iZzB3 = zzasx.zzB(i13);
                    int iZzd = zzaskVar.zzd();
                    iZzB2 = iZzB3 + zzasx.zzB(iZzd) + iZzd;
                } else if (i12 == 3) {
                    int iZzB4 = zzasx.zzB(i11 << 3);
                    iZzB = iZzB4 + iZzB4;
                    iZzC = ((zzawo) this.zzd[i9]).zza();
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException(zzauf.zza());
                    }
                    ((Integer) this.zzd[i9]).intValue();
                    iZzB2 = zzasx.zzB(i11 << 3) + 4;
                }
                i8 += iZzB2;
            } else {
                int i14 = i11 << 3;
                long jLongValue = ((Long) this.zzd[i9]).longValue();
                iZzB = zzasx.zzB(i14);
                iZzC = zzasx.zzC(jLongValue);
            }
            iZzB2 = iZzB + iZzC;
            i8 += iZzB2;
        }
        this.zze = i8;
        return i8;
    }

    public final int zzb() {
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int iZzB = 0;
        for (int i8 = 0; i8 < this.zzb; i8++) {
            int i9 = this.zzc[i8] >>> 3;
            zzask zzaskVar = (zzask) this.zzd[i8];
            int iZzB2 = zzasx.zzB(8);
            int iZzB3 = zzasx.zzB(16) + zzasx.zzB(i9);
            int iZzB4 = zzasx.zzB(24);
            int iZzd = zzaskVar.zzd();
            iZzB += iZzB2 + iZzB2 + iZzB3 + iZzB4 + zzasx.zzB(iZzd) + iZzd;
        }
        this.zze = iZzB;
        return iZzB;
    }

    final zzawo zzd(zzawo zzawoVar) {
        if (zzawoVar.equals(zza)) {
            return this;
        }
        zzg();
        int i7 = this.zzb + zzawoVar.zzb;
        zzm(i7);
        System.arraycopy(zzawoVar.zzc, 0, this.zzc, this.zzb, zzawoVar.zzb);
        System.arraycopy(zzawoVar.zzd, 0, this.zzd, this.zzb, zzawoVar.zzb);
        this.zzb = i7;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    final void zzi(StringBuilder sb, int i7) {
        for (int i8 = 0; i8 < this.zzb; i8++) {
            zzavh.zzb(sb, i7, String.valueOf(this.zzc[i8] >>> 3), this.zzd[i8]);
        }
    }

    final void zzj(int i7, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i8 = this.zzb;
        iArr[i8] = i7;
        this.zzd[i8] = obj;
        this.zzb = i8 + 1;
    }

    final void zzk(zzasy zzasyVar) throws IOException {
        for (int i7 = 0; i7 < this.zzb; i7++) {
            zzasyVar.zzw(this.zzc[i7] >>> 3, this.zzd[i7]);
        }
    }

    public final void zzl(zzasy zzasyVar) throws IOException {
        if (this.zzb != 0) {
            for (int i7 = 0; i7 < this.zzb; i7++) {
                int i8 = this.zzc[i7];
                Object obj = this.zzd[i7];
                int i9 = i8 & 7;
                int i10 = i8 >>> 3;
                if (i9 == 0) {
                    zzasyVar.zzt(i10, ((Long) obj).longValue());
                } else if (i9 == 1) {
                    zzasyVar.zzm(i10, ((Long) obj).longValue());
                } else if (i9 == 2) {
                    zzasyVar.zzd(i10, (zzask) obj);
                } else if (i9 == 3) {
                    zzasyVar.zzF(i10);
                    ((zzawo) obj).zzl(zzasyVar);
                    zzasyVar.zzh(i10);
                } else {
                    if (i9 != 5) {
                        throw new RuntimeException(zzauf.zza());
                    }
                    zzasyVar.zzk(i10, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzawo() {
        this(0, new int[8], new Object[8], true);
    }
}
