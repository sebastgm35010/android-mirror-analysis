package com.google.android.apps.gmm.location.navigation;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.google.android.libraries.navigation.internal.ir.l {
    public c(Class cls, b bVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, bVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        com.google.android.libraries.navigation.internal.p002do.i iVar = (com.google.android.libraries.navigation.internal.p002do.i) aVar;
        bf bfVar = ((b) this.f26733b).f2566a;
        if (bfVar != null) {
            com.google.android.libraries.navigation.internal.abt.av avVar = (com.google.android.libraries.navigation.internal.abt.av) com.google.android.libraries.navigation.internal.abt.aw.f10946a.q();
            long millis = TimeUnit.NANOSECONDS.toMillis(iVar.f23074e);
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.aw awVar = (com.google.android.libraries.navigation.internal.abt.aw) avVar.f15117b;
            awVar.f10948b |= 1;
            awVar.f10951e = millis;
            com.google.android.libraries.navigation.internal.abt.e eVar = (com.google.android.libraries.navigation.internal.abt.e) com.google.android.libraries.navigation.internal.abt.f.f11062a.q();
            long j7 = iVar.f23070a;
            if (!eVar.f15117b.G()) {
                eVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar = eVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.f fVar = (com.google.android.libraries.navigation.internal.abt.f) biVar;
            fVar.f11064b |= 1;
            fVar.f11065c = j7;
            long j8 = iVar.f23071b;
            if (!biVar.G()) {
                eVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar2 = eVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.f fVar2 = (com.google.android.libraries.navigation.internal.abt.f) biVar2;
            fVar2.f11064b |= 2;
            fVar2.f11066d = j8;
            double d7 = iVar.f23073d;
            if (!biVar2.G()) {
                eVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar3 = eVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.f fVar3 = (com.google.android.libraries.navigation.internal.abt.f) biVar3;
            fVar3.f11064b |= 4;
            fVar3.f11067e = d7;
            double d8 = iVar.f23072c;
            if (!biVar3.G()) {
                eVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.f fVar4 = (com.google.android.libraries.navigation.internal.abt.f) eVar.f15117b;
            fVar4.f11064b |= 8;
            fVar4.f11068f = d8;
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.aw awVar2 = (com.google.android.libraries.navigation.internal.abt.aw) avVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.f fVar5 = (com.google.android.libraries.navigation.internal.abt.f) eVar.v();
            fVar5.getClass();
            awVar2.f10950d = fVar5;
            awVar2.f10949c = 7;
            bfVar.b((com.google.android.libraries.navigation.internal.abt.aw) avVar.v());
        }
    }
}
