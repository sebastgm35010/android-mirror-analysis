package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
final class iy implements ie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iy f40062a = new iy();

    public static final ja g(jb jbVar, Object obj, int i7, ja jaVar) {
        ReferenceQueue referenceQueue = jbVar.f40065g;
        return jaVar == null ? new ja(referenceQueue, obj, i7) : new iz(referenceQueue, obj, i7, jaVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id a(ih ihVar, id idVar, id idVar2) {
        jb jbVar = (jb) ihVar;
        ja jaVar = (ja) idVar;
        ja jaVar2 = (ja) idVar2;
        T t6 = jaVar.get();
        if (t6 == 0 || ih.n(jaVar)) {
            return null;
        }
        ja jaVarG = g(jbVar, t6, jaVar.f40028a, jaVar2);
        jaVarG.f40064b = jaVar.f40064b.b(jbVar.f40066h, jaVarG);
        return jaVarG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id b(ih ihVar, Object obj, int i7, id idVar) {
        return g((jb) ihVar, obj, i7, (ja) idVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* synthetic */ ih c(jg jgVar, int i7) {
        return new jb(jgVar, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij d() {
        return ij.WEAK;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij e() {
        return ij.WEAK;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ void f(ih ihVar, id idVar, Object obj) {
        ja jaVar = (ja) idVar;
        jd jdVar = jaVar.f40064b;
        jaVar.f40064b = new je(((jb) ihVar).f40066h, obj, jaVar);
        jdVar.clear();
    }
}
