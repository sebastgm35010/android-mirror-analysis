package com.google.android.libraries.navigation.internal.br;

import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.eh;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bd f20851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.io.ag f20852b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.rc.m f20854d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final er f20856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ag f20857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oc.g f20858h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f20859i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.cu.b f20860j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile double f20853c = 0.0d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f20855e = new ArrayDeque(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20861k = 0;

    public t(List list, com.google.android.libraries.navigation.internal.nu.ag agVar, com.google.android.libraries.navigation.internal.oc.g gVar, bd bdVar, com.google.android.libraries.navigation.internal.cu.b bVar, Executor executor, com.google.android.libraries.navigation.internal.rc.m mVar, boolean z6) {
        this.f20856f = er.v(new Comparator() { // from class: com.google.android.libraries.navigation.internal.br.s
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ej ejVar = (ej) obj;
                ej ejVar2 = (ej) obj2;
                bm bmVar = (ejVar.f13731c == 31 ? (eh) ejVar.f13732d : eh.f13722a).f13725c;
                if (bmVar == null) {
                    bmVar = bm.f13465a;
                }
                double d7 = bmVar.f13468c;
                bm bmVar2 = (ejVar2.f13731c == 31 ? (eh) ejVar2.f13732d : eh.f13722a).f13725c;
                if (bmVar2 == null) {
                    bmVar2 = bm.f13465a;
                }
                return Double.compare(d7, bmVar2.f13468c);
            }
        }, list);
        this.f20857g = agVar;
        this.f20858h = gVar;
        this.f20851a = bdVar;
        this.f20860j = bVar;
        this.f20852b = new com.google.android.libraries.navigation.internal.io.ag(executor);
        this.f20854d = mVar;
        this.f20859i = z6;
    }

    public static void b(com.google.android.libraries.navigation.internal.cu.a aVar) {
        aVar.f22126a.a();
        aVar.f22126a.b();
    }

    public final void a() {
        Iterator it = this.f20855e.iterator();
        while (it.hasNext()) {
            b((com.google.android.libraries.navigation.internal.cu.a) it.next());
        }
        this.f20855e.clear();
        this.f20861k = 0;
    }

    public final void c() {
        Iterator it = this.f20855e.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.cu.a) it.next()).f22126a.c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        com.google.android.libraries.navigation.internal.oc.g gVar;
        while (this.f20861k < this.f20856f.size()) {
            ej ejVar = (ej) this.f20856f.get(this.f20861k);
            this.f20861k++;
            if (this.f20855e.size() < 3) {
                bm bmVar = (ejVar.f13731c == 31 ? (eh) ejVar.f13732d : eh.f13722a).f13725c;
                if (bmVar == null) {
                    bmVar = bm.f13465a;
                }
                if (bmVar.f13468c > this.f20853c) {
                    ed edVarA = this.f20860j.a(ejVar.f13731c == 31 ? (eh) ejVar.f13732d : eh.f13722a, this.f20851a);
                    if (!this.f20859i || (gVar = this.f20858h) == null) {
                        this.f20855e.add(new com.google.android.libraries.navigation.internal.cu.a(ejVar, new com.google.android.libraries.navigation.internal.nt.i(((di) this.f20857g).b(edVarA, jn.WORLD_ENCODING_LAT_LNG_E7), this.f20857g)));
                    } else {
                        com.google.android.libraries.navigation.internal.oc.e eVarB = com.google.android.libraries.navigation.internal.oc.f.b();
                        eVarB.b(jn.WORLD_ENCODING_LAT_LNG_E7);
                        this.f20855e.add(new com.google.android.libraries.navigation.internal.cu.a(ejVar, gVar.a(edVarA, eVarB.a())));
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e() {
        return this.f20854d == com.google.android.libraries.navigation.internal.rc.m.GUIDING;
    }
}
