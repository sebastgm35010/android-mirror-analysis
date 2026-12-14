package com.google.android.libraries.navigation.internal.rk;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.nu.y;
import com.google.android.libraries.navigation.internal.oq.ac;
import com.google.android.libraries.navigation.internal.oq.ad;
import com.google.android.libraries.navigation.internal.oq.ae;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.oq.u;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.ov.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f34099a;

    public k(s sVar) {
        this.f34099a = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void a(y yVar, r rVar, com.google.android.libraries.navigation.internal.ov.k kVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void b(y yVar, r rVar, com.google.android.libraries.navigation.internal.ov.k kVar) {
        yVar.m(2, z.A(rVar.f3765a, rVar.f3766b));
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void c(y yVar, r rVar, com.google.android.libraries.navigation.internal.ov.k kVar) {
        yVar.m(1, z.A(rVar.f3765a, rVar.f3766b));
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void d(com.google.android.libraries.navigation.internal.ov.k kVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void e(com.google.android.libraries.navigation.internal.ov.k kVar) {
        this.f34099a.e(u.f30170a);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void f() {
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void g(com.google.android.libraries.navigation.internal.ov.o oVar, com.google.android.libraries.navigation.internal.ov.k kVar) {
        this.f34099a.h(new ac(oVar));
    }

    @Override // com.google.android.libraries.navigation.internal.ov.l
    public final void h(float f7, boolean z6, com.google.android.libraries.navigation.internal.ov.k kVar) {
        this.f34099a.j(ae.f30152a);
        if (z6) {
            this.f34099a.i(new ad(f7));
        }
    }
}
