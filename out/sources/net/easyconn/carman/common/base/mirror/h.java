package net.easyconn.carman.common.base.mirror;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h f54488c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f54489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q f54490b;

    private h() {
    }

    private void c(f fVar, Bundle bundle, int i7) {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.m(fVar, bundle, i7);
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.m(fVar, bundle, i7);
        }
    }

    public static h f() {
        if (f54488c == null) {
            synchronized (h.class) {
                try {
                    if (f54488c == null) {
                        f54488c = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54488c;
    }

    public void A(f fVar) {
        B(fVar, null);
    }

    public void B(f fVar, Bundle bundle) {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.O(fVar, bundle);
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.O(fVar, bundle);
        }
    }

    public void C(q qVar) {
        this.f54490b = qVar;
    }

    public void D(q qVar) {
        if (this.f54489a != qVar) {
            this.f54489a = qVar;
        }
    }

    public void E(f fVar, int i7) {
        F(fVar, null, i7);
    }

    public void F(f fVar, Bundle bundle, int i7) {
        c(fVar, bundle, i7);
    }

    public void a(f fVar) {
        b(fVar, null);
    }

    public void b(f fVar, Bundle bundle) {
        c(fVar, bundle, Integer.MAX_VALUE);
    }

    public void d() {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.n();
        }
    }

    public f e(String str) {
        q qVar = this.f54490b;
        if (qVar != null) {
            return qVar.o(str);
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            return qVar2.o(str);
        }
        return null;
    }

    public List g() {
        q qVar = this.f54490b;
        if (qVar != null) {
            return qVar.p();
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            return qVar2.p();
        }
        return null;
    }

    public q h() {
        return this.f54490b;
    }

    public int i() {
        q qVar = this.f54490b;
        if (qVar != null) {
            return qVar.r();
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            return qVar2.r();
        }
        return 0;
    }

    public q j() {
        return this.f54489a;
    }

    public f k() {
        q qVar = this.f54490b;
        if (qVar != null) {
            return qVar.s();
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            return qVar2.s();
        }
        return null;
    }

    public f l() {
        q qVar = this.f54490b;
        if (qVar != null) {
            return qVar.t();
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            return qVar2.t();
        }
        return null;
    }

    public boolean m() {
        q qVar = this.f54490b;
        if (qVar != null) {
            return qVar.B();
        }
        return false;
    }

    public void n() {
        w();
        x();
    }

    public boolean o() {
        q qVar = this.f54489a;
        if (qVar != null) {
            return qVar.B();
        }
        return false;
    }

    public void p() {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.C();
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.C();
        }
    }

    public void q() {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.D();
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.D();
        }
    }

    public void r() {
        q qVar = this.f54489a;
        if (qVar != null) {
            qVar.D();
        }
    }

    public void s(f fVar) {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.E(fVar);
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.E(fVar);
        }
    }

    public void t(String str) {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.F(str);
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.F(str);
        }
    }

    public void u(f fVar) {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.G(fVar);
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.G(fVar);
        }
    }

    public void v() {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.I();
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.I();
        }
    }

    public void w() {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.J();
            this.f54490b = null;
        }
    }

    public void x() {
        q qVar = this.f54489a;
        if (qVar != null) {
            qVar.J();
            this.f54489a = null;
        }
    }

    public void y(f fVar) {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.L(fVar);
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.L(fVar);
        }
    }

    public void z(f fVar, Bundle bundle) {
        q qVar = this.f54490b;
        if (qVar != null) {
            qVar.M(fVar, bundle);
            return;
        }
        q qVar2 = this.f54489a;
        if (qVar2 != null) {
            qVar2.M(fVar, bundle);
        }
    }
}
