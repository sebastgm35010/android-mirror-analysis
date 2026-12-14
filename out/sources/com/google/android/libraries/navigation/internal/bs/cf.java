package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.cq;
import com.google.android.libraries.navigation.internal.aco.lc;
import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.aco.lx;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cf {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21100j;

    public abstract void A(boolean z6);

    public abstract void B(Boolean bool);

    public abstract void C(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract void D(int i7);

    public final cf E(lc lcVar) {
        return b(com.google.android.libraries.navigation.internal.ht.b.a(lcVar));
    }

    public final cf F(List list) {
        return f(da.c(list).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bs.ce
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return new com.google.android.libraries.navigation.internal.ht.b((lc) obj);
            }
        }).e());
    }

    public final cf G(com.google.android.libraries.navigation.internal.adh.x xVar) {
        return k(xVar.B());
    }

    public final cf H(lx lxVar) {
        return l(com.google.android.libraries.navigation.internal.ht.b.a(lxVar));
    }

    public final cg I() {
        return m();
    }

    public final void J(com.google.android.libraries.navigation.internal.aco.b bVar) {
        a(com.google.android.libraries.navigation.internal.ht.b.a(bVar));
    }

    public final void K(com.google.android.libraries.navigation.internal.acn.t tVar) {
        d(com.google.android.libraries.navigation.internal.ht.b.a(tVar));
    }

    public final void L(cq cqVar) {
        e(com.google.android.libraries.navigation.internal.ht.b.a(cqVar));
    }

    public final void M(com.google.android.libraries.navigation.internal.acv.ab abVar) {
        g(com.google.android.libraries.navigation.internal.ht.b.a(abVar));
    }

    public abstract cf a(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract cf b(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract cf c(lh lhVar);

    public abstract cf d(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract cf e(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract cf f(er erVar);

    public abstract cf g(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract cf h(com.google.android.libraries.geo.mapcore.api.model.r rVar);

    public abstract cf i(er erVar);

    public abstract cf j(byte[] bArr);

    public abstract cf k(byte[] bArr);

    public abstract cf l(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract cg m();

    public abstract void n(com.google.android.libraries.navigation.internal.ht.b bVar);

    public abstract void o(com.google.android.libraries.geo.mapcore.api.model.j jVar);

    public abstract void p(int i7);

    public abstract void q(boolean z6);

    public abstract void r(com.google.android.libraries.navigation.internal.pb.d dVar);

    public abstract void s(com.google.android.libraries.navigation.internal.ht.b bVar);

    @Deprecated
    public abstract void t(com.google.android.libraries.navigation.internal.acn.ar arVar);

    public abstract void u(String str);

    public abstract void v(boolean z6);

    public abstract void w(int i7);

    public abstract void x(String str);

    public abstract void y();

    public abstract void z(String str);
}
