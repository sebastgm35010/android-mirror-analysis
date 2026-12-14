package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35051e;

    public j(int i7, Class cls, h hVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, hVar, apVar);
        this.f35051e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        com.google.android.libraries.navigation.internal.di.o oVarC;
        switch (this.f35051e) {
            case 0:
                ((h) this.f26733b).f35034f.e(((com.google.android.libraries.navigation.internal.dd.d) aVar).f22431a);
                return;
            case 1:
                com.google.android.libraries.navigation.internal.rw.e eVar = (com.google.android.libraries.navigation.internal.rw.e) aVar;
                if (((h) this.f26733b).f()) {
                    return;
                }
                com.google.android.libraries.navigation.internal.rw.f fVar = eVar.f34820a;
                return;
            case 2:
                h hVar = (h) this.f26733b;
                com.google.android.libraries.navigation.internal.rw.j jVar = (com.google.android.libraries.navigation.internal.rw.j) aVar;
                if (hVar.f35034f.l()) {
                    com.google.android.libraries.navigation.internal.rl.h hVar2 = jVar.f34823a;
                    hVar.e(null);
                    return;
                }
                return;
            case 3:
                ((h) this.f26733b).f35033e.f34950a.d();
                return;
            case 4:
                h hVar3 = (h) this.f26733b;
                com.google.android.libraries.navigation.internal.rl.h hVar4 = (com.google.android.libraries.navigation.internal.rl.h) aVar;
                if (hVar3.f35034f.l() && hVar4.g()) {
                    hVar3.e(hVar4);
                    return;
                }
                return;
            case 5:
                if (((h) this.f26733b).f35034f.l()) {
                    throw null;
                }
                return;
            case 6:
                h hVar5 = (h) this.f26733b;
                com.google.android.libraries.navigation.internal.rw.p pVar = (com.google.android.libraries.navigation.internal.rw.p) aVar;
                boolean z6 = hVar5.f35035g.t().f10253c;
                if (hVar5.f()) {
                    return;
                }
                hVar5.f35032d.a(hVar5.f35031c, pVar.f34828a).f();
                return;
            case 7:
                h hVar6 = (h) this.f26733b;
                com.google.android.libraries.navigation.internal.rx.e eVar2 = (com.google.android.libraries.navigation.internal.rx.e) aVar;
                if (!hVar6.f35034f.l() || (oVarC = hVar6.f35034f.c()) == null) {
                    return;
                }
                hVar6.f35033e.a(new com.google.android.libraries.navigation.internal.sn.v(oVarC, eVar2.e(), null));
                hVar6.f35030b.n(com.google.android.libraries.navigation.internal.hi.y.bK, true);
                return;
            default:
                ((h) this.f26733b).f35033e.a(((com.google.android.libraries.navigation.internal.rw.i) aVar).f34822a);
                return;
        }
    }
}
