package com.google.android.libraries.navigation.internal.el;

import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f23981a;

    public a(c cVar) {
        this.f23981a = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(m mVar) {
        if (mVar.i()) {
            an anVar = (an) mVar.c();
            ar.q(anVar);
            if (anVar.g()) {
                c cVar = this.f23981a;
                an anVar2 = (an) mVar.c();
                ar.q(anVar2);
                cVar.f23992i = (com.google.android.libraries.navigation.internal.em.a) anVar2.c();
                com.google.android.libraries.navigation.internal.em.a aVar = this.f23981a.f23992i;
                this.f23981a.b();
            }
        }
    }
}
