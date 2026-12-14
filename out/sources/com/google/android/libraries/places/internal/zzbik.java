package com.google.android.libraries.places.internal;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbik {
    private final Random zza = new Random();
    private final long zzb;
    private final long zzc;
    private long zzd;

    public zzbik() {
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        this.zzb = nanos;
        this.zzc = TimeUnit.MINUTES.toNanos(2L);
        this.zzd = nanos;
    }

    public final long zza() {
        long j7 = this.zzd;
        double d7 = j7;
        this.zzd = Math.min((long) (1.6d * d7), this.zzc);
        double d8 = 0.2d * d7;
        double d9 = d7 * (-0.2d);
        zzmt.zze(d8 >= d9);
        return j7 + ((long) ((this.zza.nextDouble() * (d8 - d9)) + d9));
    }
}
