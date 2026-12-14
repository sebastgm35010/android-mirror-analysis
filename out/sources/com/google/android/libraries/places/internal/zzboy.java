package com.google.android.libraries.places.internal;

import java.util.concurrent.Future;
import javax.annotation.CheckForNull;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
final class zzboy {
    final Object zza;

    @GuardedBy("lock")
    Future zzb;

    @GuardedBy("lock")
    boolean zzc;

    zzboy(Object obj) {
        this.zza = obj;
    }

    @CheckForNull
    @GuardedBy("lock")
    final Future zza() {
        this.zzc = true;
        return this.zzb;
    }

    final void zzb(Future future) {
        boolean z6;
        synchronized (this.zza) {
            try {
                z6 = this.zzc;
                if (!z6) {
                    this.zzb = future;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            future.cancel(false);
        }
    }
}
