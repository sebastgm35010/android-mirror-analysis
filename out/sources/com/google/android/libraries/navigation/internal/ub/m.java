package com.google.android.libraries.navigation.internal.ub;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ax;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends com.google.android.libraries.navigation.internal.ir.l {
    public m(Class cls, l lVar, ap apVar) {
        super(cls, lVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        l lVar = (l) this.f26733b;
        com.google.android.libraries.navigation.internal.di.o oVarD = ((com.google.android.libraries.navigation.internal.di.p) aVar).d();
        if (oVarD == null) {
            lVar.e();
            return;
        }
        if (!"gmfc".equals(oVarD.f22703a)) {
            lVar.e();
            return;
        }
        if (!oVarD.y() || !oVarD.z()) {
            lVar.e();
            return;
        }
        final double dAbs = Math.abs(oVarD.f22708f);
        double dH = oVarD.h();
        if (dH > 4.0d) {
            lVar.f37311g.d(new c());
        } else if (dAbs - dH <= 0.0d) {
            lVar.f37311g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.ub.e
                @Override // com.google.android.libraries.navigation.internal.ya.ax
                public final void a(Object obj) {
                    ((k) obj).b(0.0f);
                }
            });
        } else {
            lVar.f37311g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.ub.f
                @Override // com.google.android.libraries.navigation.internal.ya.ax
                public final void a(Object obj) {
                    ((k) obj).b((float) dAbs);
                }
            });
        }
    }
}
