package com.google.android.libraries.navigation.internal.sh;

import android.accounts.Account;
import android.content.Context;
import android.content.res.Resources;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.hz;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.aef.ky;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yv.es;
import com.google.android.libraries.navigation.internal.yv.eu;
import com.google.android.libraries.navigation.internal.yv.ew;
import com.google.android.libraries.navigation.internal.yv.ex;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public class i implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35474j = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sh.i");
    private final com.google.android.libraries.navigation.internal.zc.c A;
    private final int B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f35475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dq.c f35476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bl f35477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f35478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sm.p f35479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sm.aa f35480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final an f35482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final an f35483i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Context f35484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.l f35485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.k f35486m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f35487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f35488o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f35489p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f35490q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.n f35491r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final bl f35492s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hc.ab f35493t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.a f35494u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.au.k f35495v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final an f35496w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final an f35497x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rn.a f35498y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ay.c f35499z;

    public i(Context context, com.google.android.libraries.navigation.internal.gc.l lVar, com.google.android.libraries.navigation.internal.rp.k kVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.d dVar2, String str, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rn.a aVar, bl blVar, bl blVar2, com.google.android.libraries.navigation.internal.dq.c cVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hc.ab abVar, com.google.android.libraries.navigation.internal.dd.a aVar2, com.google.android.libraries.navigation.internal.au.k kVar2, an anVar, an anVar2, com.google.android.libraries.navigation.internal.ay.c cVar2, an anVar3, an anVar4, com.google.android.libraries.navigation.internal.zc.c cVar3) {
        this.f35484k = context;
        this.f35485l = lVar;
        this.f35486m = kVar;
        this.f35487n = dVar;
        this.f35488o = bVar2;
        this.f35489p = eVar;
        this.f35475a = dVar2;
        this.f35490q = str;
        this.f35491r = nVar;
        this.f35498y = aVar;
        this.f35477c = blVar;
        this.f35492s = blVar2;
        this.f35476b = cVar;
        this.f35478d = bVar;
        this.f35493t = abVar;
        this.f35499z = cVar2;
        this.f35496w = anVar3;
        this.f35497x = anVar4;
        this.f35494u = aVar2;
        ar.r(kVar2, "projectedModeController");
        this.f35495v = kVar2;
        this.f35482h = anVar;
        this.f35483i = anVar2;
        this.A = cVar3;
        this.B = g.f35466b;
        this.f35481g = -1;
    }

    private static String f(String str) {
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a A[PHI: r4
  0x004a: PHI (r4v1 java.lang.String) = 
  (r4v0 java.lang.String)
  (r4v0 java.lang.String)
  (r4v5 java.lang.String)
  (r4v5 java.lang.String)
  (r4v5 java.lang.String)
 binds: [B:3:0x0008, B:5:0x000e, B:7:0x001c, B:9:0x0020, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        String str;
        Long lValueOf;
        int i7;
        com.google.android.libraries.navigation.internal.rt.d dVar = cVar.f34814c;
        String str2 = "";
        if (dVar != null) {
            com.google.android.libraries.navigation.internal.rl.f fVar = dVar.f34805a;
            com.google.android.libraries.navigation.internal.rl.f fVar2 = com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV;
            if (fVar == fVar2) {
                str2 = dVar.f34807c;
                bd bdVarF = dVar.a(this.f35484k).f();
                if (bdVarF == null || dVar.f34805a != fVar2) {
                    str = null;
                    lValueOf = null;
                } else {
                    ij ijVar = bdVarF.f20975c;
                    if ((ijVar.f17218b & 8) != 0) {
                        hz hzVar = ijVar.f17222f;
                        if (hzVar == null) {
                            hzVar = hz.f17180a;
                        }
                        int i8 = hzVar.f17182b;
                        String str3 = (i8 & 2) != 0 ? hzVar.f17184d : null;
                        if ((i8 & 4) != 0) {
                            lValueOf = Long.valueOf(hzVar.f17185e);
                            str = str3;
                        } else {
                            str = str3;
                        }
                    } else {
                        str = null;
                    }
                    lValueOf = null;
                }
            } else {
                str = null;
                lValueOf = null;
            }
        } else {
            str = null;
            lValueOf = null;
        }
        al alVar = cVar.f34813b;
        com.google.android.libraries.navigation.internal.rl.f fVar3 = cVar.f34812a;
        int i9 = this.f35481g + 1;
        this.f35481g = i9;
        hashCode();
        ar.k(this.f35479e == null);
        com.google.android.libraries.navigation.internal.gk.d dVar2 = this.f35475a;
        com.google.android.libraries.navigation.internal.gk.q qVarB = dVar2.b();
        ky kyVarS = dVar2.S();
        String strF = f(str2);
        es esVar = (es) ex.f41816a.q();
        int iZ = qVarB.z();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar = (ex) esVar.f15117b;
        exVar.f41817b |= 4194304;
        exVar.f41840y = iZ;
        int iX = qVarB.x();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar2 = (ex) esVar.f15117b;
        exVar2.f41817b |= 2097152;
        exVar2.f41839x = iX;
        com.google.android.libraries.navigation.internal.rl.f fVar4 = com.google.android.libraries.navigation.internal.rl.f.FREE_NAV;
        int iOrdinal = fVar3.ordinal();
        if (iOrdinal == 0) {
            i7 = ew.f41813c;
        } else if (iOrdinal != 1) {
            ((com.google.android.libraries.navigation.internal.ye.h) f35474j.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1639)).s("NAVLOG: Unrecognized navigation mode: %s", fVar3);
            i7 = ew.f41811a;
        } else {
            i7 = ew.f41812b;
        }
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        bi biVar = esVar.f15117b;
        ex exVar3 = (ex) biVar;
        int i10 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        exVar3.f41841z = i10;
        exVar3.f41817b |= 268435456;
        if (!biVar.G()) {
            esVar.x();
        }
        ex exVar4 = (ex) esVar.f15117b;
        exVar4.A = alVar.f14776k;
        exVar4.f41817b |= 536870912;
        boolean zI = qVarB.I();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar5 = (ex) esVar.f15117b;
        exVar5.f41817b |= 1;
        exVar5.f41819d = zI;
        boolean zK = qVarB.K();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar6 = (ex) esVar.f15117b;
        exVar6.f41817b |= 2;
        exVar6.f41820e = zK;
        int iU = qVarB.u();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar7 = (ex) esVar.f15117b;
        exVar7.f41817b |= 4;
        exVar7.f41821f = iU;
        int iF = qVarB.f();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar8 = (ex) esVar.f15117b;
        exVar8.f41817b |= 8;
        exVar8.f41822g = iF;
        int iW = qVarB.w();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar9 = (ex) esVar.f15117b;
        exVar9.f41817b |= 16;
        exVar9.f41823h = iW;
        int iH = qVarB.h();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar10 = (ex) esVar.f15117b;
        exVar10.f41817b |= 32;
        exVar10.f41824i = iH;
        int iO = qVarB.o();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar11 = (ex) esVar.f15117b;
        exVar11.f41817b |= 64;
        exVar11.f41825j = iO;
        int iL = qVarB.l();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar12 = (ex) esVar.f15117b;
        exVar12.f41817b |= 128;
        exVar12.f41826k = iL;
        int iS = qVarB.s();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar13 = (ex) esVar.f15117b;
        exVar13.f41817b |= 256;
        exVar13.f41827l = iS;
        int iQ = qVarB.q();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar14 = (ex) esVar.f15117b;
        exVar14.f41817b |= 512;
        exVar14.f41828m = iQ;
        int iR = qVarB.r();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar15 = (ex) esVar.f15117b;
        exVar15.f41817b |= 1024;
        exVar15.f41829n = iR;
        int iV = qVarB.v();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar16 = (ex) esVar.f15117b;
        exVar16.f41817b |= 2048;
        exVar16.f41830o = iV;
        int iM = qVarB.m();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar17 = (ex) esVar.f15117b;
        exVar17.f41817b |= 4096;
        exVar17.f41831p = iM;
        boolean zM = qVarB.M();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar18 = (ex) esVar.f15117b;
        exVar18.f41817b |= 8192;
        exVar18.f41832q = zM;
        boolean zN = qVarB.N();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar19 = (ex) esVar.f15117b;
        exVar19.f41817b |= 16384;
        exVar19.f41833r = zN;
        boolean zO = qVarB.O();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar20 = (ex) esVar.f15117b;
        exVar20.f41817b |= 32768;
        exVar20.f41834s = zO;
        int iN = qVarB.n();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar21 = (ex) esVar.f15117b;
        exVar21.f41817b |= 65536;
        exVar21.f41835t = iN;
        int iG = qVarB.g();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar22 = (ex) esVar.f15117b;
        exVar22.f41817b |= 131072;
        exVar22.f41836u = iG;
        boolean zP = qVarB.P();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar23 = (ex) esVar.f15117b;
        exVar23.f41817b |= 262144;
        exVar23.f41837v = zP;
        int iP = qVarB.p();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar24 = (ex) esVar.f15117b;
        exVar24.f41817b |= 524288;
        exVar24.f41838w = iP;
        int i11 = qVarB.i();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar25 = (ex) esVar.f15117b;
        exVar25.f41817b |= 1073741824;
        exVar25.B = i11;
        int iJ = qVarB.j();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar26 = (ex) esVar.f15117b;
        exVar26.f41817b |= Integer.MIN_VALUE;
        exVar26.C = iJ;
        int iT = qVarB.t();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar27 = (ex) esVar.f15117b;
        exVar27.f41818c |= 1;
        exVar27.D = iT;
        int iD = qVarB.d();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar28 = (ex) esVar.f15117b;
        exVar28.f41818c |= 4;
        exVar28.E = iD;
        int iC = qVarB.c();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar29 = (ex) esVar.f15117b;
        exVar29.f41818c |= 8;
        exVar29.F = iC;
        boolean zJ = qVarB.J();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar30 = (ex) esVar.f15117b;
        exVar30.f41818c |= 16;
        exVar30.G = zJ;
        boolean zL = qVarB.L();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        bi biVar2 = esVar.f15117b;
        ex exVar31 = (ex) biVar2;
        exVar31.f41818c |= 32;
        exVar31.H = zL;
        if (!biVar2.G()) {
            esVar.x();
        }
        ex exVar32 = (ex) esVar.f15117b;
        exVar32.f41818c |= 128;
        exVar32.I = false;
        float f7 = qVarB.A().f16479b;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar33 = (ex) esVar.f15117b;
        exVar33.f41818c |= 256;
        exVar33.J = f7;
        float f8 = qVarB.A().f16480c;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar34 = (ex) esVar.f15117b;
        exVar34.f41818c |= 512;
        exVar34.K = f8;
        float f9 = qVarB.A().f16481d;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar35 = (ex) esVar.f15117b;
        exVar35.f41818c |= 1024;
        exVar35.L = f9;
        float f10 = qVarB.A().f16482e;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar36 = (ex) esVar.f15117b;
        exVar36.f41818c |= 2048;
        exVar36.M = f10;
        boolean z6 = qVarB.A().f16485h;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar37 = (ex) esVar.f15117b;
        exVar37.f41818c |= 32768;
        exVar37.P = z6;
        int i12 = qVarB.A().f16483f;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar38 = (ex) esVar.f15117b;
        exVar38.f41818c |= 65536;
        exVar38.Q = i12;
        int i13 = qVarB.A().f16484g;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar39 = (ex) esVar.f15117b;
        exVar39.f41818c |= 131072;
        exVar39.R = i13;
        int i14 = qVarB.A().f16486i;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar40 = (ex) esVar.f15117b;
        exVar40.f41818c |= 262144;
        exVar40.S = i14;
        int iK = qVarB.k();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar41 = (ex) esVar.f15117b;
        exVar41.f41818c |= 8192;
        exVar41.O = iK;
        if (alVar == al.TRANSIT) {
            int iE = qVarB.e();
            if (iE > 0) {
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                ex exVar42 = (ex) esVar.f15117b;
                exVar42.f41818c |= 4;
                exVar42.E = iE;
            }
            bi biVar3 = esVar.f15117b;
            boolean z7 = ((ex) biVar3).f41820e && kyVarS.f17478c;
            if (!biVar3.G()) {
                esVar.x();
            }
            bi biVar4 = esVar.f15117b;
            ex exVar43 = (ex) biVar4;
            exVar43.f41817b |= 2;
            exVar43.f41820e = z7;
            if (!biVar4.G()) {
                esVar.x();
            }
            ex exVar44 = (ex) esVar.f15117b;
            exVar44.f41817b |= 1;
            exVar44.f41819d = false;
        }
        qVarB.H();
        Resources resources = this.f35484k.getResources();
        int identifier = resources.getIdentifier("config_navBarInteractionMode", TypedValues.Custom.S_INT, "android");
        if (identifier != 0) {
            int integer = resources.getInteger(identifier);
            if (integer == 0) {
                int i15 = eu.f41806b;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                ex exVar45 = (ex) esVar.f15117b;
                int i16 = i15 - 1;
                if (i15 == 0) {
                    throw null;
                }
                exVar45.N = i16;
                exVar45.f41818c |= 4096;
            } else if (integer == 1) {
                int i17 = eu.f41807c;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                ex exVar46 = (ex) esVar.f15117b;
                int i18 = i17 - 1;
                if (i17 == 0) {
                    throw null;
                }
                exVar46.N = i18;
                exVar46.f41818c |= 4096;
            } else if (integer == 2) {
                int i19 = eu.f41808d;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                ex exVar47 = (ex) esVar.f15117b;
                int i20 = i19 - 1;
                if (i19 == 0) {
                    throw null;
                }
                exVar47.N = i20;
                exVar47.f41818c |= 4096;
            } else {
                int i21 = eu.f41805a;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                ex exVar48 = (ex) esVar.f15117b;
                int i22 = i21 - 1;
                if (i21 == 0) {
                    throw null;
                }
                exVar48.N = i22;
                exVar48.f41818c |= 4096;
            }
        }
        h hVar = new h(i9, esVar, strF, str, lValueOf);
        int i23 = this.B;
        int i24 = g.f35467c;
        if (i23 == i24 || hVar.c() || hVar.b()) {
            int iA = ew.a(hVar.a().f41841z);
            if (iA == 0) {
                iA = ew.f41811a;
            }
            if (iA == ew.f41812b || hVar.a().G) {
                com.google.android.libraries.navigation.internal.dq.c cVar2 = this.f35476b;
                int i25 = this.B;
                com.google.android.libraries.navigation.internal.fz.h hVarC = cVar2.c();
                if (i25 == i24) {
                    this.f35480f = c(hVar);
                    return;
                }
                com.google.android.libraries.navigation.internal.sm.aa aaVarC = c(hVar);
                this.f35480f = aaVarC;
                d(hVarC, hVar, aaVarC);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        ap apVar = ap.NAVIGATION_INTERNAL;
        apVar.f();
        this.f35481g++;
        hashCode();
        apVar.f();
        com.google.android.libraries.navigation.internal.sm.p pVar = this.f35479e;
        if (pVar != null) {
            pVar.f(z6, new Runnable() { // from class: com.google.android.libraries.navigation.internal.sh.f
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            this.f35479e = null;
            pVar.f35786c.b();
        }
    }

    public final com.google.android.libraries.navigation.internal.sm.aa c(h hVar) {
        boolean zX = this.f35487n.x(com.google.android.libraries.navigation.internal.hi.y.R, false);
        Context context = this.f35484k;
        ex exVarA = hVar.a();
        String strC = com.google.android.libraries.navigation.internal.hp.b.c(com.google.android.libraries.navigation.internal.ib.a.b(context));
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f35488o;
        String strB = com.google.android.libraries.navigation.internal.hp.b.b();
        int i7 = this.B;
        int i8 = g.f35466b;
        long epochMilli = bVar.g().toEpochMilli();
        boolean z6 = i7 == i8;
        return com.google.android.libraries.navigation.internal.sm.aa.d(exVarA, strC, strB, this.f35490q, hVar.f35470b, z6, hVar.f35471c, hVar.f35472d, epochMilli, this.f35488o.c(), zX, com.google.android.libraries.navigation.internal.gc.n.b(this.f35484k));
    }

    public final void d(final Account account, final h hVar, final com.google.android.libraries.navigation.internal.sm.aa aaVar) {
        if (ap.i(ap.NAVIGATION_INTERNAL)) {
            e(account, hVar, aaVar);
        } else {
            this.f35477c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sh.e
                @Override // java.lang.Runnable
                public final void run() {
                    ap.NAVIGATION_INTERNAL.f();
                    h hVar2 = hVar;
                    int i7 = hVar2.f35469a;
                    i iVar = this.f35461a;
                    if (i7 != iVar.f35481g) {
                        iVar.hashCode();
                    } else {
                        iVar.e(account, hVar2, aaVar);
                    }
                }
            });
        }
    }

    public final void e(Account account, h hVar, com.google.android.libraries.navigation.internal.sm.aa aaVar) {
        ap.NAVIGATION_INTERNAL.f();
        int iA = ew.a(hVar.a().f41841z);
        if (iA == 0) {
            iA = ew.f41811a;
        }
        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) this.f35478d.a(com.google.android.libraries.navigation.internal.kd.ah.f27357b);
        al alVarB = al.b(hVar.a().A);
        if (alVarB == null) {
            alVarB = al.DRIVE;
        }
        jVar.b(alVarB.f14776k);
        ((com.google.android.libraries.navigation.internal.kb.i) this.f35478d.a(this.B == g.f35466b ? com.google.android.libraries.navigation.internal.kd.ah.f27359d : com.google.android.libraries.navigation.internal.kd.ah.f27358c)).a();
        ((com.google.android.libraries.navigation.internal.kb.i) this.f35478d.a(iA == ew.f41812b ? com.google.android.libraries.navigation.internal.kd.ah.f27360e : com.google.android.libraries.navigation.internal.kd.ah.f27361f)).a();
        hashCode();
        ar.k(this.f35479e == null);
        Context context = this.f35484k;
        com.google.android.libraries.navigation.internal.gc.l lVar = this.f35485l;
        com.google.android.libraries.navigation.internal.rp.k kVar = this.f35486m;
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f35487n;
        com.google.android.libraries.navigation.internal.hc.ab abVar = this.f35493t;
        com.google.android.libraries.navigation.internal.rc.n nVar = this.f35491r;
        com.google.android.libraries.navigation.internal.rn.a aVar = this.f35498y;
        bl blVar = this.f35477c;
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f35489p;
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f35488o;
        bl blVar2 = this.f35492s;
        com.google.android.libraries.navigation.internal.kc.b bVar2 = this.f35478d;
        this.f35476b.a();
        com.google.android.libraries.navigation.internal.dd.a aVar2 = this.f35494u;
        com.google.android.libraries.navigation.internal.au.k kVar2 = this.f35495v;
        com.google.android.libraries.navigation.internal.ay.c cVar = this.f35499z;
        com.google.android.libraries.navigation.internal.gk.d dVar2 = this.f35475a;
        com.google.android.libraries.navigation.internal.gk.q qVarB = dVar2.b();
        dVar2.v();
        com.google.android.libraries.navigation.internal.sm.p pVar = new com.google.android.libraries.navigation.internal.sm.p(context, lVar, kVar, dVar, abVar, nVar, aVar, blVar, eVar, bVar, blVar2, bVar2, aVar2, kVar2, cVar, qVarB, aaVar, this.f35475a, this.f35496w, this.f35497x, this.A);
        this.f35479e = pVar;
        pVar.e();
    }
}
