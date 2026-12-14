package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class ik implements ie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ik f40050a = new ik();

    public static final im g(Object obj, int i7, im imVar) {
        return imVar == null ? new im(obj, i7) : new il(obj, i7, imVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id a(ih ihVar, id idVar, id idVar2) {
        im imVar = (im) idVar;
        im imVarG = g(imVar.f40026a, imVar.f40027b, (im) idVar2);
        imVarG.f40052c = imVar.f40052c;
        return imVarG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id b(ih ihVar, Object obj, int i7, id idVar) {
        return g(obj, i7, (im) idVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* synthetic */ ih c(jg jgVar, int i7) {
        return new in(jgVar, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij d() {
        return ij.STRONG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij e() {
        return ij.STRONG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* synthetic */ void f(ih ihVar, id idVar, Object obj) {
        ((im) idVar).f40052c = obj;
    }
}
