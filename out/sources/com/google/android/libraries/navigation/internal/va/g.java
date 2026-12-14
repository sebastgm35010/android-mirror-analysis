package com.google.android.libraries.navigation.internal.va;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.bi;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends com.google.android.libraries.navigation.internal.ir.l {
    public g(Class cls, e eVar, ap apVar) {
        super(cls, eVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        final e eVar = (e) this.f26733b;
        final com.google.android.libraries.navigation.internal.dd.f fVar = (com.google.android.libraries.navigation.internal.dd.f) aVar;
        eVar.f37834c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.va.c
            @Override // java.lang.Runnable
            public final void run() {
                e eVar2 = eVar;
                eVar2.f37832a = fVar.f22434a;
                while (!eVar2.f37833b.isEmpty()) {
                    ((bi) eVar2.f37833b.remove()).run();
                }
            }
        });
    }
}
