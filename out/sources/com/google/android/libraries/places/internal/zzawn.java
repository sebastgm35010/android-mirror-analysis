package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzawn {
    zzawn() {
    }

    abstract int zza(Object obj);

    abstract int zzb(Object obj);

    abstract Object zzc(Object obj);

    abstract Object zzd(Object obj);

    abstract Object zze(Object obj, Object obj2);

    abstract Object zzf();

    abstract Object zzg(Object obj);

    abstract void zzh(Object obj, int i7, int i8);

    abstract void zzi(Object obj, int i7, long j7);

    abstract void zzj(Object obj, int i7, Object obj2);

    abstract void zzk(Object obj, int i7, zzask zzaskVar);

    abstract void zzl(Object obj, int i7, long j7);

    abstract void zzm(Object obj);

    abstract void zzn(Object obj, Object obj2);

    abstract void zzo(Object obj, Object obj2);

    final boolean zzp(Object obj, zzavs zzavsVar) throws IOException {
        int iZzd = zzavsVar.zzd();
        int i7 = iZzd >>> 3;
        int i8 = iZzd & 7;
        if (i8 == 0) {
            zzl(obj, i7, zzavsVar.zzl());
            return true;
        }
        if (i8 == 1) {
            zzi(obj, i7, zzavsVar.zzk());
            return true;
        }
        if (i8 == 2) {
            zzk(obj, i7, zzavsVar.zzp());
            return true;
        }
        if (i8 != 3) {
            if (i8 == 4) {
                return false;
            }
            if (i8 != 5) {
                throw zzauf.zza();
            }
            zzh(obj, i7, zzavsVar.zzf());
            return true;
        }
        Object objZzf = zzf();
        int i9 = i7 << 3;
        while (zzavsVar.zzc() != Integer.MAX_VALUE && zzp(objZzf, zzavsVar)) {
        }
        if ((4 | i9) != zzavsVar.zzd()) {
            throw zzauf.zzb();
        }
        zzg(objZzf);
        zzj(obj, i7, objZzf);
        return true;
    }

    abstract boolean zzq(zzavs zzavsVar);

    abstract void zzr(Object obj, zzasy zzasyVar) throws IOException;

    abstract void zzs(Object obj, zzasy zzasyVar) throws IOException;
}
