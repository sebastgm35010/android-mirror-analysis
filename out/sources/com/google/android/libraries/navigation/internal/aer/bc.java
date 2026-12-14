package com.google.android.libraries.navigation.internal.aer;

import com.google.android.libraries.navigation.internal.aeu.dq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f18361a = Logger.getLogger(bc.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static bc f18362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Iterable f18363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f18364d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashMap f18365e = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        try {
            int i7 = dq.f18777a;
            arrayList.add(dq.class);
        } catch (ClassNotFoundException e7) {
            f18361a.logp(Level.WARNING, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find pick-first LoadBalancer", (Throwable) e7);
        }
        try {
            arrayList.add(com.google.android.libraries.navigation.internal.aev.j.class);
        } catch (ClassNotFoundException e8) {
            f18361a.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find round-robin LoadBalancer", (Throwable) e8);
        }
        f18363c = Collections.unmodifiableList(arrayList);
    }

    public static synchronized bc b() {
        try {
            if (f18362b == null) {
                List<ba> listA = ch.a(ba.class, f18363c, ba.class.getClassLoader(), new bb());
                f18362b = new bc();
                for (ba baVar : listA) {
                    f18361a.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(baVar)));
                    f18362b.c(baVar);
                }
                f18362b.d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18362b;
    }

    private final synchronized void c(ba baVar) {
        baVar.e();
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "isAvailable() returned false");
        this.f18364d.add(baVar);
    }

    private final synchronized void d() {
        try {
            this.f18365e.clear();
            for (ba baVar : this.f18364d) {
                String strC = baVar.c();
                if (((ba) this.f18365e.get(strC)) != null) {
                    baVar.d();
                } else {
                    this.f18365e.put(strC, baVar);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ba a(String str) {
        com.google.android.libraries.navigation.internal.ya.ar.r(str, com.umeng.analytics.pro.bc.by);
        return (ba) this.f18365e.get(str);
    }
}
