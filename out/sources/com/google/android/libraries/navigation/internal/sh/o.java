package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class o implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q f35529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p f35530b;

    public o(q qVar, p pVar) {
        this.f35529a = qVar;
        this.f35530b = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        ap.NAVIGATION_INTERNAL.f();
        Boolean bool = (Boolean) mVar.c();
        ar.q(bool);
        if (!bool.booleanValue()) {
            this.f35529a.h(true);
            this.f35529a.d();
        } else {
            q qVar = this.f35529a;
            if (qVar.f35537a == null) {
                qVar.f(this.f35530b);
            }
            this.f35529a.g(this.f35530b);
        }
    }
}
