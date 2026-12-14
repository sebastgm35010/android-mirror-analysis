package com.google.android.libraries.navigation.internal.rr;

import android.app.Application;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.m;
import com.google.android.libraries.navigation.internal.aco.n;
import com.google.android.libraries.navigation.internal.bs.bk;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.bs.bv;
import com.google.android.libraries.navigation.internal.bs.z;
import com.google.android.libraries.navigation.internal.di.w;
import com.google.android.libraries.navigation.internal.hw.t;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final j f34757e = j.e("com.google.android.libraries.navigation.internal.rr.h");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f34758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f34759b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f34760c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bm.a f34761d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f34762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f34763g;

    public h(Application application, e eVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f34758a = application;
        this.f34762f = eVar;
        this.f34763g = bVar;
        eVar.a();
    }

    public static bk a(br brVar) {
        if (brVar == null) {
            return null;
        }
        return (bk) ((an) brVar.a()).f();
    }

    public static ao e(long j7, bs bsVar, w wVar, int i7) {
        double dB;
        int i8;
        bv bvVar = null;
        if (wVar == null) {
            Iterator it = bsVar.c().iterator();
            int i9 = 0;
            while (true) {
                dB = 1.0d;
                if (!it.hasNext()) {
                    break;
                }
                bv bvVar2 = (bv) it.next();
                if (!bvVar2.e()) {
                    int iB = bvVar2.b();
                    int iA = bvVar2.a();
                    if (iB == 0) {
                        if (bvVar2.f()) {
                            bvVar = bvVar2;
                            break;
                        }
                        iB = 0;
                    }
                    if (i7 >= iB && i7 <= iA && (i8 = iA - iB) > i9) {
                        bvVar = bvVar2;
                        i9 = i8;
                    }
                }
            }
        } else {
            List<bv> listC = bsVar.c();
            int i10 = bsVar.a().f21045m;
            double d7 = 0.0d;
            for (bv bvVar3 : listC) {
                dB = wVar.b(j7, i10 - bvVar3.a(), i10 - bvVar3.b());
                if (dB >= 0.98d) {
                    bvVar = bvVar3;
                } else if (!bvVar3.e() && dB > d7) {
                    d7 = dB;
                    bvVar = bvVar3;
                }
            }
            dB = d7;
        }
        return new ao(bvVar, Double.valueOf(dB));
    }

    @Deprecated
    private final String h(int i7, int i8) {
        return this.f34758a.getString(i8, t.a(this.f34758a, i7 + (this.f34763g.g().toEpochMilli() / 1000)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.libraries.navigation.internal.rs.d b(bs bsVar, bv bvVar, double d7, int i7) {
        c cVar;
        String strA;
        if (bvVar == null) {
            return null;
        }
        bk bkVarA = a(bvVar.c());
        if (bkVarA == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f34757e.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1498)).p("StepGuidanceWithDistance.SpokenText was null, this should never happen");
            return null;
        }
        boolean zF = bvVar.f();
        String str = bkVarA.f21004a;
        int i8 = 0;
        if (zF) {
            e eVar = this.f34762f;
            bm.a aVarB = eVar.f34740c.b(this.f34761d);
            bm.a aVar = bm.a.KILOMETERS;
            int iOrdinal = aVarB.ordinal();
            if (iOrdinal != 1) {
                cVar = iOrdinal != 2 ? eVar.f34741d : eVar.f34743f;
            } else {
                cVar = eVar.f34742e;
            }
            int size = cVar.size();
            while (true) {
                if (i8 >= size) {
                    ((com.google.android.libraries.navigation.internal.ye.h) e.f34738a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1497)).q("Cannot format distance: %s", i7);
                    strA = "";
                    break;
                }
                b bVar = (b) cVar.get(i8);
                i8++;
                if (i7 < bVar.f34734b) {
                    strA = bVar.a(i7);
                    break;
                }
            }
            String strReplace = str.replace("$IN_X_DISTANCE", strA);
            i8 = !str.equals(strReplace) ? 1 : 0;
            str = strReplace;
        }
        com.google.android.libraries.navigation.internal.rs.a aVar2 = new com.google.android.libraries.navigation.internal.rs.a(str, bvVar, d7);
        com.google.android.libraries.navigation.internal.rs.d dVarB = com.google.android.libraries.navigation.internal.rs.d.b(bsVar, str, z.b(bkVarA.f21005b), i8 == 0 ? bkVarA.f21006c : null);
        dVarB.f34797f = aVar2;
        return dVarB;
    }

    public final com.google.android.libraries.navigation.internal.rs.d c(int i7, List list, int i8, String str) {
        int i9;
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (!sb.toString().isEmpty()) {
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            int iA = m.a(nVar.f14516d);
            if (iA == 0) {
                iA = m.f14507a;
            }
            if (iA != m.f14508b) {
                i9 = i8;
            } else if (i8 != -1) {
                sb.append(h(i8, com.google.android.libraries.navigation.internal.ef.h.E));
            } else {
                i9 = -1;
            }
            int iA2 = m.a(nVar.f14516d);
            if (iA2 == 0) {
                iA2 = m.f14507a;
            }
            if (iA2 != m.f14510d || i9 == -1) {
                int iA3 = m.a(nVar.f14516d);
                if (iA3 == 0) {
                    iA3 = m.f14507a;
                }
                if (iA3 != m.f14509c || str == null) {
                    sb.append(nVar.f14515c);
                } else {
                    sb.append(str);
                }
            } else {
                sb.append(h(i9, com.google.android.libraries.navigation.internal.ef.h.F));
            }
        }
        return new com.google.android.libraries.navigation.internal.rs.d(com.google.android.libraries.navigation.internal.rs.c.OTHER, null, sb.toString(), null, null, i7);
    }

    public final com.google.android.libraries.navigation.internal.rs.d d(bs bsVar, long j7, int i7, w wVar) {
        Integer num = (Integer) this.f34759b.get(bsVar);
        if (num != null) {
            float fIntValue = num.intValue();
            float fIntValue2 = num.intValue();
            float fIntValue3 = i7 - num.intValue();
            if (fIntValue3 >= (-(fIntValue * 0.2f)) && fIntValue3 <= fIntValue2 * 0.4f) {
                i7 = num.intValue();
            }
        }
        int i8 = i7;
        ao aoVarE = e(j7, bsVar, wVar, i8);
        return b(bsVar, (bv) aoVarE.f39444a, ((Double) aoVarE.f39445b).doubleValue(), i8);
    }

    public final synchronized void f() {
        g();
    }

    public final void g() {
        this.f34759b.clear();
        this.f34760c.clear();
    }
}
