package com.google.android.libraries.navigation.internal.sf;

import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35353b;

    public g(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f35352a = aVar;
        this.f35353b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.sa.n nVar = (com.google.android.libraries.navigation.internal.sa.n) this.f35352a.a();
        com.google.android.libraries.geo.navcore.service.base.g gVar = (com.google.android.libraries.geo.navcore.service.base.g) this.f35353b.a();
        fs fsVar = new fs();
        fsVar.c(nVar);
        fsVar.c(gVar);
        fu fuVarI = fsVar.i();
        com.google.android.libraries.navigation.internal.ael.j.d(fuVarI);
        return fuVarI;
    }
}
