package com.google.android.libraries.navigation.internal.tx;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yc.fv;

/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f36975a;

    public f(g gVar) {
        this.f36975a = gVar;
    }

    public final void a(com.google.android.libraries.navigation.internal.sp.b bVar) {
        boolean z6 = !bVar.f36023d;
        g gVar = this.f36975a;
        if (z6) {
            gVar.i();
            gVar.b(null);
        } else {
            if (gVar.f36979d || !gVar.f36980e) {
                return;
            }
            gVar.f36979d = true;
            gVar.f36983h.c(gVar.f36978c, gVar.f36976a);
            com.google.android.libraries.navigation.internal.ir.e eVar = gVar.f36977b;
            d dVar = gVar.f36982g;
            fv fvVar = new fv();
            fvVar.b(com.google.android.libraries.navigation.internal.rw.m.class, new h(com.google.android.libraries.navigation.internal.rw.m.class, dVar, ap.UI_THREAD));
            eVar.c(dVar, fvVar.a());
        }
    }
}
