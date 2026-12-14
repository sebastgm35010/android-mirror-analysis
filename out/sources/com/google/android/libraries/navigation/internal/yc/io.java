package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class io implements ie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io f40053a = new io();

    public static final iq g(Object obj, int i7, iq iqVar) {
        return iqVar == null ? new iq(obj, i7) : new ip(obj, i7, iqVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id a(ih ihVar, id idVar, id idVar2) {
        ir irVar = (ir) ihVar;
        iq iqVar = (iq) idVar;
        iq iqVar2 = (iq) idVar2;
        if (ih.n(iqVar)) {
            return null;
        }
        iq iqVarG = g(iqVar.f40026a, iqVar.f40027b, iqVar2);
        iqVarG.f40055c = iqVar.f40055c.b(irVar.f40056g, iqVarG);
        return iqVarG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id b(ih ihVar, Object obj, int i7, id idVar) {
        return g(obj, i7, (iq) idVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* synthetic */ ih c(jg jgVar, int i7) {
        return new ir(jgVar, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij d() {
        return ij.STRONG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij e() {
        return ij.WEAK;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ void f(ih ihVar, id idVar, Object obj) {
        iq iqVar = (iq) idVar;
        jd jdVar = iqVar.f40055c;
        iqVar.f40055c = new je(((ir) ihVar).f40056g, obj, iqVar);
        jdVar.clear();
    }
}
