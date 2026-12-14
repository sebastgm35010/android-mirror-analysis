package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.abb.nl;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.google.android.libraries.navigation.internal.afc.fb;
import com.google.android.libraries.navigation.internal.afc.fg;
import com.google.android.libraries.navigation.internal.afc.fo;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.hc.ad;
import com.google.android.libraries.navigation.internal.kd.ah;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yv.bh;
import com.google.android.libraries.navigation.internal.yv.cx;
import com.google.android.libraries.navigation.internal.yv.cz;
import com.google.android.libraries.navigation.internal.yv.da;
import com.google.android.libraries.navigation.internal.yv.dc;
import com.google.android.libraries.navigation.internal.yv.de;
import com.google.android.libraries.navigation.internal.yv.dh;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35746a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sm.h");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f35747b = TimeUnit.HOURS.toMillis(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator f35748c = new Comparator() { // from class: com.google.android.libraries.navigation.internal.sm.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.valueOf(h.c((nl) obj)).compareTo(Long.valueOf(h.c((nl) obj2)));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f35749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bl f35750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final aa f35751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f35752g = new fo();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f35753h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f35754i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayList f35755j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f35756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f35757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f35758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f35759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ad f35760o;

    public h(com.google.android.libraries.navigation.internal.kc.b bVar, bl blVar, aa aaVar, com.google.android.libraries.navigation.internal.hc.ab abVar) {
        this.f35749d = bVar;
        this.f35750e = blVar;
        this.f35751f = aaVar;
        com.google.android.libraries.navigation.internal.go.j jVar = (com.google.android.libraries.navigation.internal.go.j) com.google.android.libraries.navigation.internal.go.k.f25088a.q();
        long j7 = aaVar.f35689a.C;
        if (!jVar.f15117b.G()) {
            jVar.x();
        }
        com.google.android.libraries.navigation.internal.go.k kVar = (com.google.android.libraries.navigation.internal.go.k) jVar.f15117b;
        kVar.f25090b |= 4;
        kVar.f25093e = j7;
        com.google.android.libraries.navigation.internal.go.k kVar2 = (com.google.android.libraries.navigation.internal.go.k) jVar.v();
        int i7 = com.google.android.libraries.navigation.internal.go.h.f25073b;
        synchronized (abVar) {
            try {
                com.google.android.libraries.navigation.internal.gt.c cVarB = abVar.b();
                cVarB.a(kVar2);
                com.google.android.libraries.navigation.internal.go.i iVar = new com.google.android.libraries.navigation.internal.gt.e(abVar.b()).f25249a;
                bb bbVar = (bb) iVar.H(5);
                bbVar.z(iVar);
                com.google.android.libraries.navigation.internal.go.f fVar = (com.google.android.libraries.navigation.internal.go.f) bbVar;
                if (!fVar.f15117b.G()) {
                    fVar.x();
                }
                bi biVar = fVar.f15117b;
                com.google.android.libraries.navigation.internal.go.i iVar2 = (com.google.android.libraries.navigation.internal.go.i) biVar;
                iVar2.f25078b |= 1;
                iVar2.f25079c = false;
                if (!biVar.G()) {
                    fVar.x();
                }
                com.google.android.libraries.navigation.internal.go.i iVar3 = (com.google.android.libraries.navigation.internal.go.i) fVar.f15117b;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                iVar3.f25086j = i8;
                iVar3.f25078b |= 128;
                cVarB.f25237a = (com.google.android.libraries.navigation.internal.go.i) fVar.v();
                this.f35760o = abVar.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    static long c(nl nlVar) {
        long jMin;
        int i7;
        dh dhVar = nlVar.f9485d;
        if (dhVar == null) {
            dhVar = dh.f41692a;
        }
        if (dhVar.f41696d.size() <= 0) {
            jMin = Long.MAX_VALUE;
        } else {
            dh dhVar2 = nlVar.f9485d;
            if (dhVar2 == null) {
                dhVar2 = dh.f41692a;
            }
            da daVar = (da) dhVar2.f41696d.get(0);
            int i8 = daVar.f41678b;
            if (i8 == 0) {
                i7 = cz.f41673e;
            } else if (i8 == 1) {
                i7 = cz.f41669a;
            } else if (i8 == 2) {
                i7 = cz.f41670b;
            } else if (i8 != 3) {
                i7 = i8 != 4 ? 0 : cz.f41672d;
            } else {
                i7 = cz.f41671c;
            }
            if (i7 == 0) {
                throw null;
            }
            int i9 = i7 - 1;
            if (i9 == 0) {
                if ((i8 == 1 ? (dc) daVar.f41679c : dc.f41681a).f41683b.size() > 0) {
                    jMin = ((bh) (daVar.f41678b == 1 ? (dc) daVar.f41679c : dc.f41681a).f41683b.get(0)).f41530e;
                } else {
                    jMin = Long.MAX_VALUE;
                }
            } else if (i9 == 1) {
                ed edVar = (i8 == 2 ? (cx) daVar.f41679c : cx.f41661a).f41667f;
                if (edVar == null) {
                    edVar = ed.f15260a;
                }
                jMin = com.google.android.libraries.navigation.internal.adj.d.a(edVar);
            } else if (i9 != 3) {
                jMin = Long.MAX_VALUE;
            } else {
                ed edVar2 = (i8 == 4 ? (de) daVar.f41679c : de.f41684a).f41686b;
                if (edVar2 == null) {
                    edVar2 = ed.f15260a;
                }
                jMin = com.google.android.libraries.navigation.internal.adj.d.a(edVar2);
            }
        }
        com.google.android.libraries.navigation.internal.abk.d dVar = nlVar.f9486e;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.abk.d.f10670a;
        }
        if (dVar.f10672b.size() > 0) {
            com.google.android.libraries.navigation.internal.abk.d dVar2 = nlVar.f9486e;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.abk.d.f10670a;
            }
            ed edVar3 = ((com.google.android.libraries.navigation.internal.abk.c) dVar2.f10672b.get(0)).f10667b;
            if (edVar3 == null) {
                edVar3 = ed.f15260a;
            }
            jMin = Math.min(jMin, com.google.android.libraries.navigation.internal.adj.d.a(edVar3));
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    private final synchronized void j(nl nlVar, com.google.android.libraries.navigation.internal.gs.b bVar) {
        this.f35752g.put(nlVar, bVar);
    }

    final synchronized int a() {
        try {
            if (!this.f35754i.isEmpty()) {
                this.f35754i.size();
                Iterator it = this.f35754i.iterator();
                while (it.hasNext()) {
                    e((nl) it.next());
                }
                this.f35754i.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f35755j.size();
    }

    final synchronized int b() {
        try {
            if (!this.f35753h.isEmpty()) {
                this.f35753h.size();
                Map map = this.f35752g;
                ((com.google.android.libraries.navigation.internal.afc.k) map).keySet().removeAll(this.f35753h);
                this.f35753h.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return ((fo) this.f35752g).f19863h;
    }

    final synchronized void d(StringBuilder sb, long j7) {
        if (j7 == 0) {
            return;
        }
        int iB = b();
        int iA = a();
        sb.append(", GWS successful rpcs: ");
        sb.append(this.f35757l);
        sb.append(" (");
        long j8 = this.f35757l;
        long j9 = f35747b;
        sb.append((j8 * j9) / j7);
        sb.append(" per hour), GWS successful bytes: ");
        sb.append(this.f35758m);
        sb.append(" (");
        sb.append((this.f35758m * j9) / j7);
        sb.append(" per hour), GWS failed rpcs: ");
        sb.append(this.f35759n);
        sb.append(" (");
        sb.append((((long) this.f35759n) * j9) / j7);
        sb.append(" per hour), GWS in-flight rpcs: ");
        sb.append(iB);
        sb.append(", GWS pending requests: ");
        sb.append(iA);
    }

    final synchronized void e(nl nlVar) {
        int iBinarySearch = Collections.binarySearch(this.f35755j, nlVar, f35748c);
        if (iBinarySearch < 0) {
            iBinarySearch = -(iBinarySearch + 1);
        }
        this.f35755j.add(iBinarySearch, nlVar);
        this.f35755j.size();
    }

    public final synchronized void f(nl nlVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        try {
            ((com.google.android.libraries.navigation.internal.kb.h) this.f35749d.a(ah.f27362g)).a(false);
            ((com.google.android.libraries.navigation.internal.kb.j) this.f35749d.a(ah.f27363h)).b(oVar.f25229p.ordinal());
            if (!this.f35756k) {
                this.f35753h.add(nlVar);
                this.f35754i.add(nlVar);
            }
            this.f35759n++;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g(nl nlVar) {
        int iO;
        try {
            ((com.google.android.libraries.navigation.internal.kb.h) this.f35749d.a(ah.f27362g)).a(true);
            this.f35753h.add(nlVar);
            this.f35757l++;
            long j7 = this.f35758m;
            if (nlVar.G()) {
                iO = nlVar.o(null);
                if (iO < 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
                }
            } else {
                int iO2 = nlVar.am & Integer.MAX_VALUE;
                if (iO2 == Integer.MAX_VALUE) {
                    iO2 = nlVar.o(null);
                    if (iO2 < 0) {
                        throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO2, "serialized size must be non-negative, was "));
                    }
                    nlVar.am = (nlVar.am & Integer.MIN_VALUE) | iO2;
                }
                iO = iO2;
            }
            this.f35758m = j7 + ((long) iO);
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void h() {
        try {
            ar.k(!this.f35756k);
            this.f35756k = true;
            ((com.google.android.libraries.navigation.internal.kb.i) this.f35749d.a(ah.f27367l)).b(b() + a());
            this.f35755j.clear();
            gi giVarListIterator = ((fb) ((com.google.android.libraries.navigation.internal.afc.k) this.f35752g).values()).listIterator();
            while (giVarListIterator.hasNext()) {
                ((com.google.android.libraries.navigation.internal.gs.b) giVarListIterator.next()).a();
            }
            this.f35752g.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void i(long j7, boolean z6) {
        int iO;
        int iO2;
        ar.k(!this.f35756k);
        if (a() == 0) {
            b();
            return;
        }
        long millis = j7 - TimeUnit.SECONDS.toMillis(this.f35751f.f35689a.f41824i);
        while (!this.f35755j.isEmpty() && c((nl) this.f35755j.get(0)) < millis) {
            TimeUnit.MILLISECONDS.toSeconds(j7 - c((nl) this.f35755j.get(0)));
            this.f35755j.remove(0);
            ((com.google.android.libraries.navigation.internal.kb.i) this.f35749d.a(ah.f27365j)).a();
        }
        int i7 = this.f35751f.f35689a.O;
        if (i7 > 0) {
            b();
            gi giVarListIterator = ((fg) ((com.google.android.libraries.navigation.internal.afc.k) this.f35752g).keySet()).listIterator();
            long j8 = 0;
            while (giVarListIterator.hasNext()) {
                nl nlVar = (nl) giVarListIterator.next();
                if (nlVar.G()) {
                    iO2 = nlVar.o(null);
                    if (iO2 < 0) {
                        throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO2, "serialized size must be non-negative, was "));
                    }
                } else {
                    int iO3 = nlVar.am & Integer.MAX_VALUE;
                    if (iO3 == Integer.MAX_VALUE) {
                        iO3 = nlVar.o(null);
                        if (iO3 < 0) {
                            throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO3, "serialized size must be non-negative, was "));
                        }
                        nlVar.am = (nlVar.am & Integer.MIN_VALUE) | iO3;
                    }
                    iO2 = iO3;
                }
                j8 += (long) iO2;
            }
            int size = this.f35755j.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                nl nlVar2 = (nl) this.f35755j.get(size);
                if (nlVar2.G()) {
                    iO = nlVar2.o(null);
                    if (iO < 0) {
                        throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
                    }
                } else {
                    int iO4 = nlVar2.am & Integer.MAX_VALUE;
                    if (iO4 == Integer.MAX_VALUE) {
                        iO4 = nlVar2.o(null);
                        if (iO4 < 0) {
                            throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO4, "serialized size must be non-negative, was "));
                        }
                        nlVar2.am = (nlVar2.am & Integer.MIN_VALUE) | iO4;
                    }
                    iO = iO4;
                }
                j8 += (long) iO;
                if (j8 > i7) {
                    int i8 = size + 1;
                    this.f35755j.subList(0, i8).clear();
                    ((com.google.android.libraries.navigation.internal.kb.i) this.f35749d.a(ah.f27366k)).b(i8);
                    break;
                }
            }
        }
        while (!this.f35755j.isEmpty()) {
            int size2 = this.f35755j.size() - 1;
            nl nlVar3 = (nl) this.f35755j.get(size2);
            if (b() >= this.f35751f.f35689a.B) {
                if (!z6) {
                    break;
                }
                ((com.google.android.libraries.navigation.internal.kb.i) this.f35749d.a(ah.f27364i)).a();
                break;
            }
            if (nlVar3.G()) {
                int iO5 = nlVar3.o(null);
                if (iO5 < 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO5, "serialized size must be non-negative, was "));
                }
            } else if ((nlVar3.am & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
                continue;
            } else {
                int iO6 = nlVar3.o(null);
                if (iO6 < 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO6, "serialized size must be non-negative, was "));
                }
                nlVar3.am = iO6 | (nlVar3.am & Integer.MIN_VALUE);
            }
            j(nlVar3, this.f35760o.a(nlVar3, new g(this), this.f35750e));
            this.f35755j.remove(size2);
            z6 = false;
        }
        if (this.f35755j.isEmpty() && this.f35752g.isEmpty()) {
        }
    }
}
