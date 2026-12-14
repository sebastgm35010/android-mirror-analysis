package com.google.android.libraries.navigation.internal.bs;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.co;
import com.google.android.libraries.navigation.internal.aco.cq;
import com.google.android.libraries.navigation.internal.aco.lc;
import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.aco.lj;
import com.google.android.libraries.navigation.internal.aco.ll;
import com.google.android.libraries.navigation.internal.aco.ln;
import com.google.android.libraries.navigation.internal.aco.lp;
import com.google.android.libraries.navigation.internal.aco.lq;
import com.google.android.libraries.navigation.internal.aco.lx;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cg implements Serializable {
    public static final cg G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21101a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bs.cg");
    private static final long serialVersionUID = 5027661431752341498L;

    static {
        cg cgVarI = L().I();
        G = cgVarI;
        er.r(cgVarI, cgVarI);
    }

    public static cf L() {
        q qVar = new q();
        qVar.c(lh.ENTITY_TYPE_DEFAULT);
        qVar.t(com.google.android.libraries.navigation.internal.acn.ar.UNKNOWN_PARKING_DIFFICULTY);
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        qVar.i(erVar);
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        cf cfVarF = qVar.G(xVar).j(xVar.B()).F(erVar);
        cfVarF.q(false);
        cfVarF.y();
        cfVarF.v(false);
        cfVarF.w(-1);
        cfVarF.A(true);
        q qVar2 = (q) cfVarF;
        qVar2.f21150i = (byte) (qVar2.f21150i | 16);
        cfVarF.p(0);
        cfVarF.f21100j = 0;
        return cfVarF;
    }

    public static cg M(String str, com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        return aa(null, rVar).I();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0172  */
    /* JADX WARN: Code duplicated, block: B:105:0x0183  */
    /* JADX WARN: Code duplicated, block: B:107:0x0187  */
    /* JADX WARN: Code duplicated, block: B:111:0x0194  */
    /* JADX WARN: Code duplicated, block: B:113:0x019c  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x0106  */
    /* JADX WARN: Code duplicated, block: B:71:0x010f  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0133  */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:94:0x0161  */
    /* JADX WARN: Code duplicated, block: B:97:0x0167  */
    /* JADX WARN: Code duplicated, block: B:99:0x016e  */
    public static cg N(lq lqVar, Context context) {
        lh lhVarB;
        boolean z6;
        boolean z7;
        cf cfVarL;
        lh lhVarB2;
        int iA;
        lh lhVarB3;
        lp lpVar;
        int iB;
        cq cqVar;
        lh lhVarB4;
        lh lhVarB5;
        com.google.android.libraries.navigation.internal.acn.h hVar;
        com.google.android.libraries.navigation.internal.acn.z zVar;
        String str;
        int iA2;
        lh lhVarB6 = lh.b(lqVar.f14472k);
        if (lhVarB6 == null) {
            lhVarB6 = lh.ENTITY_TYPE_DEFAULT;
        }
        lh lhVar = lh.ENTITY_TYPE_MY_LOCATION;
        cf cfVarZ = null;
        boolean z8 = true;
        if (lhVarB6 != lhVar) {
            lhVarB = lh.b(lqVar.f14472k);
            if (lhVarB == null) {
                lhVarB = lh.ENTITY_TYPE_DEFAULT;
            }
            z6 = false;
            if (lhVarB != lhVar) {
                z7 = true;
            } else {
                iA2 = ln.a(lqVar.f14464c);
                if (iA2 == 0) {
                    iA2 = ln.f14453a;
                }
                if (iA2 == ln.f14456d) {
                    z7 = false;
                } else {
                    z7 = true;
                }
            }
            com.google.android.libraries.navigation.internal.ya.ar.b(z7, "Waypoint is for user location.");
            cfVarL = L();
            if ((lqVar.f14463b & 2) != 0) {
                cfVarL.x(lqVar.f14465d);
                z8 = false;
            }
            if ((lqVar.f14463b & 4) != 0) {
                str = lqVar.f14466e;
                if (!str.isEmpty()) {
                    cfVarL.o(com.google.android.libraries.geo.mapcore.api.model.j.d(str));
                    z8 = false;
                }
            }
            if ((lqVar.f14463b & 8) != 0) {
                zVar = lqVar.f14467f;
                if (zVar == null) {
                    zVar = com.google.android.libraries.navigation.internal.acn.z.f13326a;
                }
                cfVarL.h(com.google.android.libraries.geo.mapcore.api.model.r.a(zVar));
                z8 = false;
            }
            if ((lqVar.f14463b & 1024) != 0) {
                hVar = lqVar.f14473l;
                if (hVar == null) {
                    hVar = com.google.android.libraries.navigation.internal.acn.h.f13251a;
                }
                cfVarL.r(com.google.android.libraries.navigation.internal.pb.d.a(hVar));
                z8 = false;
            }
            if ((lqVar.f14463b & 4096) != 0) {
                cfVarL.G(com.google.android.libraries.navigation.internal.adh.x.v(lqVar.f14474m));
                z8 = false;
            }
            if ((lqVar.f14463b & 256) != 0) {
                cfVarL.z(lqVar.f14471j);
                z8 = false;
            } else {
                cfVarL.A(false);
            }
            if ((lqVar.f14463b & 512) != 0) {
                lhVarB5 = lh.b(lqVar.f14472k);
                if (lhVarB5 == null) {
                    lhVarB5 = lh.ENTITY_TYPE_DEFAULT;
                }
                if (lhVarB5 != lh.ENTITY_TYPE_DEFAULT) {
                    z8 = false;
                }
            }
            lhVarB2 = lh.b(lqVar.f14472k);
            if (lhVarB2 == null) {
                lhVarB2 = lh.ENTITY_TYPE_DEFAULT;
            }
            cfVarL.c(lhVarB2);
            if ((lqVar.f14463b & 65536) != 0) {
                cfVarL.B(Boolean.valueOf(lqVar.f14476o));
                z8 = false;
            }
            iA = ln.a(lqVar.f14464c);
            if (iA == 0) {
                iA = ln.f14453a;
            }
            if (iA == ln.f14457e) {
                if ((lqVar.f14463b & 262144) != 0 || (coVar = lqVar.f14478q) == null) {
                }
                cfVarL.n(com.google.android.libraries.navigation.internal.ht.b.a(coVar));
                z8 = false;
            }
            lhVarB3 = lh.b(lqVar.f14472k);
            if (lhVarB3 == null) {
                lhVarB3 = lh.ENTITY_TYPE_DEFAULT;
            }
            if (lhVarB3 == lh.ENTITY_TYPE_HOME) {
                lhVarB4 = lh.b(lqVar.f14472k);
                if (lhVarB4 == null) {
                    lhVarB4 = lh.ENTITY_TYPE_DEFAULT;
                }
                if (lhVarB4 == lh.ENTITY_TYPE_WORK) {
                    if ((lqVar.f14463b & 4194304) != 0) {
                        lpVar = lqVar.f14482u;
                        if (lpVar == null) {
                            lpVar = lp.f14459a;
                        }
                        cfVarL.C(com.google.android.libraries.navigation.internal.ht.b.a(lpVar));
                        z8 = false;
                    }
                }
            } else if ((lqVar.f14463b & 4194304) != 0) {
                lpVar = lqVar.f14482u;
                if (lpVar == null) {
                    lpVar = lp.f14459a;
                }
                cfVarL.C(com.google.android.libraries.navigation.internal.ht.b.a(lpVar));
                z8 = false;
            }
            if ((lqVar.f14463b & 2097152) != 0) {
                cqVar = lqVar.f14481t;
                if (cqVar == null) {
                    cqVar = cq.f13589a;
                }
                cfVarL.L(cqVar);
                z8 = false;
            }
            if ((lqVar.f14463b & 524288) != 0) {
                iB = lj.b(lqVar.f14479r);
                if (iB == 0) {
                    iB = lj.f14442a;
                }
                cfVarL.D(iB);
            } else {
                z6 = z8;
            }
            if ((lqVar.f14463b & 1048576) != 0) {
                cfVarL.p(lqVar.f14480s);
            } else if (!z6) {
            }
            cfVarZ = cfVarL;
        } else {
            int iA3 = ln.a(lqVar.f14464c);
            if (iA3 == 0) {
                iA3 = ln.f14453a;
            }
            if (iA3 == ln.f14456d) {
                int i7 = lqVar.f14463b;
                if ((i7 & 16384) != 0) {
                    String str2 = lqVar.f14471j;
                    String str3 = lqVar.f14475n;
                    cf cfVarC = L().c(lhVar);
                    ((q) cfVarC).f21146e = str2;
                    cfVarC.A(true);
                    int i8 = er.f39868d;
                    cfVarZ = cfVarC.i(lr.f40142a);
                    ((q) cfVarZ).f21147f = str3;
                } else if ((i7 & 8) != 0) {
                    com.google.android.libraries.navigation.internal.acn.z zVar2 = lqVar.f14467f;
                    if (zVar2 == null) {
                        zVar2 = com.google.android.libraries.navigation.internal.acn.z.f13326a;
                    }
                    cfVarZ = Z(context, com.google.android.libraries.geo.mapcore.api.model.r.a(zVar2));
                } else {
                    cfVarZ = Z(context, null);
                }
            } else {
                lhVarB = lh.b(lqVar.f14472k);
                if (lhVarB == null) {
                    lhVarB = lh.ENTITY_TYPE_DEFAULT;
                }
                z6 = false;
                if (lhVarB != lhVar) {
                    z7 = true;
                } else {
                    iA2 = ln.a(lqVar.f14464c);
                    if (iA2 == 0) {
                        iA2 = ln.f14453a;
                    }
                    if (iA2 == ln.f14456d) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                }
                com.google.android.libraries.navigation.internal.ya.ar.b(z7, "Waypoint is for user location.");
                cfVarL = L();
                if ((lqVar.f14463b & 2) != 0) {
                    cfVarL.x(lqVar.f14465d);
                    z8 = false;
                }
                if ((lqVar.f14463b & 4) != 0) {
                    str = lqVar.f14466e;
                    if (!str.isEmpty()) {
                        cfVarL.o(com.google.android.libraries.geo.mapcore.api.model.j.d(str));
                        z8 = false;
                    }
                }
                if ((lqVar.f14463b & 8) != 0) {
                    zVar = lqVar.f14467f;
                    if (zVar == null) {
                        zVar = com.google.android.libraries.navigation.internal.acn.z.f13326a;
                    }
                    cfVarL.h(com.google.android.libraries.geo.mapcore.api.model.r.a(zVar));
                    z8 = false;
                }
                if ((lqVar.f14463b & 1024) != 0) {
                    hVar = lqVar.f14473l;
                    if (hVar == null) {
                        hVar = com.google.android.libraries.navigation.internal.acn.h.f13251a;
                    }
                    cfVarL.r(com.google.android.libraries.navigation.internal.pb.d.a(hVar));
                    z8 = false;
                }
                if ((lqVar.f14463b & 4096) != 0) {
                    cfVarL.G(com.google.android.libraries.navigation.internal.adh.x.v(lqVar.f14474m));
                    z8 = false;
                }
                if ((lqVar.f14463b & 256) != 0) {
                    cfVarL.z(lqVar.f14471j);
                    z8 = false;
                } else {
                    cfVarL.A(false);
                }
                if ((lqVar.f14463b & 512) != 0) {
                    lhVarB5 = lh.b(lqVar.f14472k);
                    if (lhVarB5 == null) {
                        lhVarB5 = lh.ENTITY_TYPE_DEFAULT;
                    }
                    if (lhVarB5 != lh.ENTITY_TYPE_DEFAULT) {
                        z8 = false;
                    }
                }
                lhVarB2 = lh.b(lqVar.f14472k);
                if (lhVarB2 == null) {
                    lhVarB2 = lh.ENTITY_TYPE_DEFAULT;
                }
                cfVarL.c(lhVarB2);
                if ((lqVar.f14463b & 65536) != 0) {
                    cfVarL.B(Boolean.valueOf(lqVar.f14476o));
                    z8 = false;
                }
                iA = ln.a(lqVar.f14464c);
                if (iA == 0) {
                    iA = ln.f14453a;
                }
                if (iA == ln.f14457e) {
                    co coVar = (lqVar.f14463b & 262144) != 0 ? co.f13587a : co.f13587a;
                    cfVarL.n(com.google.android.libraries.navigation.internal.ht.b.a(coVar));
                    z8 = false;
                }
                lhVarB3 = lh.b(lqVar.f14472k);
                if (lhVarB3 == null) {
                    lhVarB3 = lh.ENTITY_TYPE_DEFAULT;
                }
                if (lhVarB3 == lh.ENTITY_TYPE_HOME) {
                    lhVarB4 = lh.b(lqVar.f14472k);
                    if (lhVarB4 == null) {
                        lhVarB4 = lh.ENTITY_TYPE_DEFAULT;
                    }
                    if (lhVarB4 == lh.ENTITY_TYPE_WORK) {
                        if ((lqVar.f14463b & 4194304) != 0) {
                            lpVar = lqVar.f14482u;
                            if (lpVar == null) {
                                lpVar = lp.f14459a;
                            }
                            cfVarL.C(com.google.android.libraries.navigation.internal.ht.b.a(lpVar));
                            z8 = false;
                        }
                    }
                } else if ((lqVar.f14463b & 4194304) != 0) {
                    lpVar = lqVar.f14482u;
                    if (lpVar == null) {
                        lpVar = lp.f14459a;
                    }
                    cfVarL.C(com.google.android.libraries.navigation.internal.ht.b.a(lpVar));
                    z8 = false;
                }
                if ((lqVar.f14463b & 2097152) != 0) {
                    cqVar = lqVar.f14481t;
                    if (cqVar == null) {
                        cqVar = cq.f13589a;
                    }
                    cfVarL.L(cqVar);
                    z8 = false;
                }
                if ((lqVar.f14463b & 524288) != 0) {
                    iB = lj.b(lqVar.f14479r);
                    if (iB == 0) {
                        iB = lj.f14442a;
                    }
                    cfVarL.D(iB);
                } else {
                    z6 = z8;
                }
                if ((lqVar.f14463b & 1048576) != 0) {
                    cfVarL.p(lqVar.f14480s);
                } else if (!z6) {
                }
                cfVarZ = cfVarL;
            }
        }
        return cfVarZ == null ? G : cfVarZ.I();
    }

    private static cf Z(Context context, com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        if (context != null) {
            return aa(context.getString(com.google.android.libraries.navigation.internal.f.h.D), rVar);
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f21101a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('X')).p("Null context comes");
        return null;
    }

    private static cf aa(String str, com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        cf cfVarC = L().c(lh.ENTITY_TYPE_MY_LOCATION);
        q qVar = (q) cfVarC;
        qVar.f21146e = str;
        qVar.f21144c = rVar;
        return cfVarC;
    }

    public abstract boolean A();

    public abstract boolean B();

    public abstract boolean C();

    public abstract boolean D();

    public abstract byte[] E();

    public abstract byte[] F();

    public abstract void G();

    public abstract void H();

    public abstract void I();

    public abstract void J();

    public abstract int K();

    public final er O() {
        return da.c(p()).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bs.cd
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                cg cgVar = cg.G;
                lc lcVar = lc.f14417a;
                return (lc) ((com.google.android.libraries.navigation.internal.ht.b) obj).d((dg) lcVar.H(7), lcVar);
            }
        }).e();
    }

    public final com.google.android.libraries.navigation.internal.acn.t P() {
        com.google.android.libraries.navigation.internal.ht.b bVarG = g();
        com.google.android.libraries.navigation.internal.acn.t tVar = com.google.android.libraries.navigation.internal.acn.t.f13289a;
        return (com.google.android.libraries.navigation.internal.acn.t) com.google.android.libraries.navigation.internal.ht.b.e(bVarG, (dg) tVar.H(7), tVar);
    }

    public final lc Q() {
        com.google.android.libraries.navigation.internal.ht.b bVarE = e();
        lc lcVar = lc.f14417a;
        return (lc) com.google.android.libraries.navigation.internal.ht.b.e(bVarE, (dg) lcVar.H(7), lcVar);
    }

    public final ll R() {
        com.google.android.libraries.navigation.internal.ht.b bVarI = i();
        ll llVar = ll.f14445a;
        return (ll) com.google.android.libraries.navigation.internal.ht.b.e(bVarI, (dg) llVar.H(7), llVar);
    }

    public final lx S() {
        com.google.android.libraries.navigation.internal.ht.b bVarL = l();
        lx lxVar = lx.f14495a;
        return (lx) com.google.android.libraries.navigation.internal.ht.b.e(bVarL, (dg) lxVar.H(7), lxVar);
    }

    public final String T() {
        return Y();
    }

    public final boolean U() {
        return g() != null;
    }

    public final boolean V() {
        return com.google.android.libraries.geo.mapcore.api.model.j.h(m());
    }

    public final boolean W() {
        return n() != null;
    }

    public final boolean X() {
        return s() == lh.ENTITY_TYPE_MY_LOCATION;
    }

    public final String Y() {
        if (!com.google.android.libraries.navigation.internal.ya.aq.c(y())) {
            return y();
        }
        if (!com.google.android.libraries.navigation.internal.ya.aq.c(x())) {
            return x();
        }
        com.google.android.libraries.geo.mapcore.api.model.r rVarN = n();
        if (rVarN == null) {
            return "";
        }
        return String.format(Locale.US, "%.7f,%.7f", Double.valueOf(rVarN.f3765a), Double.valueOf(rVarN.f3766b));
    }

    public abstract int a();

    public abstract int b();

    public abstract cf c();

    public abstract com.google.android.libraries.navigation.internal.ht.b d();

    public abstract com.google.android.libraries.navigation.internal.ht.b e();

    public abstract com.google.android.libraries.navigation.internal.ht.b f();

    public abstract com.google.android.libraries.navigation.internal.ht.b g();

    public abstract com.google.android.libraries.navigation.internal.ht.b h();

    public abstract com.google.android.libraries.navigation.internal.ht.b i();

    public abstract com.google.android.libraries.navigation.internal.ht.b j();

    public abstract com.google.android.libraries.navigation.internal.ht.b k();

    public abstract com.google.android.libraries.navigation.internal.ht.b l();

    public abstract com.google.android.libraries.geo.mapcore.api.model.j m();

    public abstract com.google.android.libraries.geo.mapcore.api.model.r n();

    public abstract com.google.android.libraries.navigation.internal.pb.d o();

    public abstract er p();

    public abstract er q();

    @Deprecated
    public abstract com.google.android.libraries.navigation.internal.acn.ar r();

    public abstract lh s();

    public abstract Boolean t();

    public abstract String u();

    public abstract String v();

    public abstract String w();

    public abstract String x();

    public abstract String y();

    public abstract String z();
}
