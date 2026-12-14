package com.google.android.libraries.navigation.internal.ye;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
final class f extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f40271a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f40272b = new AtomicLong(-1);

    static ah b(com.google.android.libraries.navigation.internal.yg.n nVar, u uVar, long j7) {
        if (((e) nVar.d(o.f40278d)) == null) {
            return null;
        }
        f fVar = (f) f40271a.b(uVar, nVar);
        com.google.android.libraries.navigation.internal.ym.b.a(j7 >= 0, "timestamp cannot be negative");
        long j8 = fVar.f40272b.get();
        if (j8 >= 0) {
            throw null;
        }
        fVar.f40272b.compareAndSet(j8, -j7);
        return fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.ah
    public final void a() {
        this.f40272b.set(Math.max(-this.f40272b.get(), 0L));
    }
}
