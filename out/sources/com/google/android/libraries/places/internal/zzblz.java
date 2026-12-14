package com.google.android.libraries.places.internal;

import java.util.Collection;
import java.util.HashSet;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
final class zzblz {
    final Object zza = new Object();

    @GuardedBy("lock")
    Collection zzb = new HashSet();

    @GuardedBy("lock")
    zzbdo zzc;
    final /* synthetic */ zzbma zzd;

    /* synthetic */ zzblz(zzbma zzbmaVar, zzbly zzblyVar) {
        this.zzd = zzbmaVar;
    }
}
