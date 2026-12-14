package com.google.android.libraries.navigation.internal.sa;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lb;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class as implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f34957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bl f34958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f34959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sg.b f34960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.sn.s f34961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f34962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f34963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rn.a f34964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final lb f34965i = new lb(new LinkedHashMap());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ar f34966j = new ar();

    public as(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rn.a aVar, bl blVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.sg.b bVar2) {
        this.f34957a = eVar;
        this.f34964h = aVar;
        this.f34958b = blVar;
        this.f34959c = bVar;
        this.f34960d = bVar2;
    }

    private final synchronized void k() {
        this.f34965i.values().forEach(new ap());
        this.f34965i.clear();
        this.f34962f = 0L;
        this.f34963g = Long.MAX_VALUE;
        l(null);
    }

    private final void l(com.google.android.libraries.navigation.internal.sn.s sVar) {
        com.google.android.libraries.navigation.internal.rn.a aVar = this.f34964h;
        if (sVar != null) {
            aVar.b(sVar);
        } else {
            aVar.a();
        }
        this.f34961e = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        fv fvVar = new fv();
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.UI_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.rw.o.class, new au(0, com.google.android.libraries.navigation.internal.rw.o.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rq.a.class, new au(1, com.google.android.libraries.navigation.internal.rq.a.class, this, apVar));
        this.f34957a.c(this, fvVar.a());
        synchronized (this) {
            com.google.android.libraries.navigation.internal.sg.b bVar = this.f34960d;
            bVar.f35397c.add(this.f34966j);
        }
        k();
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        synchronized (this) {
            com.google.android.libraries.navigation.internal.sg.b bVar = this.f34960d;
            bVar.f35397c.remove(this.f34966j);
        }
        this.f34957a.e(this);
        k();
    }

    public final synchronized void c(com.google.android.libraries.navigation.internal.sn.s sVar) {
        if (sVar.equals(this.f34961e)) {
            return;
        }
        if (sVar.a() < this.f34959c.g().toEpochMilli()) {
            return;
        }
        if (sVar.m()) {
            l(sVar);
            return;
        }
        lb lbVar = this.f34965i;
        Class<?> cls = sVar.getClass();
        lb.b(cls, lbVar.put(cls, sVar));
        e();
    }

    public final synchronized void d() {
        try {
            if (!this.f34965i.isEmpty()) {
                fu fuVarM = fu.m(go.a(this.f34965i.values(), new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.sa.ao
                    @Override // com.google.android.libraries.navigation.internal.ya.as
                    public final boolean a(Object obj) {
                        return ((com.google.android.libraries.navigation.internal.sn.s) obj).l();
                    }
                }));
                if (!fuVarM.isEmpty()) {
                    fuVarM.size();
                    fuVarM.forEach(new ap());
                    this.f34965i.values().removeAll(fuVarM);
                }
            }
            com.google.android.libraries.navigation.internal.sn.s sVar = this.f34961e;
            if (sVar == null || !sVar.l()) {
                return;
            }
            this.f34957a.a(new com.google.android.libraries.navigation.internal.rw.o(this.f34961e, true));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        com.google.android.libraries.navigation.internal.sn.s sVar;
        if (this.f34961e == null) {
            long jC = this.f34959c.c();
            if (jC >= this.f34962f && jC <= this.f34963g) {
                com.google.android.libraries.navigation.internal.sg.b bVar = this.f34960d;
                lb lbVar = this.f34965i;
                Object obj = bVar.f35396b;
                Collection collectionValues = lbVar.values();
                synchronized (obj) {
                    sVar = (com.google.android.libraries.navigation.internal.sn.s) go.c(go.a(collectionValues, bVar.f35398d), null);
                }
                if (sVar != null) {
                    this.f34965i.remove(sVar.getClass());
                    l(sVar);
                }
            }
        }
    }

    public final synchronized void f(com.google.android.libraries.navigation.internal.rq.a aVar) {
        if (aVar.f34712a != 1) {
            this.f34962f = Long.MAX_VALUE;
        } else {
            this.f34962f = this.f34959c.c() + 3000;
            this.f34958b.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sa.aq
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34956a.e();
                }
            }, 3000L, TimeUnit.MILLISECONDS);
        }
    }

    final synchronized void g(long j7) {
        try {
            Iterator it = this.f34965i.values().iterator();
            while (it.hasNext()) {
                com.google.android.libraries.navigation.internal.sn.s sVar = (com.google.android.libraries.navigation.internal.sn.s) it.next();
                if (sVar.a() < this.f34959c.g().toEpochMilli()) {
                    sVar.b();
                    it.remove();
                }
            }
            this.f34963g = j7 - 20000;
            e();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void h(com.google.android.libraries.navigation.internal.rw.o oVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PromptScheduler.onRequestDismissPromptEvent");
        try {
            if (this.f34961e == oVar.f34826a) {
                l(null);
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final synchronized void i() {
        try {
            if (!this.f34965i.isEmpty()) {
                this.f34965i.values().forEach(new ap());
                this.f34965i.clear();
            }
            if (this.f34961e != null) {
                l(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j(Class cls) {
    }
}
