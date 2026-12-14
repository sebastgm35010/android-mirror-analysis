package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.qd.ce;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f30972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f30973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f30974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f30975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f30976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ce f30977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g f30978g;

    public h(com.google.android.libraries.navigation.internal.gb.f fVar, Executor executor, ce ceVar) {
        g gVar = new g();
        this.f30975d = executor;
        this.f30977f = ceVar;
        this.f30978g = gVar;
        this.f30972a = new aa(50, com.google.android.libraries.navigation.internal.gb.h.INDOOR_METADATA, fVar);
        this.f30973b = new s(new aa(1024, com.google.android.libraries.navigation.internal.gb.h.INDOOR_BUILDING, fVar));
        this.f30974c = new s(new aa(1024, com.google.android.libraries.navigation.internal.gb.h.INDOOR_LEVEL, fVar));
        this.f30976e = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.pb.a aVar = ((com.google.android.libraries.navigation.internal.pb.b) it.next()).f31040b;
            if (aVar != null) {
                this.f30973b.b(aVar.f31033a, aVar);
                int i7 = 0;
                while (true) {
                    er erVar = aVar.f31034b;
                    if (i7 < ((lr) erVar).f40144c) {
                        com.google.android.libraries.navigation.internal.pb.c cVar = (com.google.android.libraries.navigation.internal.pb.c) erVar.get(i7);
                        this.f30974c.b(cVar.a(), cVar);
                        i7++;
                    }
                }
            }
        }
    }

    public final void b(bx bxVar) {
        List list;
        Collection collection = (Collection) this.f30972a.f(bxVar);
        if (collection != null) {
            synchronized (this) {
                list = (List) this.f30976e.remove(bxVar);
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a(bxVar, 0, collection);
                }
            }
            a(collection);
            return;
        }
        ce ceVar = this.f30977f;
        com.google.android.libraries.navigation.internal.qe.k kVarC = ceVar.c(ceVar.f33491b.a(an.GMM_VECTOR_BASE), ca.f32604g, false);
        boolean z6 = (kVarC instanceof com.google.android.libraries.navigation.internal.qd.aa) && ((com.google.android.libraries.navigation.internal.qd.aa) kVarC).t();
        i iVar = new i(new d(this, z6));
        if (z6) {
            kVarC.g(bxVar, iVar, com.google.android.libraries.navigation.internal.qk.b.b());
        } else {
            kVarC.i(bxVar, iVar, false);
        }
    }

    public final void c(com.google.android.libraries.geo.mapcore.api.model.i iVar, e eVar) {
        this.f30973b.a(iVar, eVar);
    }
}
