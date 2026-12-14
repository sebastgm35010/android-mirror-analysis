package com.google.android.libraries.navigation.internal.aer;

import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f18399a = Logger.getLogger(cb.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static cb f18400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18401c = "unknown";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f18402d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ez f18403e = lw.f40155b;

    public static synchronized cb b() {
        if (f18400b == null) {
            ArrayList arrayList = new ArrayList();
            try {
                int i7 = com.google.android.libraries.navigation.internal.aeu.aj.f18539d;
                arrayList.add(com.google.android.libraries.navigation.internal.aeu.aj.class);
            } catch (ClassNotFoundException e7) {
                f18399a.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find DNS NameResolver", (Throwable) e7);
            }
            List<bz> listA = ch.a(bz.class, Collections.unmodifiableList(arrayList), bz.class.getClassLoader(), new ca());
            if (listA.isEmpty()) {
                f18399a.logp(Level.WARNING, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
            }
            f18400b = new cb();
            for (bz bzVar : listA) {
                f18399a.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(bzVar)));
                f18400b.f(bzVar);
            }
            f18400b.g();
        }
        return f18400b;
    }

    private final synchronized void f(bz bzVar) {
        bzVar.d();
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "isAvailable() returned false");
        this.f18402d.add(bzVar);
    }

    private final synchronized void g() {
        try {
            HashMap map = new HashMap();
            String strB = "unknown";
            byte b7 = -2147483648;
            for (bz bzVar : this.f18402d) {
                String strB2 = bzVar.b();
                if (((bz) map.get(strB2)) != null) {
                    bzVar.e();
                } else {
                    map.put(strB2, bzVar);
                }
                bzVar.e();
                if (b7 < 5) {
                    bzVar.e();
                    strB = bzVar.b();
                }
                b7 = 5;
            }
            this.f18403e = ez.j(map);
            this.f18401c = strB;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final bz a(String str) {
        if (str == null) {
            return null;
        }
        return (bz) d().get(str.toLowerCase(Locale.US));
    }

    public final synchronized String c() {
        return this.f18401c;
    }

    final synchronized Map d() {
        return this.f18403e;
    }

    public final synchronized void e(bz bzVar) {
        f(bzVar);
        g();
    }
}
