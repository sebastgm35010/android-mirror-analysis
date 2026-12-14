package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25429a;

    public a(com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f25429a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final synchronized bh a() {
        com.google.android.libraries.navigation.internal.gt.b bVarB;
        bVarB = b();
        ar.q(bVarB);
        return ax.g(bVarB);
    }

    public final synchronized com.google.android.libraries.navigation.internal.gt.b b() {
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) this.f25429a.a();
        if (!anVar.g()) {
            return null;
        }
        return new com.google.android.libraries.navigation.internal.gt.a("AdSpamEssentialCookie", ((com.google.android.libraries.navigation.internal.g.a) anVar.c()).a());
    }
}
