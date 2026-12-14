package com.google.android.libraries.navigation.internal.sy;

import android.app.Application;
import com.google.android.libraries.navigation.internal.aef.ka;
import com.google.android.libraries.navigation.internal.hc.al;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ro.ep;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.xt.ah;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements com.google.android.libraries.navigation.internal.sz.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f36333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f36334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f36335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.a f36336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gm.a f36337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.n f36338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sl.c f36339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f36341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f36342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Executor f36343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Boolean f36344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final al f36345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final eu f36346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tb.b f36347o;

    public y(Application application, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.dd.a aVar, com.google.android.libraries.navigation.internal.gm.a aVar2, com.google.android.libraries.navigation.internal.rp.n nVar, com.google.android.libraries.navigation.internal.sl.c cVar, com.google.android.libraries.navigation.internal.aei.a aVar3, Executor executor, Executor executor2, Executor executor3, al alVar, eu euVar, com.google.android.libraries.navigation.internal.tb.b bVar2, Boolean bool) {
        this.f36333a = application;
        this.f36334b = bVar;
        this.f36335c = eVar;
        this.f36336d = aVar;
        this.f36337e = aVar2;
        this.f36338f = nVar;
        this.f36339g = cVar;
        this.f36345m = alVar;
        this.f36340h = aVar3;
        this.f36341i = executor;
        this.f36342j = executor2;
        this.f36343k = executor3;
        this.f36346n = euVar;
        this.f36347o = bVar2;
        this.f36344l = bool;
    }

    private final d b(ep epVar, ab abVar) {
        this.f36344l.booleanValue();
        x xVar = new x(this.f36333a);
        com.google.android.libraries.navigation.internal.sl.c cVar = this.f36339g;
        d dVar = new d(xVar, epVar, this.f36338f, abVar, cVar, this.f36336d, this.f36346n);
        dVar.f36254a.c(new a(dVar), cVar);
        return dVar;
    }

    private final q c(ep epVar, ab abVar, com.google.android.libraries.navigation.internal.gk.d dVar) {
        w wVar = new w(this.f36333a, this.f36341i, this.f36334b, dVar);
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue();
        Executor executor = (Executor) this.f36340h.a();
        eu euVar = this.f36346n;
        n nVar = new n(dVar, euVar, this.f36347o);
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new o(com.google.android.libraries.navigation.internal.di.p.class, nVar, ap.DANGEROUS_PUBLISHER_THREAD));
        this.f36335c.c(nVar, fvVar.a());
        m mVar = new m(this.f36345m, this.f36341i, dVar, euVar);
        com.google.android.libraries.navigation.internal.gm.a aVar = this.f36337e;
        Executor executor2 = this.f36343k;
        com.google.android.libraries.navigation.internal.sl.c cVar = this.f36339g;
        Application application = this.f36333a;
        q.a aVar2 = new q.a(application, priorityBlockingQueue, epVar, abVar, dVar, wVar, executor, executor2, cVar, nVar, mVar, aVar, euVar);
        q qVar = new q(application, wVar, dVar, cVar, priorityBlockingQueue, aVar2, euVar);
        ah ahVarA = com.google.android.libraries.navigation.internal.xw.f.a();
        try {
            aVar2.f36318b.execute(aVar2);
            ahVarA.close();
            return qVar;
        } catch (Throwable th) {
            try {
                ahVarA.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.sz.f
    public final com.google.android.libraries.navigation.internal.sz.e a(ep epVar, com.google.android.libraries.navigation.internal.gk.d dVar) {
        q qVarC;
        final ab abVar = new ab(this.f36333a.getDir("tts-temp", 0), this.f36334b, this.f36341i);
        abVar.f36249c.getAbsolutePath();
        abVar.f36247a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sy.aa
            @Override // java.lang.Runnable
            public final void run() {
                ab abVar2 = abVar;
                File[] fileArrListFiles = abVar2.f36248b.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isDirectory() && !file.equals(abVar2.f36249c)) {
                            File[] fileArrListFiles2 = file.listFiles();
                            if (fileArrListFiles2 != null) {
                                for (File file2 : fileArrListFiles2) {
                                    file2.delete();
                                }
                            }
                            if (file.delete()) {
                                file.getAbsolutePath();
                            } else {
                                file.getAbsolutePath();
                            }
                        }
                    }
                }
            }
        });
        int iA = ka.a(dVar.O().f17369d);
        if (iA == 0) {
            iA = ka.f17357a;
        }
        d dVarB = null;
        if (iA == 0) {
            throw null;
        }
        int i7 = iA - 1;
        if (i7 == 0) {
            dVarB = b(epVar, abVar);
            qVarC = null;
        } else if (i7 == 1) {
            qVarC = c(epVar, abVar, dVar);
        } else if (i7 != 2) {
            qVarC = null;
        } else {
            dVarB = b(null, abVar);
            qVarC = c(epVar, abVar, dVar);
        }
        return new com.google.android.libraries.navigation.internal.sz.a(dVarB, qVarC);
    }
}
