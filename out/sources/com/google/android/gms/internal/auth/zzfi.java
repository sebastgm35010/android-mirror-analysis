package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzfi extends zzfk {
    /* synthetic */ zzfi(zzfh zzfhVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    final void zza(Object obj, long j7) {
        ((zzey) zzhi.zzf(obj, j7)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    final void zzb(Object obj, Object obj2, long j7) {
        zzey zzeyVarZzd = (zzey) zzhi.zzf(obj, j7);
        zzey zzeyVar = (zzey) zzhi.zzf(obj2, j7);
        int size = zzeyVarZzd.size();
        int size2 = zzeyVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzeyVarZzd.zzc()) {
                zzeyVarZzd = zzeyVarZzd.zzd(size2 + size);
            }
            zzeyVarZzd.addAll(zzeyVar);
        }
        if (size > 0) {
            zzeyVar = zzeyVarZzd;
        }
        zzhi.zzp(obj, j7, zzeyVar);
    }

    private zzfi() {
        super(null);
    }
}
