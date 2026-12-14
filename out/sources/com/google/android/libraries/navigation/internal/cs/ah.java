package com.google.android.libraries.navigation.internal.cs;

import android.content.Context;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ace.cf;
import com.google.android.libraries.navigation.internal.ace.ch;
import com.google.android.libraries.navigation.internal.ace.cq;
import com.google.android.libraries.navigation.internal.ace.cr;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.ii;
import com.google.android.libraries.navigation.internal.ace.ik;
import com.google.android.libraries.navigation.internal.ace.il;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fy f21896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final er f21897b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21898h = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cs.ah");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.au f21899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nt.l f21900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f21901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f21903g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f21904i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f21905j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21906k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final br f21907l = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.v
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            ah ahVar = this.f22108a;
            int color = ahVar.f21902f ? ahVar.f21901e.getResources().getColor(com.google.android.libraries.navigation.internal.qa.b.f33184a) : -1;
            fv fvVar = (fv) fy.f12099a.q();
            da daVar = (da) db.f11764a.q();
            if (!daVar.f15117b.G()) {
                daVar.x();
            }
            db dbVar = (db) daVar.f15117b;
            dbVar.f11766b |= 1;
            dbVar.f11767c = 0;
            eh ehVar = (eh) em.f11905a.q();
            ii iiVar = (ii) il.f12319b.q();
            if (!iiVar.f15117b.G()) {
                iiVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar = iiVar.f15117b;
            il ilVar = (il) biVar;
            ilVar.f12321c |= 4;
            ilVar.f12324f = color;
            if (!biVar.G()) {
                iiVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar2 = iiVar.f15117b;
            il ilVar2 = (il) biVar2;
            ilVar2.f12321c |= 64;
            ilVar2.f12329k = 1;
            if (!biVar2.G()) {
                iiVar.x();
            }
            il.d((il) iiVar.f15117b);
            if (!iiVar.f15117b.G()) {
                iiVar.x();
            }
            il.e((il) iiVar.f15117b);
            if (!iiVar.f15117b.G()) {
                iiVar.x();
            }
            il.f((il) iiVar.f15117b);
            if (!iiVar.f15117b.G()) {
                iiVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar3 = iiVar.f15117b;
            il ilVar3 = (il) biVar3;
            ilVar3.f12321c |= 8192;
            ilVar3.f12338t = 2.0f;
            if (!biVar3.G()) {
                iiVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar4 = iiVar.f15117b;
            il ilVar4 = (il) biVar4;
            ilVar4.f12321c |= 16384;
            ilVar4.f12339u = 2.0f;
            int i7 = ik.f12316c;
            if (!biVar4.G()) {
                iiVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar5 = iiVar.f15117b;
            il ilVar5 = (il) biVar5;
            if (i7 == 0) {
                throw null;
            }
            ilVar5.f12334p = i7;
            ilVar5.f12321c |= 2048;
            if (!biVar5.G()) {
                iiVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar6 = iiVar.f15117b;
            il ilVar6 = (il) biVar6;
            ilVar6.f12321c |= 32;
            ilVar6.f12327i = 7;
            if (!biVar6.G()) {
                iiVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar7 = iiVar.f15117b;
            il ilVar7 = (il) biVar7;
            ilVar7.f12321c |= 16;
            ilVar7.f12326h = 3;
            if (!biVar7.G()) {
                iiVar.x();
            }
            il.g((il) iiVar.f15117b);
            if (!iiVar.f15117b.G()) {
                iiVar.x();
            }
            il.h((il) iiVar.f15117b);
            iiVar.c(ah.f21897b);
            if (!ehVar.f15117b.G()) {
                ehVar.x();
            }
            em emVar = (em) ehVar.f15117b;
            il ilVar8 = (il) iiVar.v();
            ilVar8.getClass();
            emVar.f11913h = ilVar8;
            emVar.f11907b |= 32;
            if (!daVar.f15117b.G()) {
                daVar.x();
            }
            db dbVar2 = (db) daVar.f15117b;
            em emVar2 = (em) ehVar.v();
            emVar2.getClass();
            dbVar2.f11769e = emVar2;
            dbVar2.f11766b |= 4;
            fvVar.c(daVar);
            af afVar = new af(ahVar, (fy) fvVar.v());
            ahVar.f21903g.add(afVar);
            return afVar;
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final br f21908m = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.w
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            ah ahVar = this.f22109a;
            af afVar = new af(ahVar, ah.f21896a);
            ahVar.f21903g.add(afVar);
            return afVar;
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final br f21909n = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.x
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            ah ahVar = this.f22110a;
            af afVarA = ahVar.a(ag.CAR, false);
            ahVar.f21903g.add(afVarA);
            return afVarA;
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final br f21910o = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.y
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            ah ahVar = this.f22111a;
            af afVarA = ahVar.a(ag.PHONE, false);
            ahVar.f21903g.add(afVarA);
            return afVarA;
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final br f21911p = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.z
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            ah ahVar = this.f22112a;
            af afVarA = ahVar.a(ag.CAR, true);
            ahVar.f21903g.add(afVarA);
            return afVarA;
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final br f21912q = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.aa
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            ah ahVar = this.f21884a;
            af afVarA = ahVar.a(ag.PHONE, true);
            ahVar.f21903g.add(afVarA);
            return afVarA;
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final br f21913r = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.ab
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            ah ahVar = this.f21885a;
            af afVar = new af(ahVar, fy.f12099a);
            ahVar.f21903g.add(afVar);
            return afVar;
        }
    });

    static {
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar = (em) ehVar.f15117b;
        emVar.f11907b |= 1;
        emVar.f11908c = ViewCompat.MEASURED_STATE_MASK;
        cf cfVar = (cf) ch.f11671a.q();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = cfVar.f15117b;
        ch chVar = (ch) biVar;
        chVar.f11673b |= 4;
        chVar.f11676e = 100;
        if (!biVar.G()) {
            cfVar.x();
        }
        ch chVar2 = (ch) cfVar.f15117b;
        chVar2.f11673b |= 1;
        chVar2.f11674c = 11;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar2 = (em) ehVar.f15117b;
        ch chVar3 = (ch) cfVar.v();
        chVar3.getClass();
        emVar2.f11912g = chVar3;
        emVar2.f11907b |= 16;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar3 = (em) ehVar.v();
        emVar3.getClass();
        dbVar2.f11769e = emVar3;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        f21896a = (fy) fvVar.v();
        f21897b = er.t(com.google.android.libraries.navigation.internal.ace.b.BOTTOM_RIGHT, com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT, com.google.android.libraries.navigation.internal.ace.b.TOP_RIGHT, com.google.android.libraries.navigation.internal.ace.b.TOP_LEFT);
    }

    public ah(Context context, com.google.android.libraries.navigation.internal.nu.au auVar, boolean z6) {
        this.f21899c = auVar;
        this.f21900d = new com.google.android.libraries.navigation.internal.nt.j(auVar);
        this.f21901e = context;
        this.f21902f = z6;
    }

    private final af o(String str, int i7) {
        l lVar = new l(str, Integer.valueOf(i7));
        if (this.f21905j.containsKey(lVar)) {
            return (af) this.f21905j.get(lVar);
        }
        af afVar = new af(this, p(str, i7));
        this.f21905j.put(lVar, afVar);
        return afVar;
    }

    private static fy p(String str, int i7) {
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        cq cqVar = (cq) cr.f11706a.q();
        if (!cqVar.f15117b.G()) {
            cqVar.x();
        }
        cr crVar = (cr) cqVar.f15117b;
        str.getClass();
        crVar.f11708b |= 1;
        crVar.f11709c = str;
        if (!cqVar.f15117b.G()) {
            cqVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = cqVar.f15117b;
        cr crVar2 = (cr) biVar;
        crVar2.f11708b |= 16;
        crVar2.f11713g = i7;
        if (!biVar.G()) {
            cqVar.x();
        }
        cr crVar3 = (cr) cqVar.f15117b;
        crVar3.f11708b |= 32;
        crVar3.f11714h = i7;
        ehVar.c(cqVar);
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar = (em) ehVar.v();
        emVar.getClass();
        dbVar2.f11769e = emVar;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        return (fy) fvVar.v();
    }

    public final af a(ag agVar, boolean z6) {
        int color;
        if (z6) {
            color = true != this.f21902f ? ViewCompat.MEASURED_STATE_MASK : -1;
        } else {
            color = this.f21901e.getResources().getColor(this.f21902f ? com.google.android.libraries.navigation.internal.f.b.f24201c : com.google.android.libraries.navigation.internal.f.b.f24202d);
        }
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = ehVar.f15117b;
        em emVar = (em) biVar;
        emVar.f11907b |= 1;
        emVar.f11908c = color;
        if (!biVar.G()) {
            ehVar.x();
        }
        em emVar2 = (em) ehVar.f15117b;
        emVar2.f11907b |= 2;
        emVar2.f11909d = 0;
        cf cfVar = (cf) ch.f11671a.q();
        ag agVar2 = ag.PHONE;
        int i7 = agVar.f21893c;
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = cfVar.f15117b;
        ch chVar = (ch) biVar2;
        chVar.f11673b |= 1;
        chVar.f11674c = i7;
        if (!biVar2.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = cfVar.f15117b;
        ch chVar2 = (ch) biVar3;
        chVar2.f11673b |= 32;
        chVar2.f11678g = 22;
        if (!biVar3.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar4 = cfVar.f15117b;
        ch chVar3 = (ch) biVar4;
        chVar3.f11673b |= 2;
        chVar3.f11675d = 1;
        if (!biVar4.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar5 = cfVar.f15117b;
        ch chVar4 = (ch) biVar5;
        chVar4.f11673b |= 4;
        chVar4.f11676e = 100;
        if (!biVar5.G()) {
            cfVar.x();
        }
        ch chVar5 = (ch) cfVar.f15117b;
        chVar5.f11673b |= 8;
        chVar5.f11677f = 0;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar3 = (em) ehVar.f15117b;
        ch chVar6 = (ch) cfVar.v();
        chVar6.getClass();
        emVar3.f11912g = chVar6;
        emVar3.f11907b |= 16;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar4 = (em) ehVar.v();
        emVar4.getClass();
        dbVar2.f11769e = emVar4;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        return new af(this, (fy) fvVar.v());
    }

    public final com.google.android.libraries.navigation.internal.nu.an b() {
        if (this.f21906k) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 137)).p("Attempted to use Jamcident Callout background style after it has been destroyed.");
        }
        return ((af) this.f21907l.a()).a();
    }

    public final com.google.android.libraries.navigation.internal.nu.an c(String str, ag agVar) {
        return o(str, agVar.f21894d).a();
    }

    public final com.google.android.libraries.navigation.internal.nu.an d() {
        if (this.f21906k) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 138)).p("Attempted to use Jamcident Callout spacer style after it has been destroyed.");
        }
        return ((af) this.f21908m.a()).a();
    }

    public final com.google.android.libraries.navigation.internal.nu.an e(String str, ag agVar) {
        ag agVar2 = ag.PHONE;
        return o(str, agVar.f21895e).a();
    }

    public final com.google.android.libraries.navigation.internal.nu.an f(ag agVar) {
        if (this.f21906k) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 140)).p("Attempted to use Jamcident Callout text style after it has been destroyed.");
        }
        int iOrdinal = agVar.ordinal();
        if (iOrdinal == 0) {
            return ((af) this.f21910o.a()).a();
        }
        if (iOrdinal == 1) {
            return ((af) this.f21909n.a()).a();
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(139)).s("Attempt to create a style for an unsupported style type: %s", agVar);
        return ((af) this.f21913r.a()).a();
    }

    public final com.google.android.libraries.navigation.internal.nu.an g(ag agVar) {
        if (this.f21906k) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 142)).p("Attempted to use Jamcident Callout text style after it has been destroyed.");
        }
        int iOrdinal = agVar.ordinal();
        if (iOrdinal == 0) {
            return ((af) this.f21912q.a()).a();
        }
        if (iOrdinal == 1) {
            return ((af) this.f21911p.a()).a();
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(141)).s("Attempt to create a style for an unsupported style type: %s", agVar);
        return ((af) this.f21913r.a()).a();
    }

    public final com.google.android.libraries.navigation.internal.nx.d h() {
        return ((af) this.f21907l.a()).b();
    }

    public final com.google.android.libraries.navigation.internal.nx.d i(String str, ag agVar) {
        return new af(this, p(str, agVar.f21894d)).b();
    }

    public final com.google.android.libraries.navigation.internal.nx.d j() {
        return ((af) this.f21908m.a()).b();
    }

    public final com.google.android.libraries.navigation.internal.nx.d k(String str, ag agVar) {
        return new af(this, p(str, agVar.f21894d)).b();
    }

    public final com.google.android.libraries.navigation.internal.nx.d l(ag agVar) {
        int iOrdinal = agVar.ordinal();
        if (iOrdinal == 0) {
            return ((af) this.f21910o.a()).b();
        }
        if (iOrdinal == 1) {
            return ((af) this.f21909n.a()).b();
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(143)).s("Attempt to create a style for an unsupported style type: %s", agVar);
        return ((af) this.f21913r.a()).b();
    }

    public final com.google.android.libraries.navigation.internal.nx.d m(ag agVar) {
        int iOrdinal = agVar.ordinal();
        if (iOrdinal == 0) {
            return ((af) this.f21912q.a()).b();
        }
        if (iOrdinal == 1) {
            return ((af) this.f21911p.a()).b();
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f21898h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(144)).s("Attempt to create a style for an unsupported style type: %s", agVar);
        return ((af) this.f21913r.a()).b();
    }

    public final void n() {
        if (this.f21906k) {
            return;
        }
        Iterator it = this.f21903g.iterator();
        while (it.hasNext()) {
            ((af) it.next()).d();
        }
        this.f21903g.clear();
        Iterator it2 = this.f21904i.iterator();
        if (it2.hasNext()) {
            throw null;
        }
        this.f21904i.clear();
        Iterator it3 = this.f21905j.values().iterator();
        while (it3.hasNext()) {
            ((af) it3.next()).d();
        }
        this.f21905j.clear();
        this.f21906k = true;
    }
}
