package com.google.android.libraries.places.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue.Builder
public abstract class zzka {
    abstract zzka zzb(int i7);

    abstract zzkb zzc();

    public abstract zzka zzd(int i7);

    public final zzkb zze() {
        zzkb zzkbVarZzc = zzc();
        zzmt.zzp(!zzkbVarZzc.zzb().isEmpty(), "Package name must not be empty.");
        return zzkbVarZzc;
    }
}
