package com.google.android.libraries.navigation.internal.da;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.db.c;
import com.google.android.libraries.navigation.internal.hi.d;
import com.google.android.libraries.navigation.internal.hi.p;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.io.k;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.no.i;
import com.google.android.libraries.navigation.internal.np.h;
import com.google.android.libraries.navigation.internal.tf.g;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.yc.mf;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er f22392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f22393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f22394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EnumSet f22395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public er f22396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f22397f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f22398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i f22399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n f22400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f22401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private fu f22402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f22403m;

    static {
        ev evVar = new ev();
        com.google.android.libraries.navigation.internal.db.a aVar = com.google.android.libraries.navigation.internal.db.a.BICYCLING;
        com.google.android.libraries.navigation.internal.db.a aVar2 = com.google.android.libraries.navigation.internal.db.a.THREE_DIMENSIONAL;
        com.google.android.libraries.navigation.internal.db.a aVar3 = com.google.android.libraries.navigation.internal.db.a.COVID19;
        com.google.android.libraries.navigation.internal.db.a aVar4 = com.google.android.libraries.navigation.internal.db.a.AIR_QUALITY;
        evVar.e(aVar, fu.q(aVar2, aVar3, aVar4));
        com.google.android.libraries.navigation.internal.db.a aVar5 = com.google.android.libraries.navigation.internal.db.a.TRAFFIC;
        com.google.android.libraries.navigation.internal.db.a aVar6 = com.google.android.libraries.navigation.internal.db.a.TRANSIT;
        evVar.e(aVar5, fu.q(aVar6, aVar3, aVar4));
        evVar.e(aVar6, fu.r(aVar5, aVar2, aVar3, aVar4));
        com.google.android.libraries.navigation.internal.db.a aVar7 = com.google.android.libraries.navigation.internal.db.a.SATELLITE;
        com.google.android.libraries.navigation.internal.db.a aVar8 = com.google.android.libraries.navigation.internal.db.a.TERRAIN;
        evVar.e(aVar7, fu.q(aVar8, aVar2, aVar3));
        evVar.e(aVar8, fu.q(aVar7, aVar2, aVar3));
        com.google.android.libraries.navigation.internal.db.a aVar9 = com.google.android.libraries.navigation.internal.db.a.STREETVIEW;
        evVar.e(aVar9, fu.q(aVar2, aVar3, aVar4));
        evVar.e(aVar2, fu.s(aVar, aVar6, aVar7, aVar8, aVar9, aVar3, aVar4));
        evVar.e(aVar3, fu.s(aVar, aVar5, aVar6, aVar8, aVar7, aVar9, aVar2, aVar4));
        evVar.e(aVar4, fu.s(aVar, aVar5, aVar6, aVar9, aVar2, aVar3, new com.google.android.libraries.navigation.internal.db.a[0]));
        evVar.d();
        f22392a = er.m(aVar5, aVar6, aVar, aVar7, aVar8, aVar3, aVar9, aVar2, aVar4);
    }

    public a(g gVar, d dVar, i iVar, n nVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar2, Map map, b bVar2) {
        this.f22403m = gVar;
        ar.q(dVar);
        this.f22393b = dVar;
        ar.q(iVar);
        this.f22399i = iVar;
        this.f22401k = dVar2;
        this.f22398h = bVar;
        this.f22400j = nVar;
        this.f22394c = map;
        this.f22397f = bVar2;
        EnumSet enumSetJ = dVar.j(y.aA, com.google.android.libraries.navigation.internal.db.a.class);
        Object obj = com.google.android.libraries.navigation.internal.db.a.REALTIME;
        if (enumSetJ.contains(obj)) {
            enumSetJ.remove(obj);
        }
        for (com.google.android.libraries.navigation.internal.db.a aVar : com.google.android.libraries.navigation.internal.db.a.values()) {
            if (!aVar.f22417m) {
                enumSetJ.remove(aVar);
            }
        }
        dVar.o(y.aA, enumSetJ);
        this.f22395d = EnumSet.copyOf(enumSetJ);
        this.f22402l = lx.f40159a;
        int i7 = er.f39868d;
        this.f22396e = lr.f40142a;
    }

    private final EnumSet e(EnumSet enumSet, com.google.android.libraries.navigation.internal.db.a aVar, boolean z6) {
        EnumSet enumSetCopyOf = EnumSet.copyOf(enumSet);
        if (z6) {
            if (this.f22394c.containsKey(aVar)) {
                enumSetCopyOf.removeAll((Collection) this.f22394c.get(aVar));
            }
            enumSetCopyOf.add(aVar);
        } else {
            enumSetCopyOf.remove(aVar);
        }
        return enumSetCopyOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        er erVarQ;
        for (com.google.android.libraries.navigation.internal.db.a aVar : com.google.android.libraries.navigation.internal.db.a.values()) {
            boolean zContains = this.f22395d.contains(aVar);
            switch (aVar) {
                case TRAFFIC:
                    erVarQ = er.q(h.f29429a);
                    break;
                case BICYCLING:
                    erVarQ = er.q(h.f29430b);
                    break;
                case TRANSIT:
                    erVarQ = er.q(h.f29431c);
                    break;
                case SATELLITE:
                    erVarQ = er.q(h.f29432d);
                    break;
                case TERRAIN:
                    erVarQ = er.q(h.f29433e);
                    break;
                case REALTIME:
                    erVarQ = er.q(h.f29434f);
                    break;
                case STREETVIEW:
                    erVarQ = er.q(h.f29435g);
                    break;
                case THREE_DIMENSIONAL:
                    erVarQ = er.q(h.f29436h);
                    break;
                case COVID19:
                    erVarQ = er.q(h.f29437i);
                    break;
                case AIR_QUALITY:
                    em emVar = new em();
                    emVar.h(h.f29438j);
                    emVar.h(h.f29439k);
                    erVarQ = emVar.g();
                    break;
                case WILDFIRES:
                    erVarQ = er.q(h.f29440l);
                    break;
                default:
                    int i7 = er.f39868d;
                    erVarQ = lr.f40142a;
                    break;
            }
            if (aVar.f22418n) {
                int i8 = ((lr) erVarQ).f40144c;
                for (int i9 = 0; i9 < i8; i9++) {
                    h hVar = (h) erVarQ.get(i9);
                    if (this.f22399i.B(hVar) != zContains) {
                        this.f22399i.t(hVar, zContains);
                    }
                }
            }
        }
        if (this.f22395d.contains(com.google.android.libraries.navigation.internal.db.a.SATELLITE)) {
            if (!this.f22399i.B(h.f29432d)) {
                this.f22399i.w();
            }
        } else if (!this.f22395d.contains(com.google.android.libraries.navigation.internal.db.a.TERRAIN)) {
            this.f22399i.v();
        } else if (!this.f22399i.B(h.f29433e)) {
            this.f22399i.z();
        }
        if (this.f22401k.C().f16556q && !this.f22395d.equals(this.f22402l)) {
            this.f22402l = ml.b(this.f22395d);
            this.f22400j.e(new com.google.android.libraries.navigation.internal.jv.i(this.f22402l, this.f22398h));
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f22393b.j(y.aA, com.google.android.libraries.navigation.internal.db.a.class).iterator();
        while (it.hasNext()) {
            sb.append(((com.google.android.libraries.navigation.internal.db.a) it.next()).name());
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        k.a("enabledLayers", sb.toString());
    }

    @Override // com.google.android.libraries.navigation.internal.db.c
    public final boolean b(com.google.android.libraries.navigation.internal.db.a aVar) {
        return this.f22395d.contains(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.db.c
    public final void c(com.google.android.libraries.navigation.internal.db.a aVar, boolean z6) {
        com.google.android.libraries.navigation.internal.db.b bVar;
        EnumSet enumSetE = e(this.f22395d, aVar, z6);
        er erVar = this.f22396e;
        int i7 = ((lr) erVar).f40144c;
        int i8 = 0;
        do {
            if (i8 >= i7) {
                EnumSet enumSetCopyOf = EnumSet.copyOf(this.f22395d);
                this.f22395d = EnumSet.copyOf(enumSetE);
                d(enumSetCopyOf);
                break;
            } else {
                bVar = (com.google.android.libraries.navigation.internal.db.b) erVar.get(i8);
                i8++;
            }
        } while (bVar.b() == enumSetE.contains(bVar.a()));
        a();
        if (this.f22395d.contains(aVar) == z6) {
            d dVar = this.f22393b;
            p pVar = y.aA;
            dVar.o(pVar, e(dVar.j(pVar, com.google.android.libraries.navigation.internal.db.a.class), aVar, z6));
        }
    }

    public final void d(EnumSet enumSet) {
        EnumSet enumSetCopyOf = EnumSet.copyOf(this.f22395d);
        new mf(ml.d(enumSet, enumSetCopyOf), ml.d(enumSetCopyOf, enumSet));
    }
}
