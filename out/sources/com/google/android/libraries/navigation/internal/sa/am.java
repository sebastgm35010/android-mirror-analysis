package com.google.android.libraries.navigation.internal.sa;

import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.bs.bo;
import com.google.android.libraries.navigation.internal.bs.bw;

/* JADX INFO: loaded from: classes4.dex */
public final class am implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.geo.navcore.guidance.impl.w f34953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.sn.g f34954b = new com.google.android.libraries.navigation.internal.sn.g();

    public am(com.google.android.libraries.geo.navcore.guidance.impl.w wVar) {
        this.f34953a = wVar;
    }

    private final void n(com.google.android.libraries.navigation.internal.rf.b bVar) {
        this.f34953a.c(new com.google.android.libraries.navigation.internal.sn.h(this.f34954b));
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final synchronized void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        com.google.android.libraries.navigation.internal.sn.g gVar = new com.google.android.libraries.navigation.internal.sn.g();
        this.f34954b = gVar;
        com.google.android.libraries.navigation.internal.rt.d dVar = cVar.f34814c;
        if (dVar != null) {
            gVar.f35867i = dVar.f34806b;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final synchronized void b(boolean z6) {
        this.f34954b = new com.google.android.libraries.navigation.internal.sn.g();
    }

    final synchronized com.google.android.libraries.navigation.internal.di.o c() {
        return this.f34954b.f35849a;
    }

    final synchronized com.google.android.libraries.navigation.internal.sn.m d() {
        return this.f34954b.f35868j;
    }

    final synchronized void e(boolean z6) {
        this.f34954b.f35852d = z6;
        if (l()) {
            n(null);
        }
    }

    public final synchronized void f() {
        if (l()) {
            this.f34954b.f35865g = true;
            n(null);
        }
    }

    final synchronized void g(com.google.android.libraries.navigation.internal.sn.m mVar, boolean z6) {
        if (l()) {
            com.google.android.libraries.navigation.internal.sn.g gVar = this.f34954b;
            gVar.f35868j = mVar;
            gVar.f35864f = true;
            gVar.f35865g = z6;
            n(null);
        }
    }

    final synchronized void h(com.google.android.libraries.navigation.internal.sn.m mVar, com.google.android.libraries.navigation.internal.di.o oVar) {
        try {
            com.google.android.libraries.navigation.internal.sn.g gVar = this.f34954b;
            gVar.f35868j = mVar;
            if (oVar != null) {
                gVar.f35849a = oVar;
            }
            gVar.f35864f = false;
            gVar.f35865g = false;
            gVar.f35866h = false;
            if (mVar.a().O == com.google.android.libraries.navigation.internal.bs.bc.ONLINE) {
                this.f34954b.f35851c = true;
            }
            this.f34954b.f35863e = false;
            n(null);
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void i(com.google.android.libraries.navigation.internal.sn.m mVar) {
        com.google.android.libraries.navigation.internal.sn.g gVar = this.f34954b;
        gVar.f35868j = mVar;
        gVar.f35864f = false;
        gVar.f35865g = false;
        gVar.f35866h = true;
        n(null);
    }

    final synchronized void j(com.google.android.libraries.navigation.internal.sn.m mVar, com.google.android.libraries.navigation.internal.di.o oVar, com.google.android.libraries.navigation.internal.rf.b bVar) {
        String str;
        try {
            com.google.android.libraries.navigation.internal.sn.g gVar = this.f34954b;
            gVar.f35868j = mVar;
            gVar.f35849a = oVar;
            gVar.a(oVar);
            com.google.android.libraries.navigation.internal.rg.b bVarC = mVar.c();
            if (bVarC != null && ((str = this.f34954b.f35850b) == null || TextUtils.isEmpty(str))) {
                bo boVarC = bw.c(bVarC.f34055c);
                String strE = boVarC == null ? null : boVarC.e();
                if (strE != null) {
                    this.f34954b.f35850b = strE;
                }
            }
            n(bVar);
            this.f34953a.a(new com.google.android.libraries.navigation.internal.sn.h(this.f34954b), bVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    final void k(com.google.android.libraries.navigation.internal.sn.m mVar) {
        this.f34954b.f35868j = mVar;
        n(null);
    }

    final synchronized boolean l() {
        return this.f34954b.f35868j != null;
    }

    final synchronized void m(int i7, com.google.android.libraries.navigation.internal.sn.m mVar) {
        try {
            if (l()) {
                com.google.android.libraries.navigation.internal.sn.g gVar = this.f34954b;
                gVar.f35868j = mVar;
                if (i7 == com.google.android.libraries.geo.navcore.guidance.impl.aq.f5260b) {
                    gVar.f35851c = false;
                } else if (i7 == com.google.android.libraries.geo.navcore.guidance.impl.aq.f5261c) {
                    gVar.f35863e = true;
                }
                gVar.f35864f = false;
                gVar.f35865g = false;
                n(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
