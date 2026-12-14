package com.google.android.libraries.navigation.internal.aer;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f18341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[][] f18342c;

    public ao(List list, c cVar, Object[][] objArr) {
        com.google.android.libraries.navigation.internal.ya.ar.r(list, "addresses are not set");
        this.f18340a = list;
        com.google.android.libraries.navigation.internal.ya.ar.r(cVar, "attrs");
        this.f18341b = cVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(objArr, "customOptions");
        this.f18342c = objArr;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("addrs", this.f18340a);
        akVarB.g("attrs", this.f18341b);
        akVarB.g("customOptions", Arrays.deepToString(this.f18342c));
        return akVarB.toString();
    }
}
