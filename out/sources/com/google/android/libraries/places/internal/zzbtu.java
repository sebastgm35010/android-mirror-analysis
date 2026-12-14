package com.google.android.libraries.places.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbtu {
    zzbtt[] zza;
    int zzb;
    private final zzbwd zzf;
    private final List zze = new ArrayList();
    int zzc = 0;
    int zzd = 0;
    private int zzg = 4096;
    private int zzh = 4096;

    zzbtu(int i7, int i8, zzbws zzbwsVar) {
        zzbtt[] zzbttVarArr = new zzbtt[8];
        this.zza = zzbttVarArr;
        this.zzb = zzbttVarArr.length - 1;
        this.zzf = zzbwh.zzb(zzbwsVar);
    }

    private final int zzf(int i7) {
        return this.zzb + 1 + i7;
    }

    private final int zzg(int i7) {
        int i8;
        int i9 = 0;
        if (i7 > 0) {
            int length = this.zza.length;
            while (true) {
                length--;
                i8 = this.zzb;
                if (length < i8 || i7 <= 0) {
                    break;
                }
                int i10 = this.zza[length].zzj;
                i7 -= i10;
                this.zzd -= i10;
                this.zzc--;
                i9++;
            }
            zzbtt[] zzbttVarArr = this.zza;
            int i11 = i8 + 1;
            System.arraycopy(zzbttVarArr, i11, zzbttVarArr, i11 + i9, this.zzc);
            this.zzb += i9;
        }
        return i9;
    }

    private final int zzh() throws IOException {
        return this.zzf.zzc() & 255;
    }

    private final zzbwf zzi(int i7) throws IOException {
        if (zzm(i7)) {
            return zzbtw.zzb[i7].zzh;
        }
        int length = zzbtw.zzb.length;
        int iZzf = zzf(i7 - 61);
        if (iZzf >= 0) {
            zzbtt[] zzbttVarArr = this.zza;
            if (iZzf < zzbttVarArr.length) {
                return zzbttVarArr[iZzf].zzh;
            }
        }
        throw new IOException("Header index too large " + (i7 + 1));
    }

    private final void zzj() {
        int i7 = this.zzh;
        int i8 = this.zzd;
        if (i7 < i8) {
            if (i7 == 0) {
                zzk();
            } else {
                zzg(i8 - i7);
            }
        }
    }

    private final void zzk() {
        Arrays.fill(this.zza, (Object) null);
        this.zzb = this.zza.length - 1;
        this.zzc = 0;
        this.zzd = 0;
    }

    private final void zzl(int i7, zzbtt zzbttVar) {
        this.zze.add(zzbttVar);
        int i8 = zzbttVar.zzj;
        int i9 = this.zzh;
        if (i8 > i9) {
            zzk();
            return;
        }
        zzg((this.zzd + i8) - i9);
        int i10 = this.zzc + 1;
        zzbtt[] zzbttVarArr = this.zza;
        int length = zzbttVarArr.length;
        if (i10 > length) {
            zzbtt[] zzbttVarArr2 = new zzbtt[length + length];
            System.arraycopy(zzbttVarArr, 0, zzbttVarArr2, length, length);
            this.zzb = this.zza.length - 1;
            this.zza = zzbttVarArr2;
        }
        int i11 = this.zzb;
        this.zzb = i11 - 1;
        this.zza[i11] = zzbttVar;
        this.zzc++;
        this.zzd += i8;
    }

    private static final boolean zzm(int i7) {
        if (i7 < 0) {
            return false;
        }
        int length = zzbtw.zzb.length;
        return i7 <= 60;
    }

    final int zza(int i7, int i8) throws IOException {
        int i9 = i7 & i8;
        if (i9 < i8) {
            return i9;
        }
        int i10 = 0;
        while (true) {
            int iZzh = zzh();
            if ((iZzh & 128) == 0) {
                return i8 + (iZzh << i10);
            }
            i8 += (iZzh & 127) << i10;
            i10 += 7;
        }
    }

    public final List zzb() {
        ArrayList arrayList = new ArrayList(this.zze);
        this.zze.clear();
        return arrayList;
    }

    final zzbwf zzc() throws IOException {
        int iZzh = zzh();
        int i7 = iZzh & 128;
        long jZza = zza(iZzh, 127);
        if (i7 != 128) {
            return this.zzf.zzy(jZza);
        }
        zzbwd zzbwdVar = this.zzf;
        zzbud zzbudVarZza = zzbud.zza();
        zzbwl zzbwlVar = (zzbwl) zzbwdVar;
        zzbwlVar.zzD(jZza);
        byte[] bArrZzb = zzbudVarZza.zzb(zzbwlVar.zzb.zzH(jZza));
        zzbwe zzbweVar = zzbwf.zza;
        return zzbwe.zzb(bArrZzb);
    }

    final void zzd(int i7) {
        this.zzg = i7;
        this.zzh = i7;
        zzj();
    }

    final void zze() throws IOException {
        while (true) {
            zzbwl zzbwlVar = (zzbwl) this.zzf;
            if (zzbwlVar.zzc) {
                throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            zzbwb zzbwbVar = zzbwlVar.zzb;
            if (zzbwbVar.zzG() && zzbwlVar.zza.zza(zzbwbVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return;
            }
            byte bZzc = this.zzf.zzc();
            int i7 = bZzc & 255;
            if (i7 == 128) {
                throw new IOException("index == 0");
            }
            if ((bZzc & UnsignedBytes.MAX_POWER_OF_TWO) == 128) {
                int iZza = zza(i7, 127);
                int i8 = iZza - 1;
                if (!zzm(i8)) {
                    int length = zzbtw.zzb.length;
                    int iZzf = zzf(iZza - 62);
                    if (iZzf >= 0) {
                        zzbtt[] zzbttVarArr = this.zza;
                        if (iZzf <= zzbttVarArr.length - 1) {
                            this.zze.add(zzbttVarArr[iZzf]);
                        }
                    }
                    throw new IOException("Header index too large " + iZza);
                }
                this.zze.add(zzbtw.zzb[i8]);
            } else if (i7 == 64) {
                zzbwf zzbwfVarZzc = zzc();
                zzbtw.zzc(zzbwfVarZzc);
                zzl(-1, new zzbtt(zzbwfVarZzc, zzc()));
            } else if ((bZzc & SignedBytes.MAX_POWER_OF_TWO) == 64) {
                zzl(-1, new zzbtt(zzi(zza(i7, 63) - 1), zzc()));
            } else if ((bZzc & 32) == 32) {
                int iZza2 = zza(i7, 31);
                this.zzh = iZza2;
                if (iZza2 < 0 || iZza2 > this.zzg) {
                    throw new IOException("Invalid dynamic table size update " + iZza2);
                }
                zzj();
            } else if (i7 == 16 || i7 == 0) {
                zzbwf zzbwfVarZzc2 = zzc();
                zzbtw.zzc(zzbwfVarZzc2);
                this.zze.add(new zzbtt(zzbwfVarZzc2, zzc()));
            } else {
                this.zze.add(new zzbtt(zzi(zza(i7, 15) - 1), zzc()));
            }
        }
    }
}
