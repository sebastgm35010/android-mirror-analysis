package com.google.android.libraries.navigation.internal.ij;

import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class q implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ r f26421a;

    public q(r rVar) {
        this.f26421a = rVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        if (!((Boolean) mVar.c()).booleanValue() || this.f26421a.f26424b.f26411p.get()) {
            return;
        }
        this.f26421a.f26427e.x(com.google.android.libraries.navigation.internal.hi.y.cb, false);
        r rVar = this.f26421a;
        com.google.android.libraries.navigation.internal.im.a aVar = rVar.f26423a;
        Objects.requireNonNull(aVar);
        p pVar = new p(aVar);
        com.google.android.libraries.navigation.internal.fz.h hVarC = ((com.google.android.libraries.navigation.internal.dq.c) this.f26421a.f26425c.a()).c();
        Locale localeC = ((com.google.android.libraries.navigation.internal.ne.a) this.f26421a.f26426d.a()).c();
        r rVar2 = this.f26421a;
        o oVar = rVar.f26424b;
        long jA = rVar2.f26423a.a();
        synchronized (oVar.f26404i) {
            try {
                if (oVar.f26411p.getAndSet(true)) {
                    ((com.google.android.libraries.navigation.internal.ye.h) o.f26394a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(673)).p("ClientParametersUpdater start() already called.");
                    return;
                }
                oVar.f26415t = pVar;
                oVar.f26407l = hVarC;
                oVar.f26408m = localeC;
                oVar.f26409n = jA;
                oVar.f26410o = oVar.f26405j.V();
                oVar.c(oVar.f26414s == 2 ? 0L : oVar.a(jA, oVar.f26403h), f.INITIAL_REFRESH);
                oVar.f26414s = 3;
                Iterator it = oVar.f26413r.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
