package com.google.android.libraries.navigation.internal.gy;

/* JADX INFO: loaded from: classes4.dex */
public final class ae extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25440e;

    public ae(int i7, Class cls, ac acVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, acVar, apVar);
        this.f25440e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        com.google.android.libraries.navigation.internal.di.z zVarA;
        if (this.f25440e != 0) {
            ac acVar = (ac) this.f26733b;
            com.google.android.libraries.navigation.internal.di.z zVar = (com.google.android.libraries.navigation.internal.di.z) ((com.google.android.libraries.navigation.internal.di.aa) aVar).d();
            if (zVar != null) {
                acVar.c(zVar);
                return;
            }
            return;
        }
        ac acVar2 = (ac) this.f26733b;
        com.google.android.libraries.navigation.internal.di.k kVar = (com.google.android.libraries.navigation.internal.di.k) ((com.google.android.libraries.navigation.internal.di.l) aVar).d();
        if (kVar == null || (zVarA = kVar.a()) == null) {
            return;
        }
        acVar2.c(zVarA);
    }
}
