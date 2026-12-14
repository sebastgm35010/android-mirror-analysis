package com.google.android.libraries.navigation.internal.dx;

import com.google.android.libraries.geo.mapcore.api.model.aa;
import com.google.android.libraries.geo.mapcore.api.model.an;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bg;
import com.google.android.libraries.navigation.internal.bs.bn;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements com.google.android.libraries.navigation.internal.nu.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23292a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bd f23293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.b f23294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.my.a f23295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bg f23297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f23298g;

    public s(bd bdVar, bg bgVar, float f7, com.google.android.libraries.navigation.internal.my.a aVar, double d7, double d8) {
        this.f23293b = bdVar;
        this.f23297f = bgVar;
        this.f23298g = f7;
        this.f23295d = aVar;
        com.google.android.libraries.geo.mapcore.api.model.b bVar = new com.google.android.libraries.geo.mapcore.api.model.b(d7);
        this.f23294c = bVar;
        bVar.h(0.0d, d7 + d8, d8);
        this.f23296e = aVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004c  */
    public static double a(com.google.android.libraries.navigation.internal.ns.a aVar, bd bdVar, double d7) {
        an anVar;
        if (aVar == null || bdVar == null) {
            return Double.NaN;
        }
        com.google.android.libraries.navigation.internal.di.o oVar = (com.google.android.libraries.navigation.internal.di.o) aVar;
        z zVarA = z.A(oVar.f22704b, oVar.f22705c);
        double dE = zVarA.e();
        float f7 = oVar.f22706d;
        double dMax = Math.max(50.0d, f7 + f7) * dE;
        r rVar = new r(bdVar);
        double dE2 = oVar.o().f22605i.e(bdVar.W);
        if (Double.isNaN(dE2)) {
            anVar = null;
        } else {
            bd bdVar2 = rVar.f23291a;
            if (dE2 < 0.0d || dE2 > bdVar2.H) {
                anVar = null;
            } else {
                List listL = bdVar2.L();
                int iH = bdVar2.h(dE2);
                if (iH == listL.size() - 1) {
                    z zVar = (z) listL.get(iH);
                    anVar = new an(zVar, iH > 0 ? z.a((z) listL.get(iH - 1), zVar) : 0.0d, 0.0d, iH);
                } else {
                    double dA = bdVar2.a(iH);
                    int i7 = iH + 1;
                    double dA2 = bdVar2.a(i7) - dA;
                    double d8 = dA2 != 0.0d ? (dE2 - dA) / dA2 : 0.0d;
                    z zVar2 = (z) listL.get(iH);
                    z zVar3 = (z) listL.get(i7);
                    z zVar4 = new z();
                    z.H(zVar2, zVar3, (float) d8, zVar4);
                    anVar = new an(zVar4, z.a(zVar2, zVar3), 0.0d, iH);
                }
            }
        }
        if (anVar != null && anVar.f3646a.h(zVarA) < dMax) {
            return bdVar.d(anVar);
        }
        List listAa = bdVar.aa(zVarA, dMax, bdVar.o(), Integer.MAX_VALUE);
        if (!Double.isNaN(d7)) {
            double dMin = dE * Math.min(100.0d, ((double) oVar.f22706d) + 20.0d);
            Iterator it = listAa.iterator();
            while (it.hasNext()) {
                double d9 = bdVar.d((an) it.next());
                double d10 = d9 - d7;
                if ((-dMin) < d10 && d10 < dMin) {
                    return d9;
                }
            }
        }
        Iterator it2 = listAa.iterator();
        while (true) {
            int i8 = 0;
            if (!it2.hasNext()) {
                if (listAa.isEmpty()) {
                    return Double.NaN;
                }
                return bdVar.d((an) listAa.get(0));
            }
            an anVar2 = (an) it2.next();
            if (!aVar.u() || aa.a((float) anVar2.f3647b, aVar.f()) < 120.0f) {
                if (com.google.android.libraries.navigation.internal.pb.e.a(bdVar.f20980h)) {
                    int i9 = anVar2.f3648c;
                    bn[] bnVarArr = bdVar.f20982j;
                    bn bnVar = null;
                    while (i8 < bnVarArr.length) {
                        bn bnVar2 = bnVarArr[i8];
                        if (bnVar2.f21043k > i9) {
                            break;
                        }
                        i8++;
                        bnVar = bnVar2;
                    }
                    com.google.android.libraries.navigation.internal.pb.d dVarA = bnVar == null ? null : com.google.android.libraries.navigation.internal.pb.d.a(bnVar.D);
                    com.google.android.libraries.navigation.internal.pb.d dVar = oVar.f22715m;
                    if (dVar == null || (dVarA != null && dVar.equals(dVarA))) {
                    }
                }
                return bdVar.d(anVar2);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.q
    public final float b() {
        double dE;
        synchronized (this.f23292a) {
            dE = this.f23294c.e(Math.min((this.f23295d.a() - this.f23296e) / 1000.0d, 1.0d)) - ((double) this.f23298g);
        }
        return (float) dE;
    }
}
