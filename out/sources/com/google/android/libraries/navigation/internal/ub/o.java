package com.google.android.libraries.navigation.internal.ub;

import com.google.android.libraries.navigation.SpeedAlertSeverity;
import com.google.android.libraries.navigation.environment.co;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
final class o implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q f37317a;

    public o(q qVar) {
        this.f37317a = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void a() {
        this.f37317a.f37333o = true;
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void b(float f7) {
        q qVar;
        int i7;
        q qVar2 = this.f37317a;
        r rVar = qVar2.f37323e;
        bm.a aVar = qVar2.f37325g;
        bm.a aVar2 = bm.a.KILOMETERS;
        int i8 = qVar2.f37327i;
        co coVar = (co) rVar;
        Float f8 = (Float) coVar.f5876a.get(SpeedAlertSeverity.MINOR);
        boolean zG = coVar.f5877b.g();
        float f9 = f7 * (aVar == aVar2 ? 3.6f : 2.2369363f);
        if (zG && f8 != null) {
            float fA = com.google.android.libraries.navigation.internal.wg.n.a(f8.floatValue(), i8);
            if (i8 != -1 && !coVar.f5878c.g() && f9 >= fA) {
                coVar.f5878c = an.i(Long.valueOf(coVar.f5879d.c()));
            } else if (coVar.f5878c.g() && (f9 < fA || i8 == -1)) {
                coVar.f5878c = com.google.android.libraries.navigation.internal.ya.a.f39427a;
            }
        }
        int i9 = (int) f9;
        q qVar3 = this.f37317a;
        if (i9 == qVar3.f37328j) {
            return;
        }
        if (qVar3.f37343y.o().booleanValue() && this.f37317a.f37343y.k().booleanValue() && (((i7 = (qVar = this.f37317a).f37328j) < 100 && i9 >= 100) || (i7 >= 100 && i9 < 100))) {
            qVar.f37335q = true;
        }
        q qVar4 = this.f37317a;
        qVar4.f37328j = i9;
        qVar4.f37324f.b();
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void c() {
        q qVar = this.f37317a;
        ((co) qVar.f37323e).f5878c = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        if (qVar.f37328j == -1) {
            return;
        }
        if (qVar.f37343y.o().booleanValue() && this.f37317a.f37343y.k().booleanValue()) {
            q qVar2 = this.f37317a;
            if (qVar2.f37328j >= 100) {
                qVar2.f37335q = true;
            }
        }
        q qVar3 = this.f37317a;
        qVar3.f37328j = -1;
        qVar3.f37324f.b();
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void d(al alVar) {
        this.f37317a.f37326h = alVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void e(int i7) {
        q qVar = this.f37317a;
        int i8 = qVar.f37344z;
        if (i8 == 0) {
            throw null;
        }
        if (i8 == i7) {
            return;
        }
        qVar.f37344z = i7;
        qVar.a();
        this.f37317a.f37324f.b();
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void f(int i7, bm.a aVar) {
        boolean z6 = false;
        if (aVar != null && !this.f37317a.f37325g.equals(aVar)) {
            this.f37317a.f37325g = aVar;
            z6 = true;
        }
        q qVar = this.f37317a;
        if (qVar.f37327i != i7) {
            qVar.f37327i = i7;
        } else if (!z6) {
            return;
        }
        if (i7 == -1) {
            qVar.a();
            this.f37317a.b();
            return;
        }
        qVar.f37324f.c();
        this.f37317a.a();
        this.f37317a.b();
        this.f37317a.f37324f.b();
        this.f37317a.f37324f.a();
    }
}
