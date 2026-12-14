package com.google.android.libraries.navigation.internal.zi;

import android.content.Context;
import android.os.StrictMode;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f {
    public static e6.e.a a(final Context context, Set set, Set set2, an anVar, an anVar2, an anVar3, com.google.android.libraries.navigation.internal.aff.a aVar) {
        Optional optionalEmpty;
        e6.e.a aVarA = null;
        if (anVar.g()) {
            k kVar = (k) anVar.c();
            if (kVar.c() != null) {
                context = kVar.c();
            }
            if (kVar.d() != null) {
                aVarA = kVar.d().a();
            }
        }
        if (aVarA == null) {
            if (!((Boolean) anVar3.e(Boolean.FALSE)).booleanValue()) {
                optionalEmpty = Optional.empty();
                break;
            }
            Iterator it = e6.d.d(context).iterator();
            while (true) {
                if (!it.hasNext()) {
                    optionalEmpty = Optional.empty();
                    break;
                }
                e6.d dVar = (e6.d) it.next();
                if (dVar.e().equals("App-Packaged-Cronet-Provider") && dVar.g()) {
                    optionalEmpty = Optional.of(dVar);
                    break;
                }
            }
            aVarA = (e6.e.a) optionalEmpty.map(new Function() { // from class: com.google.android.libraries.navigation.internal.zi.d
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return (e6.e.a) ((e6.d) obj).c();
                }
            }).orElseGet(new Supplier() { // from class: com.google.android.libraries.navigation.internal.zi.e
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new e6.e.a(context);
                }
            });
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            n nVar = (n) it2.next();
            aVarA.n(nVar.c(), nVar.b(), nVar.a());
        }
        an anVar4 = (an) ((com.google.android.libraries.navigation.internal.ael.g) aVar).f18183a;
        if (anVar4.g() && set2.isEmpty()) {
            throw new IllegalArgumentException("Google digests were provided, but no hostnames were pinned - this is either a security vulnerability or a waste of APK size. Add hostnames, or remove the dep on google digests.");
        }
        if (!set2.isEmpty() && !anVar4.g()) {
            throw new IllegalArgumentException("Pinning was requested, but digests weren't provided. Add a dependency on the google digests.");
        }
        if (anVar2.g()) {
            ar.l(!set2.isEmpty(), "Local trust anchor bypass was specified, but no pinned hostnames were provided.");
            aVarA.r(((Boolean) anVar2.c()).booleanValue());
        }
        Iterator it3 = set2.iterator();
        while (it3.hasNext()) {
            m mVar = (m) it3.next();
            aVarA.m(mVar.a(), (Set) anVar4.c(), mVar.c(), mVar.b());
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            if (anVar.g()) {
                k kVar2 = (k) anVar.c();
                aVarA.s(kVar2.i());
                aVarA.e(false);
                if (kVar2.e() != null) {
                    aVarA.t(kVar2.e());
                }
                if (kVar2.b() != 20) {
                    aVarA.v(kVar2.b());
                }
            } else {
                aVarA.s(true);
            }
            return aVarA;
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void b(an anVar, e6.e.a aVar) {
        if (anVar.g()) {
            aVar.q(((k) anVar.c()).h());
        }
    }

    public static void c(an anVar, e6.e eVar, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        if (anVar.g() && ((k) anVar.c()).h()) {
            Iterator it = ((Set) aVar.a()).iterator();
            while (it.hasNext()) {
                eVar.b((e6.k) it.next());
            }
            Iterator it2 = ((Set) ((com.google.android.libraries.navigation.internal.ael.g) aVar2).f18183a).iterator();
            while (it2.hasNext()) {
                q.a(it2.next());
                eVar.c(null);
            }
        }
    }

    public static void d(an anVar, e6.e.a aVar) {
        if (anVar.g()) {
            aVar.p(0, 0L);
        }
    }
}
