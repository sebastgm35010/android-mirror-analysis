package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class gf extends fs {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Comparator f39933e;

    public gf(Comparator comparator) {
        com.google.android.libraries.navigation.internal.ya.ar.q(comparator);
        this.f39933e = comparator;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fs, com.google.android.libraries.navigation.internal.yc.ee, com.google.android.libraries.navigation.internal.yc.ef
    public final /* synthetic */ void c(Object obj) {
        super.c(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fs
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ fs c(Object obj) {
        super.c(obj);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fs
    public final /* synthetic */ fs h(fs fsVar) {
        super.h(fsVar);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fs
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final gh i() {
        gh ghVarV = gh.v(this.f39933e, this.f39852b, this.f39851a);
        this.f39852b = ghVarV.size();
        this.f39853c = true;
        return ghVarV;
    }

    public final void n(Object obj) {
        super.c(obj);
    }

    public final void o(Object... objArr) {
        super.j(objArr);
    }
}
