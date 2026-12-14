package com.google.android.libraries.places.internal;

import java.util.logging.Level;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public final class zzben {
    final /* synthetic */ zzbeo zza;
    private final long zzb;

    /* synthetic */ zzben(zzbeo zzbeoVar, long j7, zzbem zzbemVar) {
        this.zza = zzbeoVar;
        this.zzb = j7;
    }

    public final void zza() {
        zzbeo zzbeoVar = this.zza;
        long j7 = this.zzb;
        long jMax = Math.max(j7 + j7, j7);
        if (zzbeoVar.zzc.compareAndSet(j7, jMax)) {
            zzbeo.zza.logp(Level.WARNING, "io.grpc.internal.AtomicBackoff$State", "backoff", "Increased {0} to {1}", new Object[]{this.zza.zzb, Long.valueOf(jMax)});
        }
    }
}
