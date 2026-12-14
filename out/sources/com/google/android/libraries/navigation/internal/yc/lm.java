package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class lm extends lk implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final lk f40138a = new lm();
    private static final long serialVersionUID = 0;

    private lm() {
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ln lnVar = (ln) obj;
        ln lnVar2 = (ln) obj2;
        return cg.f39791b.e(lnVar.f40140b, lnVar2.f40140b).e(lnVar.f40141c, lnVar2.f40141c).a();
    }
}
