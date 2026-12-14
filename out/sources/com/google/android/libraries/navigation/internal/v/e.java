package com.google.android.libraries.navigation.internal.v;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.nu.y;
import com.google.android.libraries.navigation.internal.oq.ac;
import com.google.android.libraries.navigation.internal.oq.ad;
import com.google.android.libraries.navigation.internal.oq.ae;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.oq.u;
import com.google.android.libraries.navigation.internal.ov.k;
import com.google.android.libraries.navigation.internal.ov.o;
import com.google.android.libraries.navigation.internal.ya.ax;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.libraries.navigation.internal.ov.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f37827a;

    public e(s sVar) {
        this.f37827a = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void a(y yVar, r rVar, k kVar) {
        d(kVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void b(y yVar, r rVar, k kVar) {
        kVar.a();
        super.b(yVar, rVar, kVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void c(y yVar, r rVar, k kVar) {
        kVar.a();
        super.c(yVar, rVar, kVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void d(k kVar) {
        kVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void e(k kVar) {
        kVar.a();
        this.f37827a.e(u.f30170a);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void f() {
        this.f37827a.f30162b.d(new ax() { // from class: com.google.android.libraries.navigation.internal.oq.g
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((m) obj).a();
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void g(o oVar, k kVar) {
        kVar.a();
        this.f37827a.h(new ac(oVar));
    }

    @Override // com.google.android.libraries.navigation.internal.ov.a, com.google.android.libraries.navigation.internal.ov.l
    public final void h(float f7, boolean z6, k kVar) {
        kVar.a();
        this.f37827a.j(ae.f30152a);
        if (z6) {
            this.f37827a.i(new ad(f7));
        }
    }
}
