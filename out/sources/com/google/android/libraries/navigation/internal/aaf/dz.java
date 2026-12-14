package com.google.android.libraries.navigation.internal.aaf;

import android.os.SystemClock;
import j$.time.Duration;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f6556a = Duration.ofHours(24).toMillis();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f6558c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f6557b = UUID.randomUUID();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f6559d = SystemClock.elapsedRealtime();

    public dz(com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f6558c = bVar;
    }

    public final String a() {
        if (com.google.android.libraries.navigation.internal.aeo.g.f18261a.a().c()) {
            if (SystemClock.elapsedRealtime() - this.f6559d > f6556a) {
                return "over_ttl";
            }
        }
        return this.f6557b.toString();
    }
}
