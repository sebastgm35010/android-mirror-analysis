package com.google.android.libraries.navigation.internal.to;

import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36701e;

    public k(int i7, Class cls, j jVar, ap apVar) {
        super(cls, jVar, apVar);
        this.f36701e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (this.f36701e != 0) {
            j.d(((j) this.f26733b).f36692a);
            return;
        }
        j jVar = (j) this.f26733b;
        com.google.android.libraries.navigation.internal.rw.e eVar = (com.google.android.libraries.navigation.internal.rw.e) aVar;
        if (j.d(jVar.f36692a)) {
            p pVar = ((o) jVar.f36695d).f36705a;
            com.google.android.libraries.navigation.internal.rw.f fVar = eVar.f34820a;
            if (pVar.f36707b.f29384u.i()) {
                return;
            }
            pVar.f36708c.b(((com.google.android.libraries.navigation.internal.rw.n) eVar.f34820a).f34825a);
            pVar.f36713h.d();
        }
    }
}
