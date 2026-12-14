package com.google.android.libraries.navigation.internal.aeu;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
final class bo implements com.google.android.libraries.navigation.internal.aer.ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bh f18583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f18584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.ag f18585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.g f18586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f18587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.cp f18588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bi f18589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile List f18590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.bm f18591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.co f18592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.co f18593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public db f18594l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public t f18597o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile db f18598p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.cl f18600r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public al f18601s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.aj f18602t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f18603u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final s f18604v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final n f18605w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ak f18606x;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Collection f18595m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ax f18596n = new ay(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.aer.s f18599q = com.google.android.libraries.navigation.internal.aer.s.a(com.google.android.libraries.navigation.internal.aer.r.IDLE);

    public bo(List list, String str, ak akVar, s sVar, ScheduledExecutorService scheduledExecutorService, com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.aer.cp cpVar, bh bhVar, com.google.android.libraries.navigation.internal.aer.ag agVar, n nVar, com.google.android.libraries.navigation.internal.aer.aj ajVar, com.google.android.libraries.navigation.internal.aer.g gVar, List list2) {
        com.google.android.libraries.navigation.internal.ya.ar.r(list, "addressGroups");
        com.google.android.libraries.navigation.internal.ya.ar.b(!list.isEmpty(), "addressGroups is empty");
        c(list, "addressGroups contains null entry");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f18590h = listUnmodifiableList;
        this.f18589g = new bi(listUnmodifiableList);
        this.f18603u = str;
        this.f18606x = akVar;
        this.f18604v = sVar;
        this.f18584b = scheduledExecutorService;
        this.f18591i = (com.google.android.libraries.navigation.internal.ya.bm) brVar.a();
        this.f18588f = cpVar;
        this.f18583a = bhVar;
        this.f18585c = agVar;
        this.f18605w = nVar;
        this.f18602t = ajVar;
        this.f18586d = gVar;
        this.f18587e = list2;
    }

    public static void c(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.ya.ar.r(it.next(), str);
        }
    }

    public static final String j(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(clVar.f18435g);
        if (clVar.f18436h != null) {
            sb.append("(");
            sb.append(clVar.f18436h);
            sb.append(")");
        }
        if (clVar.f18437i != null) {
            sb.append("[");
            sb.append(clVar.f18437i);
            sb.append("]");
        }
        return sb.toString();
    }

    public final q a() {
        db dbVar = this.f18598p;
        if (dbVar != null) {
            return dbVar;
        }
        this.f18588f.execute(new ba(this));
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.al
    public final com.google.android.libraries.navigation.internal.aer.aj b() {
        return this.f18602t;
    }

    public final void d(com.google.android.libraries.navigation.internal.aer.r rVar) {
        this.f18588f.d();
        e(com.google.android.libraries.navigation.internal.aer.s.a(rVar));
    }

    public final void e(com.google.android.libraries.navigation.internal.aer.s sVar) {
        this.f18588f.d();
        if (this.f18599q.f18461a != sVar.f18461a) {
            com.google.android.libraries.navigation.internal.ya.ar.l(this.f18599q.f18461a != com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN, "Cannot transition out of SHUTDOWN to ".concat(sVar.toString()));
            this.f18599q = sVar;
            bh bhVar = this.f18583a;
            com.google.android.libraries.navigation.internal.ya.ar.l(true, "listener is null");
            ((cl) bhVar).f18643a.a(sVar);
        }
    }

    public final void f() {
        this.f18588f.execute(new be(this));
    }

    public final void g(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        this.f18588f.execute(new bd(this, clVar));
    }

    public final void h() {
        com.google.android.libraries.navigation.internal.aer.ac acVar;
        this.f18588f.d();
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f18592j == null, "Should have no reconnectTask scheduled");
        bi biVar = this.f18589g;
        if (biVar.f18573b == 0 && biVar.f18574c == 0) {
            com.google.android.libraries.navigation.internal.ya.bm bmVar = this.f18591i;
            bmVar.c();
            bmVar.d();
        }
        SocketAddress socketAddressA = this.f18589g.a();
        if (socketAddressA instanceof com.google.android.libraries.navigation.internal.aer.ac) {
            com.google.android.libraries.navigation.internal.aer.ac acVar2 = (com.google.android.libraries.navigation.internal.aer.ac) socketAddressA;
            acVar = acVar2;
            socketAddressA = acVar2.f18309a;
        } else {
            acVar = null;
        }
        bi biVar2 = this.f18589g;
        com.google.android.libraries.navigation.internal.aer.c cVar = ((com.google.android.libraries.navigation.internal.aer.z) biVar2.f18572a.get(biVar2.f18573b)).f18473c;
        String str = (String) cVar.a(com.google.android.libraries.navigation.internal.aer.z.f18471a);
        r rVar = new r();
        if (str == null) {
            str = this.f18603u;
        }
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "authority");
        rVar.f18857a = str;
        com.google.android.libraries.navigation.internal.ya.ar.r(cVar, "eagAttributes");
        rVar.f18858b = cVar;
        rVar.f18859c = null;
        rVar.f18860d = acVar;
        bn bnVar = new bn();
        bnVar.f18582a = this.f18602t;
        bg bgVar = new bg(this.f18604v.a(socketAddressA, rVar, bnVar));
        bnVar.f18582a = bgVar.b();
        com.google.android.libraries.navigation.internal.aer.ag.a(this.f18585c.f18330d, bgVar);
        this.f18597o = bgVar;
        this.f18595m.add(bgVar);
        this.f18588f.c(bgVar.a(new bm(this, bgVar)));
        this.f18586d.b(2, "Started transport {0}", bnVar.f18582a);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarD = com.google.android.libraries.navigation.internal.ya.al.b(this).d("logId", this.f18602t.f18333a);
        akVarD.g("addressGroups", this.f18590h);
        return akVarD.toString();
    }
}
