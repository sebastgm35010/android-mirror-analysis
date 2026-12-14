package com.google.android.libraries.navigation.internal.pf;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
class ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f31606a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.ce");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.renderer.ax f31613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31614i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f31607b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f31608c = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f31612g = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f31609d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f31610e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f31611f = new HashSet();

    public ce(com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f31613h = axVar;
        this.f31614i = aVar;
    }

    private final com.google.android.libraries.navigation.internal.nu.z e(ai aiVar) {
        com.google.android.libraries.navigation.internal.nu.z zVarE = aiVar.e();
        if (zVarE == null) {
            ej ejVarA = aiVar.A();
            b bVar = (b) ejVarA;
            WeakReference weakReference = (WeakReference) this.f31612g.get(bVar.f31448a);
            zVarE = weakReference == null ? null : (cc) weakReference.get();
            if (zVarE == null) {
                zVarE = new cc(ejVarA);
                this.f31612g.put(bVar.f31448a, new WeakReference(zVarE));
            }
        }
        if (!(zVarE instanceof com.google.android.libraries.navigation.internal.ox.f)) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f31606a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalStateException(String.format("%s implements %s but not %s.", zVarE.getClass().getName(), com.google.android.libraries.navigation.internal.nu.o.class.getName(), com.google.android.libraries.navigation.internal.ox.a.class.getName())))).F((char) 891)).o();
        }
        return zVarE;
    }

    public final synchronized void a(ai aiVar, com.google.android.libraries.navigation.internal.ya.an anVar) {
        try {
            aiVar.C(32);
            int iA = aiVar.B().a();
            cd cdVar = (cd) this.f31607b.get(iA);
            if (cdVar == null) {
                cd cdVar2 = new cd(aiVar.B(), !((com.google.android.libraries.navigation.internal.nv.n) this.f31614i.a()).i());
                this.f31607b.put(iA, cdVar2);
                cdVar = cdVar2;
            }
            com.google.android.libraries.navigation.internal.pz.ap apVar = (com.google.android.libraries.navigation.internal.pz.ap) cdVar.c();
            apVar.l(aiVar);
            this.f31608c.put(aiVar, apVar);
            com.google.android.libraries.navigation.internal.nu.z zVarE = e(aiVar);
            if (zVarE instanceof com.google.android.libraries.navigation.internal.ox.f) {
                ((com.google.android.libraries.navigation.internal.ox.f) zVarE).H((dj) anVar.f());
            }
            this.f31613h.d(apVar, zVarE);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            Iterator it = com.google.android.libraries.navigation.internal.yc.da.a(this.f31609d, this.f31610e, this.f31611f, this.f31608c.keySet()).iterator();
            while (it.hasNext()) {
                ((ai) it.next()).D(32);
            }
            Iterator it2 = this.f31608c.values().iterator();
            while (it2.hasNext()) {
                this.f31613h.m((com.google.android.libraries.geo.mapcore.renderer.ak) it2.next());
            }
            this.f31608c.clear();
            this.f31609d.clear();
            this.f31610e.clear();
            this.f31611f.clear();
            for (int i7 = 0; i7 < this.f31607b.size(); i7++) {
                ((cd) this.f31607b.valueAt(i7)).e();
            }
            this.f31607b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(ai aiVar) {
        try {
            com.google.android.libraries.navigation.internal.pz.ap apVar = (com.google.android.libraries.navigation.internal.pz.ap) this.f31608c.remove(aiVar);
            if (apVar != null) {
                this.f31613h.m(apVar);
                apVar.k();
                cd cdVar = (cd) this.f31607b.get(aiVar.B().a());
                if (cdVar != null) {
                    cdVar.g(apVar);
                }
            }
            aiVar.D(32);
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void d(ai aiVar, com.google.android.libraries.navigation.internal.ya.an anVar) {
        com.google.android.libraries.navigation.internal.nu.z zVarE = e(aiVar);
        if (zVarE instanceof com.google.android.libraries.navigation.internal.ox.f) {
            ((com.google.android.libraries.navigation.internal.ox.f) zVarE).H((dj) anVar.f());
        }
    }
}
