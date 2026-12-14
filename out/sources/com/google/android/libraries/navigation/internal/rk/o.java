package com.google.android.libraries.navigation.internal.rk;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class o implements com.google.android.libraries.navigation.internal.rc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f34102a;

    public o(p pVar) {
        this.f34102a = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.d
    public final void a(com.google.android.libraries.navigation.internal.rc.b bVar) {
        com.google.android.libraries.navigation.internal.rc.h hVar = (com.google.android.libraries.navigation.internal.rc.h) bVar;
        boolean z6 = hVar.f33975a == com.google.android.libraries.navigation.internal.rc.m.GUIDING;
        if (z6) {
            com.google.android.libraries.navigation.internal.sn.h hVar2 = hVar.f33976b;
            ar.q(hVar2);
            this.f34102a.f34105b = hVar2.c().f34054b;
            this.f34102a.f34104a = hVar2.b();
        }
        p pVar = this.f34102a;
        if (pVar.f34113j && !z6) {
            pVar.a();
        }
        this.f34102a.f34113j = z6;
    }
}
