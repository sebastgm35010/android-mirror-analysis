package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes3.dex */
final class zzae extends zzz {
    private final zzag zza;

    zzae(zzag zzagVar, int i7) {
        super(zzagVar.size(), i7);
        this.zza = zzagVar;
    }

    @Override // com.google.android.gms.internal.common.zzz
    protected final Object zza(int i7) {
        return this.zza.get(i7);
    }
}
