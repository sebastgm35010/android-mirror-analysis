package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.ir.l {
    public f(Class cls, c cVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, cVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        c cVar = (c) this.f26733b;
        com.google.android.libraries.navigation.internal.di.p pVar = (com.google.android.libraries.navigation.internal.di.p) aVar;
        cVar.f35023a = pVar.d();
        if (pVar.d() != null) {
            while (!cVar.f35024b.isEmpty()) {
                ((com.google.android.libraries.navigation.internal.ze.bi) cVar.f35024b.remove()).run();
            }
        }
    }
}
