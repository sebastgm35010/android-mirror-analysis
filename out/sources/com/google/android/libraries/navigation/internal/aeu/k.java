package com.google.android.libraries.navigation.internal.aeu;

import com.google.android.exoplayer2.C;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class k extends am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f18847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f18848b = new AtomicInteger(C.RATE_UNSET_INT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.aer.cl f18849c;

    public k(t tVar, String str) {
        this.f18847a = tVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "authority");
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.am, com.google.android.libraries.navigation.internal.aeu.db
    public final void c(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        com.google.android.libraries.navigation.internal.ya.ar.r(clVar, "status");
        synchronized (this) {
            try {
                if (this.f18848b.get() < 0) {
                    this.f18849c = clVar;
                    this.f18848b.addAndGet(Integer.MAX_VALUE);
                    if (this.f18848b.get() != 0) {
                        return;
                    }
                    super.c(clVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.am
    protected final t d() {
        return this.f18847a;
    }
}
