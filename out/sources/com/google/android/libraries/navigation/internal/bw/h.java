package com.google.android.libraries.navigation.internal.bw;

import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.np.s;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bv;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.EnumSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21396a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bw.h");

    public static d O() {
        a aVar = new a();
        aVar.u(be.f21000c);
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        aVar.D(erVar);
        s sVar = s.NORMAL;
        Objects.requireNonNull(sVar);
        aVar.f21334c = sVar;
        aVar.s(e.FIRST_DESTINATION);
        aVar.r(com.google.android.libraries.navigation.internal.ya.a.f39427a);
        aVar.f21335d = new c(EnumSet.allOf(f.class));
        aVar.z(true);
        aVar.x(false);
        aVar.w();
        aVar.q(false);
        aVar.p(false);
        aVar.E(true);
        aVar.j();
        int i8 = aVar.f21340i;
        aVar.f21336e = -1;
        aVar.f21337f = -1;
        aVar.f21332a = true;
        aVar.f21340i = i8 | 30728;
        aVar.m(erVar);
        aVar.A(false);
        aVar.l(new bv(bc.TIME));
        aVar.v(false);
        aVar.B(false);
        int i9 = aVar.f21340i;
        aVar.f21338g = true;
        aVar.f21340i = i9 | 983040;
        aVar.n();
        aVar.F();
        aVar.y(true);
        return aVar;
    }

    public abstract boolean A();

    public abstract boolean B();

    public abstract void C();

    public abstract void D();

    public abstract void E();

    public abstract void F();

    public abstract void G();

    public abstract void H();

    public abstract void I();

    public abstract void J();

    public abstract void K();

    public abstract void L();

    public abstract void M();

    public abstract void N();

    public final bb P() {
        return (bb) l().a();
    }

    public abstract int a();

    public abstract int b();

    public abstract com.google.android.libraries.navigation.internal.bq.f c();

    public abstract be d();

    public abstract bn e();

    public abstract d f();

    public abstract e g();

    public abstract g h();

    public abstract s i();

    public abstract an j();

    public abstract an k();

    public abstract br l();

    public abstract br m();

    public abstract er n();

    public abstract er o();

    public abstract er p();

    public abstract er q();

    public abstract boolean r();

    public abstract boolean s();

    public abstract boolean t();

    public abstract boolean u();

    public abstract boolean v();

    public abstract boolean w();

    public abstract boolean x();

    public abstract boolean y();

    public abstract boolean z();
}
