package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbtv {
    zzbtt[] zza;
    int zzb;
    private final zzbwb zzc;
    private int zzd;
    private int zze;

    zzbtv(int i7, boolean z6, zzbwb zzbwbVar) {
        zzbtt[] zzbttVarArr = new zzbtt[8];
        this.zza = zzbttVarArr;
        this.zzd = zzbttVarArr.length - 1;
        this.zzc = zzbwbVar;
    }

    private final void zzd(zzbtt zzbttVar) {
        int i7;
        int i8 = zzbttVar.zzj;
        if (i8 > 4096) {
            Arrays.fill(this.zza, (Object) null);
            this.zzd = this.zza.length - 1;
            this.zzb = 0;
            this.zze = 0;
            return;
        }
        int i9 = (this.zze + i8) - 4096;
        if (i9 > 0) {
            int length = this.zza.length - 1;
            int i10 = 0;
            while (true) {
                i7 = this.zzd;
                if (length < i7 || i9 <= 0) {
                    break;
                }
                int i11 = this.zza[length].zzj;
                i9 -= i11;
                this.zze -= i11;
                this.zzb--;
                i10++;
                length--;
            }
            zzbtt[] zzbttVarArr = this.zza;
            int i12 = i7 + 1;
            System.arraycopy(zzbttVarArr, i12, zzbttVarArr, i12 + i10, this.zzb);
            this.zzd += i10;
        }
        int i13 = this.zzb + 1;
        zzbtt[] zzbttVarArr2 = this.zza;
        int length2 = zzbttVarArr2.length;
        if (i13 > length2) {
            zzbtt[] zzbttVarArr3 = new zzbtt[length2 + length2];
            System.arraycopy(zzbttVarArr2, 0, zzbttVarArr3, length2, length2);
            this.zzd = this.zza.length - 1;
            this.zza = zzbttVarArr3;
        }
        int i14 = this.zzd;
        this.zzd = i14 - 1;
        this.zza[i14] = zzbttVar;
        this.zzb++;
        this.zze += i8;
    }

    final void zza(zzbwf zzbwfVar) throws IOException {
        zzc(zzbwfVar.zzc(), 127, 0);
        this.zzc.zzk(zzbwfVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    final void zzb(List list) throws IOException {
        int i7;
        int i8;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            zzbtt zzbttVar = (zzbtt) list.get(i9);
            zzbwf zzbwfVarZzg = zzbttVar.zzh.zzg();
            zzbwf zzbwfVar = zzbttVar.zzi;
            Integer num = (Integer) zzbtw.zzc.get(zzbwfVarZzg);
            if (num != null) {
                int iIntValue = num.intValue();
                i8 = iIntValue + 1;
                if (i8 < 2 || i8 > 7) {
                    i7 = i8;
                    i8 = -1;
                } else if (zzbtw.zzb[iIntValue].zzi.equals(zzbwfVar)) {
                    i7 = i8;
                } else if (zzbtw.zzb[i8].zzi.equals(zzbwfVar)) {
                    i8 = iIntValue + 2;
                    i7 = i8;
                } else {
                    i7 = i8;
                    i8 = -1;
                }
            } else {
                i7 = -1;
                i8 = -1;
            }
            if (i8 == -1) {
                int i10 = this.zzd;
                while (true) {
                    i10++;
                    zzbtt[] zzbttVarArr = this.zza;
                    if (i10 >= zzbttVarArr.length) {
                        i8 = -1;
                        break;
                    }
                    if (zzbttVarArr[i10].zzh.equals(zzbwfVarZzg)) {
                        if (this.zza[i10].zzi.equals(zzbwfVar)) {
                            int i11 = i10 - this.zzd;
                            int length = zzbtw.zzb.length;
                            i8 = i11 + 61;
                            break;
                        } else if (i7 == -1) {
                            int i12 = i10 - this.zzd;
                            int length2 = zzbtw.zzb.length;
                            i7 = i12 + 61;
                        }
                    }
                }
            }
            if (i8 != -1) {
                zzc(i8, 127, 128);
            } else if (i7 == -1) {
                this.zzc.zzm(64);
                zza(zzbwfVarZzg);
                zza(zzbwfVar);
                zzd(zzbttVar);
            } else if (!zzbwfVarZzg.zzm(zzbtw.zza) || zzbtt.zze.equals(zzbwfVarZzg)) {
                zzc(i7, 63, 64);
                zza(zzbwfVar);
                zzd(zzbttVar);
            } else {
                zzc(i7, 15, 0);
                zza(zzbwfVar);
            }
        }
    }

    final void zzc(int i7, int i8, int i9) throws IOException {
        if (i7 < i8) {
            this.zzc.zzm(i7 | i9);
            return;
        }
        this.zzc.zzm(i9 | i8);
        int i10 = i7 - i8;
        while (i10 >= 128) {
            this.zzc.zzm(128 | (i10 & 127));
            i10 >>>= 7;
        }
        this.zzc.zzm(i10);
    }
}
