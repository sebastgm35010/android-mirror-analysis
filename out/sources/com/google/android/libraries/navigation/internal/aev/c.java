package com.google.android.libraries.navigation.internal.aev;

import com.google.android.libraries.navigation.internal.aer.ar;
import com.google.android.libraries.navigation.internal.aer.ax;
import com.google.android.libraries.navigation.internal.aer.r;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f18869a;

    protected c(d dVar) {
        this.f18869a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aev.a, com.google.android.libraries.navigation.internal.aer.ar
    public final void f(r rVar, ax axVar) {
        d dVar = this.f18869a;
        if (dVar.f18874e.f18878f.containsKey(dVar.f18870a)) {
            d dVar2 = this.f18869a;
            dVar2.f18872c = rVar;
            dVar2.f18873d = axVar;
            if (dVar2.f18874e.f18880h) {
                return;
            }
            if (rVar == r.IDLE) {
                dVar2.f18871b.d();
            }
            this.f18869a.f18874e.g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aev.a
    protected final ar g() {
        return this.f18869a.f18874e.f18879g;
    }
}
