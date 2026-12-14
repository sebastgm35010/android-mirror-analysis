package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
final class iu implements ie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iu f40058a = new iu();

    public static final iw g(ix ixVar, Object obj, int i7, iw iwVar) {
        ReferenceQueue referenceQueue = ixVar.f40061g;
        return iwVar == null ? new iw(referenceQueue, obj, i7) : new iv(referenceQueue, obj, i7, iwVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id a(ih ihVar, id idVar, id idVar2) {
        ix ixVar = (ix) ihVar;
        iw iwVar = (iw) idVar;
        iw iwVar2 = (iw) idVar2;
        T t6 = iwVar.get();
        if (t6 == 0) {
            return null;
        }
        iw iwVarG = g(ixVar, t6, iwVar.f40028a, iwVar2);
        iwVarG.f40060b = iwVar.f40060b;
        return iwVarG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* bridge */ /* synthetic */ id b(ih ihVar, Object obj, int i7, id idVar) {
        return g((ix) ihVar, obj, i7, (iw) idVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* synthetic */ ih c(jg jgVar, int i7) {
        return new ix(jgVar, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij d() {
        return ij.WEAK;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final ij e() {
        return ij.STRONG;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ie
    public final /* synthetic */ void f(ih ihVar, id idVar, Object obj) {
        ((iw) idVar).f40060b = obj;
    }
}
