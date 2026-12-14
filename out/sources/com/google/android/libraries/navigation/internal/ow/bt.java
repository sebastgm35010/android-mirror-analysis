package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class bt implements com.google.android.libraries.geo.mapcore.renderer.dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f30435a = {0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f30436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f30437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f30439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f30440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f30441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bk f30442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bk f30443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Semaphore f30444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final a f30445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.ax f30446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final bw f30447m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Executor f30448n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ql.c f30449o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f30450p;

    class a implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.ye.j f30451c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.bt$a");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile boolean f30452a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Executor f30455e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ArrayBlockingQueue f30454d = new ArrayBlockingQueue(10);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicInteger f30453b = new AtomicInteger();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicReference f30456f = new AtomicReference(null);

        public a(Executor executor) {
            this.f30455e = new com.google.android.libraries.navigation.internal.io.ag(executor);
        }

        public final void a(bs bsVar) {
            if (this.f30452a) {
                ((com.google.android.libraries.navigation.internal.ye.h) f30451c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 823)).p("Asked to add pending request after stop().");
                return;
            }
            if (!this.f30454d.offer(bsVar)) {
                ((com.google.android.libraries.navigation.internal.ye.h) f30451c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 822)).p("Failed to add pending request. Queue is full.");
            }
            this.f30453b.incrementAndGet();
            this.f30455e.execute(this);
        }

        public final void b(bt btVar) {
            AtomicReference atomicReference;
            do {
                atomicReference = this.f30456f;
                if (androidx.lifecycle.e.a(atomicReference, null, btVar)) {
                    return;
                }
            } while (atomicReference.get() == null);
        }

        /* JADX WARN: Code duplicated, block: B:125:0x031a A[Catch: InterruptedException -> 0x019e, TryCatch #3 {InterruptedException -> 0x019e, blocks: (B:45:0x00dd, B:47:0x00ed, B:49:0x00f5, B:52:0x0105, B:58:0x0119, B:65:0x0145, B:67:0x0149, B:69:0x0154, B:72:0x01b9, B:74:0x01cf, B:145:0x0385, B:71:0x01a2, B:73:0x01c4, B:77:0x01e1, B:79:0x01e5, B:80:0x01e7, B:83:0x01fc, B:85:0x0207, B:87:0x0214, B:89:0x0220, B:91:0x022a, B:92:0x0232, B:93:0x0235, B:95:0x0246, B:97:0x0256, B:99:0x0276, B:98:0x026b, B:100:0x027d, B:123:0x0312, B:125:0x031a, B:127:0x0323, B:129:0x0328, B:130:0x0335, B:132:0x033b, B:137:0x0349, B:138:0x0350, B:140:0x035b, B:142:0x0369, B:143:0x0371, B:105:0x0288, B:106:0x0289, B:108:0x028d, B:109:0x02a1, B:111:0x02a7, B:113:0x02c6, B:115:0x02e7, B:117:0x02ed, B:119:0x02fe, B:120:0x0303, B:121:0x030d, B:122:0x030e, B:148:0x039f, B:149:0x03a7, B:151:0x03ab, B:158:0x03c5, B:160:0x03d2, B:161:0x03e2, B:163:0x03ea, B:165:0x03f0, B:171:0x0406, B:169:0x03fa, B:170:0x0400, B:154:0x03b5, B:81:0x01e8, B:82:0x01fb), top: B:189:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:127:0x0323 A[Catch: InterruptedException -> 0x019e, TryCatch #3 {InterruptedException -> 0x019e, blocks: (B:45:0x00dd, B:47:0x00ed, B:49:0x00f5, B:52:0x0105, B:58:0x0119, B:65:0x0145, B:67:0x0149, B:69:0x0154, B:72:0x01b9, B:74:0x01cf, B:145:0x0385, B:71:0x01a2, B:73:0x01c4, B:77:0x01e1, B:79:0x01e5, B:80:0x01e7, B:83:0x01fc, B:85:0x0207, B:87:0x0214, B:89:0x0220, B:91:0x022a, B:92:0x0232, B:93:0x0235, B:95:0x0246, B:97:0x0256, B:99:0x0276, B:98:0x026b, B:100:0x027d, B:123:0x0312, B:125:0x031a, B:127:0x0323, B:129:0x0328, B:130:0x0335, B:132:0x033b, B:137:0x0349, B:138:0x0350, B:140:0x035b, B:142:0x0369, B:143:0x0371, B:105:0x0288, B:106:0x0289, B:108:0x028d, B:109:0x02a1, B:111:0x02a7, B:113:0x02c6, B:115:0x02e7, B:117:0x02ed, B:119:0x02fe, B:120:0x0303, B:121:0x030d, B:122:0x030e, B:148:0x039f, B:149:0x03a7, B:151:0x03ab, B:158:0x03c5, B:160:0x03d2, B:161:0x03e2, B:163:0x03ea, B:165:0x03f0, B:171:0x0406, B:169:0x03fa, B:170:0x0400, B:154:0x03b5, B:81:0x01e8, B:82:0x01fb), top: B:189:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:128:0x0326  */
        /* JADX WARN: Code duplicated, block: B:137:0x0349 A[Catch: InterruptedException -> 0x019e, TryCatch #3 {InterruptedException -> 0x019e, blocks: (B:45:0x00dd, B:47:0x00ed, B:49:0x00f5, B:52:0x0105, B:58:0x0119, B:65:0x0145, B:67:0x0149, B:69:0x0154, B:72:0x01b9, B:74:0x01cf, B:145:0x0385, B:71:0x01a2, B:73:0x01c4, B:77:0x01e1, B:79:0x01e5, B:80:0x01e7, B:83:0x01fc, B:85:0x0207, B:87:0x0214, B:89:0x0220, B:91:0x022a, B:92:0x0232, B:93:0x0235, B:95:0x0246, B:97:0x0256, B:99:0x0276, B:98:0x026b, B:100:0x027d, B:123:0x0312, B:125:0x031a, B:127:0x0323, B:129:0x0328, B:130:0x0335, B:132:0x033b, B:137:0x0349, B:138:0x0350, B:140:0x035b, B:142:0x0369, B:143:0x0371, B:105:0x0288, B:106:0x0289, B:108:0x028d, B:109:0x02a1, B:111:0x02a7, B:113:0x02c6, B:115:0x02e7, B:117:0x02ed, B:119:0x02fe, B:120:0x0303, B:121:0x030d, B:122:0x030e, B:148:0x039f, B:149:0x03a7, B:151:0x03ab, B:158:0x03c5, B:160:0x03d2, B:161:0x03e2, B:163:0x03ea, B:165:0x03f0, B:171:0x0406, B:169:0x03fa, B:170:0x0400, B:154:0x03b5, B:81:0x01e8, B:82:0x01fb), top: B:189:0x00dd, inners: #2 }] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            com.google.android.libraries.navigation.internal.ol.d dVar;
            int i7;
            int[] iArr;
            Iterator it;
            final com.google.android.libraries.geo.mapcore.api.model.z zVar;
            final com.google.android.libraries.navigation.internal.nu.aq aqVarA;
            Iterator it2;
            com.google.android.libraries.navigation.internal.pz.x xVar;
            boolean z6;
            com.google.android.libraries.navigation.internal.yc.er erVarG;
            int i8;
            int i9;
            com.google.android.libraries.navigation.internal.nu.ar arVar;
            int i10;
            int i11;
            com.google.android.libraries.navigation.internal.pz.t tVar;
            int i12;
            com.google.android.libraries.navigation.internal.nu.aq gpVar;
            a aVar = this;
            try {
                ArrayList arrayList = new ArrayList(10);
                aVar.f30454d.drainTo(arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                final bt btVar = (bt) aVar.f30456f.get();
                com.google.android.libraries.navigation.internal.ya.ar.q(btVar);
                btVar.f30444j.acquire();
                synchronized (btVar) {
                    bk bkVar = btVar.f30442h;
                    bk bkVar2 = btVar.f30443i;
                    dVar = bkVar2.f30411a;
                    bkVar.f30411a = dVar;
                    bkVar.f30412b = bkVar2.f30412b;
                    bkVar.f30413c = bkVar2.f30413c;
                }
                btVar.f30440f.z(dVar);
                com.google.android.libraries.navigation.internal.oj.t tVar2 = btVar.f30440f;
                bk bkVar3 = btVar.f30442h;
                tVar2.A(bkVar3.f30412b, bkVar3.f30413c);
                synchronized (btVar) {
                    try {
                        i7 = 0;
                        if (btVar.f30438d) {
                            Iterator it3 = btVar.f30437c.iterator();
                            while (it3.hasNext()) {
                                ((com.google.android.libraries.navigation.internal.pz.h) it3.next()).y();
                            }
                            Collections.sort(btVar.f30437c, new Comparator() { // from class: com.google.android.libraries.navigation.internal.ow.bj
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    com.google.android.libraries.navigation.internal.pz.h hVar = (com.google.android.libraries.navigation.internal.pz.h) obj;
                                    com.google.android.libraries.navigation.internal.pz.h hVar2 = (com.google.android.libraries.navigation.internal.pz.h) obj2;
                                    return com.google.android.libraries.navigation.internal.yc.cg.f39791b.c(hVar2.f33125d.c().ordinal(), hVar.f33125d.c().ordinal()).c(hVar2.f33125d.b(), hVar.f33125d.b()).e(hVar2.D(), hVar.D()).c(System.identityHashCode(hVar2), System.identityHashCode(hVar)).a();
                                }
                            });
                            btVar.f30438d = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    bs bsVar = (bs) it4.next();
                    final int i13 = bsVar.f30434b;
                    com.google.android.libraries.geo.mapcore.api.model.z zVar2 = bsVar.f30433a;
                    int i14 = 1;
                    if (i13 == 1) {
                        iArr = btVar.f30447m.f30461d;
                        if (iArr.length == 0) {
                            it = it4;
                        }
                        aVar.f30453b.decrementAndGet();
                        it4 = it;
                    } else {
                        iArr = bt.f30435a;
                    }
                    bw bwVar = btVar.f30447m;
                    com.google.android.libraries.navigation.internal.ya.an anVar = bwVar.f30458a;
                    ArrayList arrayList2 = new ArrayList();
                    if (i13 != 1) {
                        int length = iArr.length;
                    }
                    com.google.android.libraries.navigation.internal.yc.em emVarJ = com.google.android.libraries.navigation.internal.yc.er.j(iArr.length);
                    for (int i15 = i7; i15 < iArr.length; i15++) {
                        com.google.android.libraries.navigation.internal.oj.t tVar3 = btVar.f30440f;
                        float f7 = btVar.f30436b * iArr[i15];
                        emVarJ.h(f7 == 0.0f ? new com.google.android.libraries.navigation.internal.pz.y(zVar2, tVar3) : new com.google.android.libraries.navigation.internal.pz.x(zVar2, f7, tVar3));
                    }
                    com.google.android.libraries.navigation.internal.yc.er erVarG2 = emVarJ.g();
                    com.google.android.libraries.navigation.internal.pz.x xVar2 = (com.google.android.libraries.navigation.internal.pz.x) com.google.android.libraries.navigation.internal.yc.go.d(erVarG2);
                    ArrayList arrayList3 = btVar.f30437c;
                    int size = arrayList3.size();
                    int i16 = i7;
                    while (i16 < size) {
                        try {
                            com.google.android.libraries.navigation.internal.pz.h hVar = (com.google.android.libraries.navigation.internal.pz.h) arrayList3.get(i16);
                            com.google.android.libraries.navigation.internal.pz.u uVarE = bt.e(hVar, i13, xVar2, btVar.f30436b);
                            if (uVarE != null) {
                                com.google.android.libraries.navigation.internal.pz.q qVar = uVarE.f33166d;
                                boolean z7 = qVar instanceof com.google.android.libraries.navigation.internal.pz.o;
                                if (z7 || (qVar instanceof com.google.android.libraries.navigation.internal.pz.m)) {
                                    it2 = it4;
                                    zVar2 = zVar2;
                                    xVar = xVar2;
                                    arrayList3 = arrayList3;
                                    size = size;
                                    float f8 = btVar.f30436b;
                                    if (z7) {
                                        com.google.android.libraries.navigation.internal.pz.o oVar = (com.google.android.libraries.navigation.internal.pz.o) qVar;
                                        synchronized (oVar) {
                                            oVar.f33149b.d(oVar.f33153f);
                                            oVar.f33151d = oVar.f33155h;
                                            oVar.f33152e = oVar.f33156i;
                                            oVar.f33150c = oVar.f33154g;
                                        }
                                        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
                                        for (com.google.android.libraries.navigation.internal.ps.g gVar : oVar.f33148a) {
                                            int i17 = -1;
                                            for (int i18 = ((lr) erVarG2).f40144c - 1; i18 >= 0 && oVar.d(gVar, (com.google.android.libraries.navigation.internal.pz.x) erVarG2.get(i18)); i18--) {
                                                i17 = i18;
                                            }
                                            if (i17 >= 0) {
                                                emVar.h(new com.google.android.libraries.navigation.internal.pz.n(gVar, i17));
                                            }
                                        }
                                        com.google.android.libraries.navigation.internal.yc.er erVarG3 = emVar.g();
                                        com.google.android.libraries.navigation.internal.yc.em emVar2 = new com.google.android.libraries.navigation.internal.yc.em();
                                        int i19 = ((lr) erVarG3).f40144c;
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            com.google.android.libraries.navigation.internal.pz.n nVar = (com.google.android.libraries.navigation.internal.pz.n) erVarG3.get(i20);
                                            if (com.google.android.libraries.navigation.internal.ps.g.i(nVar.f33142a.f32683j)) {
                                                final com.google.android.libraries.navigation.internal.ps.g gVar2 = nVar.f33142a;
                                                Objects.requireNonNull(gVar2);
                                                emVar2.h(new com.google.android.libraries.navigation.internal.pz.t(new com.google.android.libraries.navigation.internal.nu.ar() { // from class: com.google.android.libraries.navigation.internal.pz.r
                                                    @Override // com.google.android.libraries.navigation.internal.nu.ar
                                                    public final cy r() {
                                                        return gVar2.f32683j;
                                                    }
                                                }, nVar.f33143b));
                                            } else {
                                                com.google.android.libraries.navigation.internal.acj.j jVar = nVar.f33142a.f32684k;
                                                com.google.android.libraries.navigation.internal.ps.g.j().booleanValue();
                                            }
                                            com.google.android.libraries.navigation.internal.yc.ez ezVar = nVar.f33142a.f32686m;
                                        }
                                        erVarG = emVar2.g();
                                        z6 = false;
                                    } else {
                                        if (qVar instanceof com.google.android.libraries.navigation.internal.pz.m) {
                                            com.google.android.libraries.navigation.internal.pz.x xVar3 = (com.google.android.libraries.navigation.internal.pz.x) erVarG2.get(0);
                                            com.google.android.libraries.navigation.internal.yc.em emVar3 = new com.google.android.libraries.navigation.internal.yc.em();
                                            for (com.google.android.libraries.navigation.internal.pz.l lVar : ((com.google.android.libraries.navigation.internal.pz.m) qVar).f33141a) {
                                                com.google.android.libraries.geo.mapcore.api.model.z zVar3 = new com.google.android.libraries.geo.mapcore.api.model.z(lVar.f33137a, lVar.f33138b);
                                                float f9 = (lVar.f33139c / 2.0f) * f8;
                                                if (com.google.android.libraries.navigation.internal.oj.j.m(xVar3.f33174c, zVar3, xVar3.f33178g)) {
                                                    float[] fArr = xVar3.f33176e;
                                                    float f10 = fArr[0];
                                                    float f11 = f8;
                                                    float[] fArr2 = xVar3.f33178g;
                                                    float f12 = f10 - fArr2[0];
                                                    float f13 = (fArr[1] - fArr2[1]) + 0.0f;
                                                    float f14 = f12 + 0.0f;
                                                    float f15 = xVar3.f33177f + f9;
                                                    if ((f14 * f14) + (f13 * f13) <= f15 * f15) {
                                                        emVar3.h(lVar);
                                                    }
                                                    f8 = f11;
                                                }
                                            }
                                            z6 = false;
                                            com.google.android.libraries.navigation.internal.yc.er erVarG4 = emVar3.g();
                                            com.google.android.libraries.navigation.internal.yc.em emVar4 = new com.google.android.libraries.navigation.internal.yc.em();
                                            if (((lr) erVarG4).f40144c > 0) {
                                                com.google.android.libraries.navigation.internal.yc.ez ezVar2 = ((com.google.android.libraries.navigation.internal.pz.l) erVarG4.get(0)).f33140d;
                                                throw null;
                                            }
                                            erVarG = emVar4.g();
                                        } else {
                                            z6 = false;
                                            i7 = 0;
                                            erVarG = lr.f40142a;
                                        }
                                        i8 = ((lr) erVarG).f40144c;
                                        for (i9 = i7; i9 < i8; i9++) {
                                            tVar = (com.google.android.libraries.navigation.internal.pz.t) erVarG.get(i9);
                                            if (i13 == 1) {
                                                i12 = tVar.f33162b;
                                            } else {
                                                i12 = -1;
                                            }
                                            arrayList2.add(new gp(tVar.f33161a, i12, hVar));
                                        }
                                        if (erVarG.isEmpty() && (arVar = (com.google.android.libraries.navigation.internal.nu.ar) btVar.f30439e.get(hVar)) != null) {
                                            i11 = i13 == 1 ? ((lr) erVarG2).f40144c - 1 : -1;
                                            for (i10 = ((lr) erVarG2).f40144c - 2; i10 >= 0 && bt.e(hVar, i13, (com.google.android.libraries.navigation.internal.pz.x) erVarG2.get(i10), btVar.f30436b) != null; i10--) {
                                                i11 = i10;
                                            }
                                            arrayList2.add(new gp(arVar, i11, hVar));
                                        }
                                    }
                                    i7 = 0;
                                    i8 = ((lr) erVarG).f40144c;
                                    while (i9 < i8) {
                                        tVar = (com.google.android.libraries.navigation.internal.pz.t) erVarG.get(i9);
                                        if (i13 == 1) {
                                            i12 = tVar.f33162b;
                                        } else {
                                            i12 = -1;
                                        }
                                        arrayList2.add(new gp(tVar.f33161a, i12, hVar));
                                    }
                                    if (erVarG.isEmpty()) {
                                        if (i13 == 1) {
                                        }
                                        i11 = i13 == 1 ? ((lr) erVarG2).f40144c - 1 : -1;
                                        while (i10 >= 0) {
                                            i11 = i10;
                                        }
                                        arrayList2.add(new gp(arVar, i11, hVar));
                                    }
                                } else {
                                    com.google.android.libraries.navigation.internal.nu.ar arVar2 = (com.google.android.libraries.navigation.internal.nu.ar) btVar.f30439e.get(hVar);
                                    if (arVar2 != null) {
                                        int i21 = i13 == 1 ? ((lr) erVarG2).f40144c - 1 : -1;
                                        int i22 = ((lr) erVarG2).f40144c - 2;
                                        int i23 = i21;
                                        while (true) {
                                            if (i22 < 0) {
                                                it2 = it4;
                                                xVar = xVar2;
                                                break;
                                            }
                                            it2 = it4;
                                            xVar = xVar2;
                                            if (bt.e(hVar, i13, (com.google.android.libraries.navigation.internal.pz.x) erVarG2.get(i22), btVar.f30436b) == null) {
                                                break;
                                            }
                                            i23 = i22;
                                            xVar2 = xVar;
                                            i22--;
                                            it4 = it2;
                                        }
                                        if (hVar instanceof com.google.android.libraries.navigation.internal.pz.ap) {
                                            com.google.android.libraries.navigation.internal.pz.ap apVar = (com.google.android.libraries.navigation.internal.pz.ap) hVar;
                                            com.google.android.libraries.geo.mapcore.api.model.z zVarF = apVar.f();
                                            if (arVar2 instanceof com.google.android.libraries.navigation.internal.ox.f) {
                                                com.google.android.libraries.navigation.internal.ox.f fVar = (com.google.android.libraries.navigation.internal.ox.f) arVar2;
                                                fVar.D().ah();
                                                fVar.D().U();
                                            } else {
                                                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f30451c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalStateException(String.format("Found a %s for a %s that doesn't implement %s (%s).", com.google.android.libraries.navigation.internal.pz.ap.class.getName(), com.google.android.libraries.navigation.internal.nu.ar.class.getName(), com.google.android.libraries.navigation.internal.ox.f.class.getName(), arVar2.getClass().getName())))).F((char) 819)).o();
                                                com.google.android.libraries.navigation.internal.ace.fq fqVar = com.google.android.libraries.navigation.internal.ace.fq.f12061a;
                                            }
                                            apVar.m();
                                            gpVar = new ce((com.google.android.libraries.navigation.internal.nu.z) arVar2, i23, hVar, zVarF);
                                        } else {
                                            zVar2 = zVar2;
                                            arrayList3 = arrayList3;
                                            size = size;
                                            gpVar = new gp(arVar2, i23, hVar);
                                        }
                                        arrayList2.add(gpVar);
                                    } else {
                                        it2 = it4;
                                        zVar2 = zVar2;
                                        xVar = xVar2;
                                        arrayList3 = arrayList3;
                                        size = size;
                                    }
                                    z6 = false;
                                    i7 = 0;
                                }
                            } else {
                                it2 = it4;
                                zVar2 = zVar2;
                                xVar = xVar2;
                                arrayList3 = arrayList3;
                                size = size;
                                z6 = false;
                            }
                            i16++;
                            it4 = it2;
                            xVar2 = xVar;
                            arrayList3 = arrayList3;
                            size = size;
                            zVar2 = zVar2;
                            i14 = 1;
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                    it = it4;
                    com.google.android.libraries.geo.mapcore.api.model.z zVar4 = zVar2;
                    if (i13 == i14) {
                        Collections.sort(arrayList2, new Comparator() { // from class: com.google.android.libraries.navigation.internal.ow.bl
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                return Integer.compare(((com.google.android.libraries.navigation.internal.nu.aq) obj).a(), ((com.google.android.libraries.navigation.internal.nu.aq) obj2).a());
                            }
                        });
                    }
                    final com.google.android.libraries.navigation.internal.nu.x xVar4 = bwVar.f30460c;
                    if (xVar4 != null) {
                        if (arrayList2.isEmpty()) {
                            aqVarA = null;
                            zVar = zVar4;
                        } else {
                            zVar = zVar4;
                            aqVarA = btVar.f30447m.f30459b.a(arrayList2, zVar);
                        }
                        if (aqVarA != null) {
                            final com.google.android.libraries.navigation.internal.nu.ar arVarB = aqVarA.b();
                            final Runnable runnable = (!(arVarB instanceof b) || aqVarA.c()) ? i13 == 1 ? new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.bp
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xVar4.a(aqVarA, zVar);
                                }
                            } : new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.bq
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xVar4.d(zVar);
                                }
                            } : new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.bo
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ((b) arVarB).y(i13);
                                }
                            };
                            btVar.f30448n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.br
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.google.android.libraries.navigation.internal.ya.an anVarI;
                                    com.google.android.libraries.navigation.internal.nu.aq aqVar = aqVarA;
                                    if (aqVar instanceof ce) {
                                        bt btVar2 = btVar;
                                        com.google.android.libraries.navigation.internal.ox.f fVar2 = (com.google.android.libraries.navigation.internal.ox.f) arVarB;
                                        com.google.android.libraries.navigation.internal.pf.ej ejVarD = fVar2.D();
                                        com.google.android.libraries.navigation.internal.ace.ed edVar = ((com.google.android.libraries.navigation.internal.pf.b) ejVarD).f31448a;
                                        com.google.android.libraries.navigation.internal.ace.fq fqVarU = ejVarD.U();
                                        com.google.android.libraries.geo.mapcore.api.model.j jVar2 = ((com.google.android.libraries.navigation.internal.pf.b) ejVarD).f31451d;
                                        boolean zAh = ejVarD.ah();
                                        com.google.android.libraries.navigation.internal.pf.dj djVar = (com.google.android.libraries.navigation.internal.pf.dj) fVar2.E().f();
                                        com.google.android.libraries.navigation.internal.ql.c cVar = btVar2.f30449o;
                                        if (cVar.b(edVar, fqVarU, jVar2, zAh, djVar) == null) {
                                            anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                        } else {
                                            try {
                                                anVarI = com.google.android.libraries.navigation.internal.ya.an.i(cVar.c());
                                            } catch (com.google.android.libraries.navigation.internal.ql.b unused2) {
                                                anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                            }
                                        }
                                        if (anVarI.g()) {
                                            fVar2.G((com.google.android.libraries.navigation.internal.jp.e) anVarI.c());
                                            com.google.android.libraries.navigation.internal.ya.an.i(anVarI.c());
                                        }
                                    }
                                    runnable.run();
                                }
                            });
                        } else if (i13 == 1) {
                            btVar.f30448n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.bm
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xVar4.c(zVar);
                                }
                            });
                        } else {
                            final com.google.android.libraries.navigation.internal.oq.t tVar4 = new com.google.android.libraries.navigation.internal.oq.t(zVar);
                            btVar.f30448n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.bn
                                @Override // java.lang.Runnable
                                public final void run() {
                                    btVar.f30449o.d();
                                    xVar4.b(zVar);
                                }
                            });
                        }
                    }
                    aVar = this;
                    aVar.f30453b.decrementAndGet();
                    it4 = it;
                }
                btVar.f30444j.release();
            } catch (InterruptedException unused2) {
            }
        }
    }

    public bt(com.google.android.libraries.navigation.internal.oj.t tVar, float f7, com.google.android.libraries.geo.mapcore.renderer.ax axVar, bw bwVar, Executor executor, Executor executor2, com.google.android.libraries.navigation.internal.ql.c cVar) {
        com.google.android.libraries.navigation.internal.oj.t tVar2 = new com.google.android.libraries.navigation.internal.oj.t(tVar);
        this.f30437c = new ArrayList();
        this.f30438d = false;
        this.f30439e = new HashMap();
        this.f30442h = new bk();
        this.f30443i = new bk();
        this.f30444j = new Semaphore(1);
        this.f30436b = f7;
        this.f30450p = tVar;
        this.f30440f = tVar2;
        this.f30446l = axVar;
        this.f30447m = bwVar;
        Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.bi
            @Override // java.lang.Runnable
            public final void run() {
                this.f30410a.c();
            }
        };
        this.f30441g = runnable;
        this.f30448n = executor2;
        this.f30449o = cVar;
        axVar.f(runnable);
        this.f30445k = new a(executor);
    }

    public static com.google.android.libraries.navigation.internal.pz.u e(com.google.android.libraries.navigation.internal.pz.h hVar, int i7, com.google.android.libraries.navigation.internal.pz.x xVar, float f7) {
        com.google.android.libraries.geo.mapcore.renderer.dl dlVar;
        if (hVar.f4527k && (dlVar = hVar.f4530n) != null && (i7 != 1 ? ((com.google.android.libraries.navigation.internal.pz.u) dlVar).f33165c : ((com.google.android.libraries.navigation.internal.pz.u) dlVar).f33164b)) {
            if (hVar instanceof com.google.android.libraries.navigation.internal.pz.j) {
            }
            com.google.android.libraries.navigation.internal.pz.u uVar = (com.google.android.libraries.navigation.internal.pz.u) dlVar;
            if (uVar.f33166d.a(xVar, f7)) {
                return uVar;
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.dm
    public final void a() {
        boolean z6 = false;
        while (true) {
            try {
                this.f30444j.acquire();
                break;
            } catch (InterruptedException unused) {
                z6 = true;
            } catch (Throwable th) {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.dm
    public final void b() {
        synchronized (this) {
            this.f30438d = true;
        }
    }

    public final synchronized void c() {
        com.google.android.libraries.navigation.internal.oj.t tVar = this.f30450p;
        if (tVar != null) {
            this.f30443i.f30411a = tVar.u();
            this.f30443i.f30412b = this.f30450p.q();
            this.f30443i.f30413c = this.f30450p.p();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.dm
    public final void d() {
        this.f30444j.release();
    }
}
