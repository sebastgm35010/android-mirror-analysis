package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbms extends OutputStream {
    final /* synthetic */ zzbmw zza;
    private final List zzb = new ArrayList();
    private zzbra zzc;

    /* synthetic */ zzbms(zzbmw zzbmwVar, zzbmr zzbmrVar) {
        this.zza = zzbmwVar;
    }

    static /* bridge */ /* synthetic */ int zza(zzbms zzbmsVar) {
        Iterator it = zzbmsVar.zzb.iterator();
        int iZza = 0;
        while (it.hasNext()) {
            iZza += ((zzbra) it.next()).zza();
        }
        return iZza;
    }

    @Override // java.io.OutputStream
    public final void write(int i7) throws IOException {
        zzbra zzbraVar = this.zzc;
        byte b7 = (byte) i7;
        if (zzbraVar == null || zzbraVar.zzb() <= 0) {
            write(new byte[]{b7}, 0, 1);
        } else {
            zzbraVar.zzc(b7);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i8) {
        if (this.zzc == null) {
            zzbra zzbraVarZza = this.zza.zzg.zza(i8);
            this.zzc = zzbraVarZza;
            this.zzb.add(zzbraVarZza);
        }
        while (i8 > 0) {
            int iMin = Math.min(i8, this.zzc.zzb());
            if (iMin == 0) {
                int iZza = this.zzc.zza();
                zzbra zzbraVarZza2 = this.zza.zzg.zza(Math.max(i8, iZza + iZza));
                this.zzc = zzbraVarZza2;
                this.zzb.add(zzbraVarZza2);
            } else {
                this.zzc.zzd(bArr, i7, iMin);
                i7 += iMin;
                i8 -= iMin;
            }
        }
    }
}
