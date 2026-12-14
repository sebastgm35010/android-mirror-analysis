package com.google.android.libraries.navigation.internal.ln;

import com.google.android.libraries.navigation.internal.kw.ao;
import com.google.android.libraries.navigation.internal.kw.ap;

/* JADX INFO: loaded from: classes4.dex */
final class af implements ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ag f28415a;

    public af(ag agVar) {
        this.f28415a = agVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.ap
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        ao aoVar;
        w wVar = this.f28415a.f28416a;
        synchronized (wVar) {
            wVar.f28447b = false;
            aoVar = wVar.f28446a.f27994b;
        }
        if (aoVar != null) {
            wVar.f28448c.g(aoVar, 2441);
        }
    }
}
