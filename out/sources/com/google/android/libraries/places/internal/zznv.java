package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zznv extends zzni {
    private final zznx zza;

    zznv(zznx zznxVar, int i7) {
        super(zznxVar.size(), i7);
        this.zza = zznxVar;
    }

    @Override // com.google.android.libraries.places.internal.zzni
    protected final Object zza(int i7) {
        return this.zza.get(i7);
    }
}
