package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;

/* JADX INFO: loaded from: classes4.dex */
class n extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hs f38627d;

    public n(com.google.android.libraries.navigation.internal.zp.l lVar, hq hqVar, hs hsVar, int i7) {
        super(lVar, hqVar, i7);
        this.f38627d = hsVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.o
    public final boolean a(com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        return this.f38627d == bnVar.f21038f && super.a(bnVar);
    }
}
