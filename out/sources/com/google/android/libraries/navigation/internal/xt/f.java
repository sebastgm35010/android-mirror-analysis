package com.google.android.libraries.navigation.internal.xt;

import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f39371a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f39372b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakHashMap f39373c = new WeakHashMap();

    static void a(Throwable th) {
        Throwable cause;
        e eVar;
        synchronized (f39373c) {
            cause = th;
            while (cause != null) {
                try {
                    if (f39373c.containsKey(cause)) {
                        break;
                    } else {
                        cause = cause.getCause();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            f39373c.put(th, Boolean.valueOf(cause != null));
        }
        if (cause != null) {
            return;
        }
        com.google.android.libraries.navigation.internal.ya.ar.l(true, "Trace uncaught exception is disabled.");
        synchronized (f39372b) {
            Throwable cause2 = th;
            while (cause2 != null) {
                try {
                    if (f39372b.containsKey(cause2)) {
                        break;
                    } else {
                        cause2 = cause2.getCause();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (cause2 == null) {
                eVar = null;
            } else {
                WeakHashMap weakHashMap = f39372b;
                weakHashMap.put(th, (ai) weakHashMap.get(cause2));
                eVar = new e();
            }
        }
        if (eVar == null) {
            ArrayList arrayList = new ArrayList();
            for (af afVarB = j.b(); afVarB != null; afVarB = afVarB.a()) {
                arrayList.add(afVarB);
            }
            em emVarJ = er.j(arrayList.size());
            em emVarJ2 = er.j(arrayList.size());
            for (af afVar : ht.g(arrayList)) {
                emVarJ2.h(afVar.b());
                emVarJ.h(afVar.f());
            }
            er erVarG = emVarJ2.g();
            emVarJ.g();
            ai aiVar = new ai(erVarG);
            WeakHashMap weakHashMap2 = f39372b;
            synchronized (weakHashMap2) {
                weakHashMap2.put(th, aiVar);
            }
        }
    }
}
