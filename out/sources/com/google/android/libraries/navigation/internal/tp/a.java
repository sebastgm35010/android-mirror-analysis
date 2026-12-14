package com.google.android.libraries.navigation.internal.tp;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.ej.c;
import com.google.android.libraries.navigation.internal.ej.e;
import com.google.android.libraries.navigation.internal.sn.h;
import com.google.android.libraries.navigation.internal.ti.g;
import com.google.android.libraries.navigation.internal.ti.k;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ye.j;

/* JADX INFO: loaded from: classes4.dex */
public class a extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f36738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f36739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bn f36740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f36741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aa.a f36742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final af f36743m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f36744n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f36745o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.se.a f36746p;

    /* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.tp.a$a, reason: collision with other inner class name */
    public final class C0115a extends c<a, C0115a> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final j f36747t = j.e("com.google.android.libraries.navigation.internal.tp.a$a");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public h f36748i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f36749j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public bn f36750k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public com.google.android.libraries.navigation.internal.aa.a f36752m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f36753n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public af f36754o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public b f36755p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f36756q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public com.google.android.libraries.navigation.internal.se.a f36758s;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f36751l = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f36757r = false;

        public final a a() {
            h hVar = this.f36748i;
            if (hVar == null || com.google.android.libraries.navigation.internal.tw.b.b(hVar)) {
                this.f36750k = null;
                k kVar = this.f23963c;
                if (kVar.f36630a == g.INSPECT_STEP) {
                    com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j(kVar);
                    jVar.f36625a = g.FREE_MOVEMENT;
                    b(jVar.a());
                }
            } else {
                bn bnVar = hVar.c().f34055c;
                bd bdVar = hVar.c().f34054b;
                if (bnVar == null) {
                    ((com.google.android.libraries.navigation.internal.ye.h) f36747t.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1853)).p("No current step, despite no message to show.");
                } else if (this.f36751l) {
                    this.f36750k = bnVar;
                } else {
                    bn bnVar2 = this.f36750k;
                    if (bnVar2 == null || !bdVar.P(bnVar2) || this.f36750k.f21041i < bnVar.f21041i) {
                        this.f36750k = bnVar;
                        k kVar2 = this.f23963c;
                        if (kVar2.f36630a == g.INSPECT_STEP) {
                            com.google.android.libraries.navigation.internal.ti.j jVar2 = new com.google.android.libraries.navigation.internal.ti.j(kVar2);
                            jVar2.f36625a = g.FOLLOWING;
                            b(jVar2.a());
                        } else {
                            com.google.android.libraries.navigation.internal.ti.j jVar3 = new com.google.android.libraries.navigation.internal.ti.j(kVar2);
                            jVar3.f36625a = g.FREE_MOVEMENT;
                            b(jVar3.a());
                        }
                    }
                }
            }
            h hVar2 = this.f36748i;
            if (this.f36750k == null && hVar2 != null && !com.google.android.libraries.navigation.internal.tw.b.b(hVar2)) {
                ((com.google.android.libraries.navigation.internal.ye.h) f36747t.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1852)).p("headerStep can only return null when we aren't navigating, or when we aren't showing a message.");
            }
            bn bnVar3 = this.f36750k;
            if (bnVar3 != null && hVar2 != null && !hVar2.c().f34054b.P(bnVar3)) {
                ((com.google.android.libraries.navigation.internal.ye.h) f36747t.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1851)).p("headerStep must return a step on the current route");
            }
            if (hVar2 != null && this.f36750k == null && this.f23963c.f36630a == g.INSPECT_STEP) {
                ((com.google.android.libraries.navigation.internal.ye.h) f36747t.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1850)).p("headerStep must be non-null when inspecting a step");
            }
            return new a(this);
        }

        public final void b(k kVar) {
            g gVar = kVar.f36630a;
            if (gVar != g.FREE_MOVEMENT) {
                this.f36751l = gVar != g.INSPECT_STEP;
            }
            this.f23963c = kVar;
        }

        public final void c(h hVar) {
            this.f36748i = hVar;
            b bVar = this.f36755p;
            if (hVar == null || bVar == null) {
                return;
            }
            bd bdVar = hVar.c().f34054b;
            this.f36754o = bVar.f36769k;
            int i7 = bVar.f36761c;
            if (i7 >= 0 && i7 < bdVar.k()) {
                bn bnVarV = bdVar.v(i7);
                if (bnVarV.hashCode() == bVar.f36762d) {
                    this.f36750k = bnVarV;
                }
            }
            this.f36755p = null;
        }
    }

    public a(C0115a c0115a) {
        super(c0115a);
        this.f36738h = c0115a.f36748i;
        this.f36739i = c0115a.f36749j;
        this.f36740j = c0115a.f36750k;
        this.f36741k = c0115a.f36751l;
        this.f36742l = c0115a.f36752m;
        this.f36745o = c0115a.f36753n;
        this.f36743m = c0115a.f36754o;
        this.f36744n = c0115a.f36757r;
        this.f36746p = c0115a.f36758s;
    }

    public final al b() {
        h hVar = this.f36738h;
        if (hVar == null) {
            return null;
        }
        return hVar.c().f34054b.f20980h;
    }

    public final boolean c() {
        return this.f36738h != null;
    }

    public final String toString() {
        ak akVarA = a();
        akVarA.g("navState", this.f36738h);
        ak akVarE = akVarA.e("useNightMode", this.f36739i);
        akVarE.g("headerStep", this.f36740j);
        akVarE.g("arrivedAtPlacemark", this.f36742l);
        ak akVarE2 = akVarE.e("isPrearrived", this.f36745o);
        akVarE2.g("directionsStorageItem", this.f36743m);
        ak akVarE3 = akVarE2.e("showEnrouteFabTutorial", this.f36744n);
        akVarE3.g("navigationDashboardStorageItem", this.f36746p);
        return akVarE3.toString();
    }
}
