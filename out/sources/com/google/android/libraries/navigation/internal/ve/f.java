package com.google.android.libraries.navigation.internal.ve;

import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.rc.m;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.rc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f37961a;

    public f(g gVar) {
        this.f37961a = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.c
    public final void i(m mVar, m mVar2) {
        if (mVar2 == m.GUIDING) {
            this.f37961a.b();
            return;
        }
        g gVar = this.f37961a;
        if (gVar.f37967f) {
            gVar.f37967f = false;
            com.google.android.libraries.navigation.internal.tf.h hVar = gVar.f37964c;
            ar.q(hVar);
            hVar.f36502c = false;
            hVar.a();
            com.google.android.libraries.navigation.internal.tg.a aVar = gVar.f37965d;
            ar.q(aVar);
            bp bpVar = (bp) aVar;
            bpVar.f38335l.Z();
            cy.a(bpVar.f38335l);
            bpVar.f38334k = false;
        }
    }
}
