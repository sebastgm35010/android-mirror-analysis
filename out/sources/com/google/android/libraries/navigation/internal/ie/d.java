package com.google.android.libraries.navigation.internal.ie;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.aef.Cdo;
import com.google.android.libraries.navigation.internal.aef.az;
import com.google.android.libraries.navigation.internal.aef.ek;
import com.google.android.libraries.navigation.internal.aef.em;
import com.google.android.libraries.navigation.internal.aef.en;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.gk.e implements com.google.android.libraries.navigation.internal.ih.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26234b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final fu f26238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.gk.q f26239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.gk.k f26240h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f26242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f26243k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.x f26235c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f26236d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f26237e = new EnumMap(em.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile a f26241i = new a(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ih.g f26233a = new com.google.android.libraries.navigation.internal.ih.g(this);

    public d(String str, com.google.android.libraries.navigation.internal.adh.x xVar, long j7, int i7, List list, com.google.android.libraries.navigation.internal.aei.a aVar, Set set) {
        this.f26234b = aVar;
        this.f26238f = fu.n(set);
        this.f26243k = i7;
        af(str, xVar, j7, i7, list);
    }

    private final synchronized com.google.android.libraries.navigation.internal.gk.q ag() {
        try {
            if (this.f26239g == null) {
                this.f26239g = new com.google.android.libraries.navigation.internal.gk.q(com.google.android.libraries.navigation.internal.gk.b.d(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f26239g;
    }

    private static boolean ah(boolean z6, boolean z7) {
        return z7 && z6;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final synchronized en I(em emVar) {
        return (en) this.f26237e.get(emVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final synchronized Map U() {
        return new EnumMap(this.f26237e);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final synchronized long V() {
        return this.f26236d;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final synchronized com.google.android.libraries.navigation.internal.adh.x W() {
        return this.f26235c;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final synchronized String X() {
        return this.f26242j;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final synchronized List Y() {
        ArrayList arrayList;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.getParameterGroupsForRequest");
        try {
            arrayList = new ArrayList(this.f26237e.size());
            for (en enVar : this.f26237e.values()) {
                ek ekVar = (ek) en.f16800a.q();
                if ((enVar.f16801b & 1) != 0) {
                    em emVarB = em.b(enVar.f16804e);
                    if (emVarB == null) {
                        emVarB = em.UNKNOWN_TYPE;
                    }
                    if (!ekVar.f15117b.G()) {
                        ekVar.x();
                    }
                    en enVar2 = (en) ekVar.f15117b;
                    enVar2.f16804e = emVarB.dX;
                    enVar2.f16801b |= 1;
                }
                if ((enVar.f16801b & 2) != 0) {
                    long j7 = enVar.f16805f;
                    if (!ekVar.f15117b.G()) {
                        ekVar.x();
                    }
                    en enVar3 = (en) ekVar.f15117b;
                    enVar3.f16801b |= 2;
                    enVar3.f16805f = j7;
                }
                arrayList.add((en) ekVar.v());
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final synchronized int Z() {
        return this.f26243k;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final synchronized com.google.android.libraries.navigation.internal.gk.c a(com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        String strX;
        cz czVar;
        try {
            strX = X();
            czVar = (cz) aaVar.a(this);
            if (strX == null) {
                strX = "unknown@";
            }
        } catch (Throwable th) {
            throw th;
        }
        return new com.google.android.libraries.navigation.internal.gk.a(strX, czVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final com.google.android.libraries.navigation.internal.ih.g aa() {
        return this.f26233a;
    }

    @Override // com.google.android.libraries.navigation.internal.ih.f
    public final synchronized com.google.android.libraries.navigation.internal.ih.d ab() {
        com.google.android.libraries.navigation.internal.ih.d dVarA;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.getAttribution");
        try {
            dVarA = this.f26241i.a();
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
        return dVarA;
    }

    @Override // com.google.android.libraries.navigation.internal.ih.f
    public final com.google.android.libraries.navigation.internal.ih.e ac() {
        return (com.google.android.libraries.navigation.internal.ih.e) this.f26234b.a();
    }

    public final synchronized com.google.android.libraries.navigation.internal.aef.y ad() {
        com.google.android.libraries.navigation.internal.aef.x xVar;
        try {
            xVar = (com.google.android.libraries.navigation.internal.aef.x) com.google.android.libraries.navigation.internal.aef.y.f17677a.q();
            xVar.c(this.f26237e.values());
            long j7 = this.f26236d;
            if (!xVar.f15117b.G()) {
                xVar.x();
            }
            com.google.android.libraries.navigation.internal.aef.y yVar = (com.google.android.libraries.navigation.internal.aef.y) xVar.f15117b;
            yVar.f17679b |= 4;
            yVar.f17682e = j7;
        } catch (Throwable th) {
            throw th;
        }
        return (com.google.android.libraries.navigation.internal.aef.y) xVar.v();
    }

    final synchronized boolean ae(String str) {
        if (com.google.android.libraries.navigation.internal.ya.am.a(this.f26242j, str)) {
            return false;
        }
        this.f26242j = str;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x02d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:? A[Catch: all -> 0x0038, SYNTHETIC, TRY_LEAVE, TryCatch #5 {all -> 0x0038, blocks: (B:5:0x000b, B:12:0x0032, B:132:0x0258, B:134:0x0263, B:148:0x02b5, B:156:0x02c4, B:155:0x02c1, B:157:0x02c5, B:130:0x0254, B:171:0x02dd, B:170:0x02da, B:135:0x0269, B:136:0x026f, B:138:0x0275, B:140:0x0283, B:142:0x0293, B:145:0x029a, B:166:0x02d4, B:7:0x0019, B:9:0x0028, B:18:0x0040, B:20:0x0048, B:22:0x004d, B:23:0x0051, B:25:0x0057, B:43:0x0092, B:119:0x023d, B:128:0x0251, B:127:0x024e, B:151:0x02bb), top: B:191:0x000b, outer: #8, inners: #3, #4, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:217:? A[Catch: all -> 0x02ce, SYNTHETIC, TRY_LEAVE, TryCatch #8 {, blocks: (B:4:0x0005, B:159:0x02ca, B:178:0x02e9, B:177:0x02e6, B:173:0x02e0, B:5:0x000b, B:12:0x0032, B:132:0x0258, B:134:0x0263, B:148:0x02b5, B:156:0x02c4, B:155:0x02c1, B:157:0x02c5, B:130:0x0254, B:171:0x02dd, B:170:0x02da, B:135:0x0269, B:136:0x026f, B:138:0x0275, B:140:0x0283, B:142:0x0293, B:145:0x029a, B:166:0x02d4, B:7:0x0019, B:9:0x0028, B:18:0x0040, B:20:0x0048, B:22:0x004d, B:23:0x0051, B:25:0x0057, B:43:0x0092, B:119:0x023d, B:128:0x0251, B:127:0x024e, B:151:0x02bb), top: B:196:0x0005, inners: #1, #5 }] */
    final synchronized boolean af(String str, com.google.android.libraries.navigation.internal.adh.x xVar, long j7, int i7, List list) {
        boolean z6;
        boolean z7;
        em emVarB;
        boolean z8;
        en enVar;
        boolean zAe;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.update");
        try {
            boolean zIsEmpty = this.f26237e.isEmpty();
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.updateParametersInternal");
            try {
                this.f26236d = j7;
                if (com.google.android.libraries.navigation.internal.aef.y.f17677a.f17680c.equals(list) && com.google.android.libraries.navigation.internal.ya.am.a(this.f26235c, xVar)) {
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    z7 = false;
                } else {
                    if (com.google.android.libraries.navigation.internal.ya.am.a(this.f26235c, xVar)) {
                        z6 = false;
                    } else {
                        this.f26235c = xVar;
                        z6 = true;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        en enVar2 = (en) it.next();
                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.updateParameterGroup");
                        try {
                            if ((enVar2.f16801b & 1) != 0) {
                                emVarB = em.b(enVar2.f16804e);
                                if (emVarB == null) {
                                    emVarB = em.UNKNOWN_TYPE;
                                }
                            } else {
                                emVarB = null;
                            }
                            if (this.f26238f.contains(emVarB) && !((enVar2.f16801b & 2) == 0 && this.f26237e.containsKey(emVarB))) {
                                em emVarB2 = em.b(enVar2.f16804e);
                                if (emVarB2 == null) {
                                    emVarB2 = em.UNKNOWN_TYPE;
                                }
                                em emVar = em.ENABLE_FEATURES;
                                if (emVarB2 == emVar && (enVar = (en) this.f26237e.get(emVar)) != null) {
                                    bb bbVar = (bb) enVar2.H(5);
                                    bbVar.z(enVar2);
                                    ek ekVar = (ek) bbVar;
                                    com.google.android.libraries.navigation.internal.abd.m mVar = enVar.f16807h;
                                    if (mVar == null) {
                                        mVar = com.google.android.libraries.navigation.internal.abd.m.f10360a;
                                    }
                                    com.google.android.libraries.navigation.internal.abd.m mVar2 = enVar2.f16807h;
                                    if (mVar2 == null) {
                                        mVar2 = com.google.android.libraries.navigation.internal.abd.m.f10360a;
                                    }
                                    com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.mergeEnableFeatureParameters");
                                    try {
                                        bb bbVar2 = (bb) mVar2.H(5);
                                        bbVar2.z(mVar2);
                                        com.google.android.libraries.navigation.internal.abd.l lVar = (com.google.android.libraries.navigation.internal.abd.l) bbVar2;
                                        boolean zAh = ah(mVar.f10363c, mVar2.f10363c);
                                        if (!lVar.f15117b.G()) {
                                            lVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.abd.m mVar3 = (com.google.android.libraries.navigation.internal.abd.m) lVar.f15117b;
                                        mVar3.f10362b |= 1;
                                        mVar3.f10363c = zAh;
                                        boolean zAh2 = ah(mVar.f10364d, mVar2.f10364d);
                                        if (!lVar.f15117b.G()) {
                                            lVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.abd.m mVar4 = (com.google.android.libraries.navigation.internal.abd.m) lVar.f15117b;
                                        mVar4.f10362b |= 128;
                                        mVar4.f10364d = zAh2;
                                        boolean zAh3 = ah(mVar.f10365e, mVar2.f10365e);
                                        if (!lVar.f15117b.G()) {
                                            lVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.abd.m mVar5 = (com.google.android.libraries.navigation.internal.abd.m) lVar.f15117b;
                                        mVar5.f10362b |= 256;
                                        mVar5.f10365e = zAh3;
                                        boolean zAh4 = ah(mVar.f10366f, mVar2.f10366f);
                                        if (!lVar.f15117b.G()) {
                                            lVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.abd.m mVar6 = (com.google.android.libraries.navigation.internal.abd.m) lVar.f15117b;
                                        mVar6.f10362b |= 131072;
                                        mVar6.f10366f = zAh4;
                                        boolean zAh5 = ah(mVar.f10368h, mVar2.f10368h);
                                        if (!lVar.f15117b.G()) {
                                            lVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.abd.m mVar7 = (com.google.android.libraries.navigation.internal.abd.m) lVar.f15117b;
                                        mVar7.f10362b |= 4194304;
                                        mVar7.f10368h = zAh5;
                                        boolean zAh6 = ah(mVar.f10367g, mVar2.f10367g);
                                        if (!lVar.f15117b.G()) {
                                            lVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.abd.m mVar8 = (com.google.android.libraries.navigation.internal.abd.m) lVar.f15117b;
                                        mVar8.f10362b |= 262144;
                                        mVar8.f10367g = zAh6;
                                        boolean zAh7 = ah(mVar.f10369i, mVar2.f10369i);
                                        if (!lVar.f15117b.G()) {
                                            lVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.abd.m mVar9 = (com.google.android.libraries.navigation.internal.abd.m) lVar.f15117b;
                                        mVar9.f10362b |= 8388608;
                                        mVar9.f10369i = zAh7;
                                        com.google.android.libraries.navigation.internal.abd.m mVar10 = (com.google.android.libraries.navigation.internal.abd.m) lVar.v();
                                        if (dVarB4 != null) {
                                            Trace.endSection();
                                        }
                                        if (!ekVar.f15117b.G()) {
                                            ekVar.x();
                                        }
                                        en enVar3 = (en) ekVar.f15117b;
                                        mVar10.getClass();
                                        enVar3.f16807h = mVar10;
                                        enVar3.f16801b |= 8;
                                        enVar2 = (en) ekVar.v();
                                    } catch (Throwable th) {
                                        if (dVarB4 == null) {
                                            throw th;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                        if (dVarB2 != null) {
                                            throw th;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th3) {
                                            th.addSuppressed(th3);
                                            throw th;
                                        }
                                    }
                                }
                                this.f26237e.put(emVarB2, enVar2);
                                int iOrdinal = emVarB2.ordinal();
                                if (iOrdinal != 1) {
                                    if (iOrdinal != 23) {
                                        if (iOrdinal == 149) {
                                            this.f26241i.b(enVar2.f16805f);
                                        }
                                    } else if (this.f26240h != null) {
                                        az azVar = enVar2.f16812m;
                                        if (azVar == null) {
                                            azVar = az.f16420a;
                                        }
                                        this.f26240h = new com.google.android.libraries.navigation.internal.gk.k(azVar);
                                    }
                                } else if (this.f26239g != null) {
                                    Cdo cdo = enVar2.f16806g;
                                    if (cdo == null) {
                                        cdo = Cdo.f16675a;
                                    }
                                    this.f26239g = new com.google.android.libraries.navigation.internal.gk.q(cdo);
                                }
                                if (dVarB3 != null) {
                                    Trace.endSection();
                                }
                                z8 = true;
                            } else {
                                if (dVarB3 != null) {
                                    Trace.endSection();
                                }
                                it = it;
                                z8 = false;
                            }
                            z6 |= z8;
                            it = it;
                        } catch (Throwable th4) {
                            if (dVarB3 == null) {
                                throw th4;
                            }
                            try {
                                Trace.endSection();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                            if (dVarB != null) {
                                throw th;
                            }
                            try {
                                Trace.endSection();
                                throw th;
                            } catch (Throwable th6) {
                                th.addSuppressed(th6);
                                throw th;
                            }
                        }
                    }
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    z7 = z6;
                }
                zAe = ae(str) | z7;
                this.f26243k = i7;
                if (zIsEmpty) {
                    com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.initializeMissingDefaults");
                    try {
                        nj njVarListIterator = this.f26238f.listIterator();
                        while (njVarListIterator.hasNext()) {
                            em emVar2 = (em) njVarListIterator.next();
                            if (!this.f26237e.containsKey(emVar2)) {
                                ek ekVar2 = (ek) en.f16800a.q();
                                if (!ekVar2.f15117b.G()) {
                                    ekVar2.x();
                                }
                                en enVar4 = (en) ekVar2.f15117b;
                                enVar4.f16804e = emVar2.dX;
                                enVar4.f16801b |= 1;
                                this.f26237e.put(emVar2, (en) ekVar2.v());
                            }
                        }
                        if (dVarB5 != null) {
                            Trace.endSection();
                        }
                    } catch (Throwable th7) {
                        if (dVarB5 == null) {
                            throw th7;
                        }
                        try {
                            Trace.endSection();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                }
                notifyAll();
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th9) {
                if (dVarB2 != null) {
                    throw th9;
                }
                Trace.endSection();
                throw th9;
            }
        } catch (Throwable th10) {
            if (dVarB != null) {
                throw th10;
            }
            Trace.endSection();
            throw th10;
        }
        return zAe;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final com.google.android.libraries.navigation.internal.gk.q b() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersImpl.getNavigationParameters");
        try {
            com.google.android.libraries.navigation.internal.gk.q qVarAg = ag();
            if (dVarB != null) {
                Trace.endSection();
            }
            return qVarAg;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
