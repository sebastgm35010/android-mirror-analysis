package com.google.android.libraries.navigation.internal.ij;

import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ze.ac;

/* JADX INFO: loaded from: classes4.dex */
final class g implements n, com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f26375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26376b;

    public g(o oVar, com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f26375a = oVar;
        this.f26376b = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        com.google.android.libraries.navigation.internal.fz.h hVar = (com.google.android.libraries.navigation.internal.fz.h) mVar.c();
        synchronized (this.f26375a.f26404i) {
            try {
                if (am.a(this.f26375a.f26407l, hVar)) {
                    return;
                }
                this.f26375a.f26407l = hVar;
                hVar.e();
                this.f26375a.c(0L, f.ACCOUNT_CHANGE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ij.n
    public final void b() {
        ((com.google.android.libraries.navigation.internal.dq.c) this.f26376b.a()).d().e(this, ac.INSTANCE);
    }

    @Override // com.google.android.libraries.navigation.internal.ij.n
    public final void c() {
        ((com.google.android.libraries.navigation.internal.dq.c) this.f26376b.a()).d().h(this);
    }
}
