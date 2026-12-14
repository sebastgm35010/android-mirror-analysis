package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o {
    public abstract p a();

    public abstract void b(long j7);

    public abstract void c(int i7);

    public abstract void d(int i7);

    public abstract void e(s sVar);

    public abstract void f(com.google.android.libraries.geo.mapcore.api.model.r rVar);

    public final p g() {
        p pVarA = a();
        b bVar = (b) pVarA;
        int iOrdinal = bVar.f29405a.ordinal();
        if (iOrdinal == 4) {
            ar.r(null, "Missing icon for custom icon pin");
        } else if (iOrdinal == 6) {
            int iIntValue = bVar.f29407c.intValue();
            int i7 = p.f29445g;
            ar.l(iIntValue != i7, "Missing layout named style for named style pin");
            ar.l(bVar.f29406b.intValue() != i7, "Missing icon named style for named style pin");
        }
        if (bVar.f29408d > 0) {
            ar.l(bVar.f29409e.intValue() != p.f29445g, "Missing area named style for named style imprecision circle");
        }
        return pVarA;
    }
}
