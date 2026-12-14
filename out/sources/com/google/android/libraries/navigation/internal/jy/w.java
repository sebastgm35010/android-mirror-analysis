package com.google.android.libraries.navigation.internal.jy;

import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.et;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class w implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fu f27281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bl f27282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScheduledFuture f27283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScheduledFuture f27284d;

    public w(p pVar, p pVar2, bl blVar) {
        this.f27282b = blVar;
        this.f27281a = fu.p(pVar2, pVar);
    }

    @Override // com.google.android.libraries.navigation.internal.jy.z
    public final void a(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.jv.c cVar) {
        com.google.android.libraries.navigation.internal.fz.h hVarC = com.google.android.libraries.navigation.internal.fz.h.c(hVar);
        ar.k(!hVarC.aj());
        nj njVarListIterator = this.f27281a.listIterator();
        while (njVarListIterator.hasNext()) {
            p pVar = (p) njVarListIterator.next();
            y yVar = cVar.k() ? y.HIGH : y.LOWEST;
            if (pVar.c()) {
                pVar.a(hVarC, cVar, yVar);
            }
        }
    }

    public final void b(y yVar) {
        com.google.android.libraries.navigation.internal.fz.h hVarB;
        if (aq.c(com.google.android.libraries.navigation.internal.fz.h.f24611d.a())) {
            return;
        }
        nj njVarListIterator = this.f27281a.listIterator();
        while (njVarListIterator.hasNext()) {
            p pVar = (p) njVarListIterator.next();
            for (y yVar2 : y.values()) {
                if (yVar2.compareTo(yVar) >= 0) {
                    et etVarA = pVar.g(yVar2).a();
                    nj njVarListIterator2 = etVarA.x().listIterator();
                    while (njVarListIterator2.hasNext()) {
                        String str = (String) njVarListIterator2.next();
                        er erVarA = etVarA.a(str);
                        try {
                            com.google.android.libraries.navigation.internal.mz.i.a();
                            if (str.equals("")) {
                                hVarB = com.google.android.libraries.navigation.internal.fz.h.f24611d;
                            } else {
                                hVarB = (com.google.android.libraries.navigation.internal.fz.h) pVar.f27269c.get(str);
                                if (hVarB == null) {
                                    pVar.f27270d.c();
                                    hVarB = pVar.f27270d.b(str);
                                    if (hVarB == null) {
                                        throw new n();
                                    }
                                }
                            }
                            pVar.b(new b(hVarB, erVarA, yVar2));
                        } catch (n unused) {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 751)).s("Account %s wasn't found on device, dropping logs for it.", str);
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jy.z
    public final void c() {
        ScheduledFuture scheduledFuture = this.f27283c;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            this.f27283c = this.f27282b.scheduleAtFixedRate(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jy.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27280a.b(y.HIGH);
                }
            }, 200L, 200L, TimeUnit.MILLISECONDS);
        }
        ScheduledFuture scheduledFuture2 = this.f27284d;
        if (scheduledFuture2 == null || scheduledFuture2.isDone()) {
            this.f27284d = this.f27282b.scheduleAtFixedRate(new u(this), 81L, 81L, TimeUnit.SECONDS);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jy.z
    public final void d() {
        ScheduledFuture scheduledFuture = this.f27283c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ScheduledFuture scheduledFuture2 = this.f27284d;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
        }
        this.f27282b.execute(new u(this));
    }
}
