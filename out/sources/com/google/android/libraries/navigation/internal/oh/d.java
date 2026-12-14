package com.google.android.libraries.navigation.internal.oh;

import android.util.LongSparseArray;
import com.google.android.libraries.navigation.internal.ace.ak;
import com.google.android.libraries.navigation.internal.ace.df;
import com.google.android.libraries.navigation.internal.ace.ia;
import com.google.android.libraries.navigation.internal.afa.ex;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.afa.fb;
import com.google.android.libraries.navigation.internal.afa.fc;
import com.google.android.libraries.navigation.internal.afc.ha;
import com.google.android.libraries.navigation.internal.afc.hc;
import com.google.android.libraries.navigation.internal.nv.n;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.yc.bo;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.ec;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.kw;
import com.google.android.libraries.navigation.internal.yc.mm;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fu f29904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f29905b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LongSparseArray f29906c = new LongSparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f29907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f29908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f29910g;

    static {
        int i7 = ia.f12273a;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        f29904a = new mm(Integer.valueOf(i8));
    }

    public d(boolean z6, n nVar, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2) {
        this.f29909f = z6;
        this.f29907d = nVar;
        this.f29908e = aVar;
        this.f29910g = aVar2;
    }

    private final ey d(ey eyVar, long j7) {
        ec ecVar = (ec) this.f29906c.get(j7);
        if (ecVar == null) {
            return fc.f19260a;
        }
        int size = ecVar.size();
        ex exVar = new ex(size + size);
        Iterator itA = kw.a(ecVar);
        while (itA.hasNext()) {
            b bVar = (b) itA.next();
            if (com.google.android.libraries.navigation.internal.oi.a.b(bVar.f29901a, eyVar)) {
                exVar.addAll(f29904a);
            } else {
                df dfVar = bVar.f29901a.f12206d;
                if (((dfVar == null ? df.f11779a : dfVar).f11781b & 4) != 0) {
                    if (dfVar == null) {
                        dfVar = df.f11779a;
                    }
                    ak akVar = dfVar.f11784e;
                    if (akVar == null) {
                        akVar = ak.f11477a;
                    }
                    exVar.addAll(akVar.f11479b);
                }
            }
        }
        return !exVar.isEmpty() ? new fb(exVar) : fc.f19260a;
    }

    @Override // com.google.android.libraries.navigation.internal.oh.f
    public final ey a(long j7) {
        ey eyVarD;
        this.f29908e.a();
        ey eyVar = ((com.google.android.libraries.navigation.internal.nv.f) this.f29907d).f29604b;
        synchronized (this.f29906c) {
            eyVarD = d(eyVar, j7);
        }
        return eyVarD;
    }

    public final void b(List list) {
        hc hcVar = new hc();
        ArrayList arrayList = new ArrayList();
        synchronized (this.f29905b) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Set set = (Set) this.f29905b.get((Long) it.next());
                    if (set != null) {
                        hcVar.addAll(set);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LongSparseArray longSparseArray = new LongSparseArray(list.size());
        n nVar = this.f29907d;
        this.f29908e.a();
        LongSparseArray longSparseArray2 = this.f29906c;
        ey eyVar = ((com.google.android.libraries.navigation.internal.nv.f) nVar).f29604b;
        synchronized (longSparseArray2) {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Long l6 = (Long) it2.next();
                    ec ecVar = (ec) this.f29906c.get(l6.longValue());
                    if (ecVar != null) {
                        Iterable iterableG = da.c(ecVar).d(new aa() { // from class: com.google.android.libraries.navigation.internal.oh.a
                            @Override // com.google.android.libraries.navigation.internal.ya.aa
                            public final Object a(Object obj) {
                                fu fuVar = d.f29904a;
                                return ((b) obj).f29901a;
                            }
                        }).g();
                        if (iterableG instanceof Collection) {
                            arrayList.addAll((Collection) iterableG);
                        } else {
                            Iterator it3 = iterableG.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(it3.next());
                            }
                        }
                        int size = ecVar.size();
                        int i7 = size + size;
                        bo.d(i7, "expectedSize");
                        fs fsVar = new fs(i7);
                        Iterator itA = kw.a(ecVar);
                        while (itA.hasNext()) {
                            b bVar = (b) itA.next();
                            if (com.google.android.libraries.navigation.internal.oi.a.b(bVar.f29901a, eyVar)) {
                                fsVar.k(f29904a);
                            } else {
                                df dfVar = bVar.f29901a.f12206d;
                                if (dfVar == null) {
                                    dfVar = df.f11779a;
                                }
                                ak akVar = dfVar.f11784e;
                                if (akVar == null) {
                                    akVar = ak.f11477a;
                                }
                                fsVar.k(akVar.f11479b);
                            }
                        }
                        longSparseArray.append(l6.longValue(), fsVar.i());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (hcVar.isEmpty()) {
            return;
        }
        ha haVar = new ha(hcVar);
        while (haVar.hasNext()) {
            c cVar = (c) haVar.next();
            if (c(cVar.f29903b.c())) {
                cVar.f29902a.e(cVar.f29903b.a());
            }
        }
        com.google.android.libraries.navigation.internal.oi.a.a(arrayList, eyVar, (com.google.android.libraries.navigation.internal.ql.f) this.f29910g.a());
    }

    public final boolean c(ez ezVar) {
        if (!this.f29909f) {
            return false;
        }
        n nVar = this.f29907d;
        this.f29908e.a();
        LongSparseArray longSparseArray = this.f29906c;
        ey eyVar = ((com.google.android.libraries.navigation.internal.nv.f) nVar).f29604b;
        synchronized (longSparseArray) {
            try {
                nj njVarListIterator = ezVar.entrySet().listIterator();
                while (njVarListIterator.hasNext()) {
                    Map.Entry entry = (Map.Entry) njVarListIterator.next();
                    if (!d(eyVar, ((Long) entry.getKey()).longValue()).equals(entry.getValue())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
