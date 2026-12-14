package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
final class zzbox {
    private final AtomicLong zza = new AtomicLong();

    zzbox() {
    }

    final long zza(long j7) {
        return this.zza.addAndGet(j7);
    }
}
