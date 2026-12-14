package com.google.android.libraries.navigation.internal.oo;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final br f30127a;

    public e(br brVar) {
        this.f30127a = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oo.f
    public final d a(an anVar, int i7, boolean z6, com.google.android.libraries.navigation.internal.ya.an anVar2) {
        return z6 ? new b(anVar, i7, (cm) this.f30127a.a()) : new c(anVar, (cm) this.f30127a.a(), anVar2);
    }
}
