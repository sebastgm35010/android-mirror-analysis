package com.google.android.libraries.navigation.internal.xt;

import android.os.StrictMode;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f39385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f39386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicLong f39387c;

    static {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            f39385a = new n(UUID.randomUUID(), new SecureRandom().nextLong());
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public n(UUID uuid, long j7) {
        this.f39386b = uuid;
        this.f39387c = new AtomicLong((j7 ^ 25214903917L) & 281474976710655L);
    }

    final long a() {
        long j7;
        long j8;
        long j9;
        do {
            j7 = this.f39387c.get();
            j8 = ((j7 * 25214903917L) + 11) & 281474976710655L;
            j9 = ((25214903917L * j8) + 11) & 281474976710655L;
        } while (!this.f39387c.compareAndSet(j7, j9));
        return (((long) ((int) (j8 >>> 16))) << 32) + ((long) ((int) (j9 >>> 16)));
    }

    public final UUID b() {
        return new UUID((a() & (-61441)) ^ this.f39386b.getMostSignificantBits(), (a() >>> 2) ^ this.f39386b.getLeastSignificantBits());
    }
}
