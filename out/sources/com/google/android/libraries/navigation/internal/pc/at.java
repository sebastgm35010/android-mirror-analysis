package com.google.android.libraries.navigation.internal.pc;

/* JADX INFO: loaded from: classes4.dex */
public final class at implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31101c;

    public at(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3) {
        this.f31099a = aVar;
        this.f31100b = aVar2;
        this.f31101c = aVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.nv.p pVarA;
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) ((com.google.android.libraries.navigation.internal.ael.g) this.f31099a).f18183a;
        com.google.android.libraries.navigation.internal.ya.an anVar2 = (com.google.android.libraries.navigation.internal.ya.an) this.f31100b.a();
        com.google.android.libraries.navigation.internal.ya.an anVar3 = (com.google.android.libraries.navigation.internal.ya.an) this.f31101c.a();
        if (anVar.g()) {
            pVarA = (com.google.android.libraries.navigation.internal.nv.p) anVar.c();
        } else if (anVar2.g()) {
            pVarA = ((com.google.android.libraries.navigation.internal.nv.o) anVar2.c()).a();
        } else {
            if (!anVar3.g()) {
                throw new IllegalStateException("No MapSettings bound");
            }
            pVarA = ((com.google.android.libraries.navigation.internal.nv.q) anVar3.c()).a();
        }
        com.google.android.libraries.navigation.internal.ael.j.d(pVarA);
        return pVarA;
    }
}
