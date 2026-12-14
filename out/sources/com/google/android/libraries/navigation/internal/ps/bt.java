package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ik;
import com.google.android.libraries.navigation.internal.ace.il;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bt {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final bt f32579p = u().A();

    public static bs u() {
        l lVar = new l();
        lVar.t(0);
        lVar.x(bm.f32539a);
        lVar.r(0);
        lVar.s(0);
        lVar.q(2130706432);
        lVar.p(0.0f);
        lVar.v(0.0f);
        lVar.w(0.0f);
        lVar.m(0);
        lVar.n(0);
        lVar.l(0);
        lVar.o(0.0f);
        int i7 = er.f39868d;
        lVar.y(lr.f40142a);
        lVar.z(ik.f12314a);
        lVar.k(false);
        lVar.u(false);
        return lVar;
    }

    public static bt v(il ilVar) {
        int i7;
        float f7 = ilVar.f12323e;
        float f8 = ilVar.f12332n;
        float f9 = ilVar.f12333o;
        if ((ilVar.f12321c & 128) == 0 || (i7 = ilVar.f12330l) == 0) {
            i7 = ilVar.f12329k;
        }
        boolean z6 = true;
        if (ilVar.f12336r.size() <= 0 && ilVar.f12337s.size() <= 0) {
            z6 = false;
        }
        er erVarO = er.o(new com.google.android.libraries.navigation.internal.adh.bs(ilVar.f12328j, il.f12318a));
        int i8 = ilVar.f12331m;
        if (i8 == 0) {
            i8 = 2130706432;
        }
        bs bsVarU = u();
        bsVarU.t(ilVar.f12324f);
        bsVarU.x(new bm(ilVar.f12322d, f7 / 8.0f, new int[0], 0.0f));
        bsVarU.r(ilVar.f12329k);
        bsVarU.s(i7);
        bsVarU.q(i8);
        bsVarU.p(f8 / 8.0f);
        int iB = ik.b(ilVar.f12334p);
        if (iB == 0) {
            iB = ik.f12314a;
        }
        bsVarU.z(iB);
        bsVarU.k(ilVar.f12335q);
        bsVarU.v(ilVar.f12338t);
        bsVarU.w(ilVar.f12339u);
        bsVarU.y(erVarO);
        bsVarU.m(ilVar.f12325g);
        bsVarU.n(ilVar.f12327i);
        bsVarU.l(ilVar.f12326h);
        bsVarU.o(f9 / 8.0f);
        bsVarU.u(z6);
        return bsVarU.A();
    }

    public abstract float a();

    public abstract float b();

    public abstract float c();

    public abstract float d();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract bm l();

    public abstract er m();

    public abstract boolean n();

    public abstract boolean o();

    public abstract int p();

    public final float q() {
        return Math.max(b() - j(), 0.0f);
    }

    public final float r() {
        return b() + j();
    }

    public final float s() {
        return Math.max(b() - i(), 0.0f);
    }

    public final float t() {
        return b() + i();
    }
}
