package com.google.android.libraries.navigation.internal.tz;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.sn.u;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aa<T extends com.google.android.libraries.navigation.internal.sn.u> extends y<T> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f37029x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final z f37030y;

    protected aa(com.google.android.libraries.navigation.internal.sn.u uVar, Context context, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.rp.d dVar2, com.google.android.libraries.navigation.internal.rr.h hVar, Resources resources, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, long j7, com.google.android.libraries.navigation.internal.cq.a aVar) {
        super(uVar, context, eVar, dVar, dVar2, hVar, resources, bVar, nVar, hVar2, blVar, executor, j7, aVar);
        this.f37030y = new z(this);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public synchronized void b() {
        try {
            if (((com.google.android.libraries.navigation.internal.sn.u) this.f37200a).f35918a != 1) {
                e(false);
            } else {
                this.f37029x = true;
                com.google.android.libraries.navigation.internal.ir.e eVar = this.f37202c;
                z zVar = this.f37030y;
                fv fvVar = new fv();
                fvVar.b(com.google.android.libraries.navigation.internal.rw.m.class, new ab(com.google.android.libraries.navigation.internal.rw.m.class, zVar, ap.UI_THREAD));
                eVar.c(zVar, fvVar.a());
            }
            super.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public synchronized void c() {
        try {
            if (this.f37029x) {
                this.f37029x = false;
                ab.c(this.f37202c, this.f37030y);
            }
            super.c();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e(boolean z6) {
        com.google.android.libraries.navigation.internal.sn.u uVar = (com.google.android.libraries.navigation.internal.sn.u) this.f37200a;
        int i7 = uVar.f35918a;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i8 == 1) {
            com.google.android.libraries.navigation.internal.sn.t tVarF = uVar.f();
            this.f37216q = com.google.android.libraries.navigation.internal.ju.ab.c(tVarF.f35916b);
            m mVarX = X();
            mVarX.f37177f = com.google.android.libraries.navigation.internal.ju.ab.c(tVarF.f35917c);
            I(mVarX.a());
            this.f37212m = this.f37206g.getString(tVarF.f35915a);
            M(com.google.android.libraries.navigation.internal.aj.e.b(com.google.android.libraries.navigation.internal.f.d.f24248r, com.google.android.libraries.navigation.internal.f.d.f24249s));
            this.f37219u = 5000L;
        } else if (i8 == 2) {
            g();
        }
        if (z6 && !this.f37218s.i()) {
            S();
        }
        cy.a(this);
    }

    protected abstract void g();

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public Boolean t() {
        return Boolean.valueOf(((com.google.android.libraries.navigation.internal.sn.u) this.f37200a).f35918a == 1);
    }
}
