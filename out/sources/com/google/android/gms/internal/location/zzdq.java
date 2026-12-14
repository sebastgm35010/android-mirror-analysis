package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes3.dex */
final class zzdq extends zzdo {
    private final zzds zza;

    zzdq(zzds zzdsVar, int i7) {
        super(zzdsVar.size(), i7);
        this.zza = zzdsVar;
    }

    @Override // com.google.android.gms.internal.location.zzdo
    protected final Object zza(int i7) {
        return this.zza.get(i7);
    }
}
