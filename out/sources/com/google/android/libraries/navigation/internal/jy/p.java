package com.google.android.libraries.navigation.internal.jy;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ez f27268a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentMap f27269c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dq.c f27270d;

    public p(com.google.android.libraries.navigation.internal.dq.c cVar) {
        ev evVar = new ev();
        for (y yVar : y.values()) {
            evVar.e(yVar, new q());
        }
        this.f27268a = evVar.d();
        this.f27270d = cVar;
    }

    protected abstract void a(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.jv.c cVar, y yVar);

    protected abstract void b(o oVar);

    protected abstract boolean c();

    protected final com.google.android.libraries.navigation.internal.fz.h f() {
        return this.f27270d.c();
    }

    public final q g(y yVar) {
        q qVar = (q) this.f27268a.get(yVar);
        ar.q(qVar);
        return qVar;
    }

    protected final void h(q qVar, y yVar) {
        q qVarG = g(yVar);
        nj njVarListIterator = qVar.a().u().listIterator();
        while (njVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) njVarListIterator.next();
            qVarG.b((String) entry.getKey(), (com.google.android.libraries.navigation.internal.jv.c) entry.getValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    protected final void i(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.jv.c cVar, y yVar) {
        String str;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LoggingClient.enqueue");
        try {
            if (!hVar.f() && !hVar.g()) {
                if (hVar.b()) {
                    str = "";
                } else {
                    ar.b(false, "'account' must be Google, Incognito or Signed Out.");
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
            }
            String strD = hVar.d();
            this.f27269c.putIfAbsent(strD, hVar);
            str = strD;
            g(yVar).b(str, cVar);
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
}
