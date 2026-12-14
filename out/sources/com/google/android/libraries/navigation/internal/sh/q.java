package com.google.android.libraries.navigation.internal.sh;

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
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public class q implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35536c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sh.q");
    private final com.google.android.libraries.navigation.internal.zc.c A;
    private final com.google.android.libraries.navigation.internal.sj.b B;
    private final com.google.android.libraries.navigation.internal.si.b C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sm.p f35537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35538b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f35539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.l f35540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.k f35541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f35542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f35543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f35544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f35545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dq.c f35546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f35547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.n f35548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final bl f35549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final bl f35550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f35551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hc.ab f35552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.a f35553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.au.k f35554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final an f35555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final an f35556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private o f35557v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private n f35558w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f35559x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rn.a f35560y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ay.c f35561z;

    public q(Context context, com.google.android.libraries.navigation.internal.gc.l lVar, com.google.android.libraries.navigation.internal.rp.k kVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.d dVar2, String str, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rn.a aVar, bl blVar, bl blVar2, com.google.android.libraries.navigation.internal.dq.c cVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hc.ab abVar, com.google.android.libraries.navigation.internal.dd.a aVar2, com.google.android.libraries.navigation.internal.au.k kVar2, com.google.android.libraries.navigation.internal.ay.c cVar2, an anVar, an anVar2, com.google.android.libraries.navigation.internal.sj.b bVar3, com.google.android.libraries.navigation.internal.si.b bVar4, com.google.android.libraries.navigation.internal.zc.c cVar3) {
        this.f35539d = context;
        this.f35540e = lVar;
        this.f35541f = kVar;
        this.f35542g = dVar;
        this.f35543h = bVar2;
        this.f35544i = eVar;
        this.f35545j = dVar2;
        this.f35547l = str;
        this.f35548m = nVar;
        this.f35560y = aVar;
        this.f35549n = blVar;
        this.f35550o = blVar2;
        this.f35546k = cVar;
        this.f35551p = bVar;
        this.f35552q = abVar;
        this.f35561z = cVar2;
        this.f35555t = anVar;
        this.f35556u = anVar2;
        this.f35553r = aVar2;
        ar.r(kVar2, "projectedModeController");
        this.f35554s = kVar2;
        this.B = bVar3;
        this.C = bVar4;
        this.A = cVar3;
        this.f35559x = true;
        this.f35538b = -1;
    }

    private static String i(String str) {
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:107:0x030e  */
    /* JADX WARN: Code duplicated, block: B:110:0x032b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0348  */
    /* JADX WARN: Code duplicated, block: B:116:0x0365  */
    /* JADX WARN: Code duplicated, block: B:119:0x037f  */
    /* JADX WARN: Code duplicated, block: B:122:0x039a  */
    /* JADX WARN: Code duplicated, block: B:125:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:128:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0403  */
    /* JADX WARN: Code duplicated, block: B:137:0x0420  */
    /* JADX WARN: Code duplicated, block: B:140:0x043d  */
    /* JADX WARN: Code duplicated, block: B:143:0x045a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0477  */
    /* JADX WARN: Code duplicated, block: B:149:0x0494  */
    /* JADX WARN: Code duplicated, block: B:152:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:155:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:158:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:161:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:163:0x0502  */
    /* JADX WARN: Code duplicated, block: B:165:0x050a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0528  */
    /* JADX WARN: Code duplicated, block: B:175:0x052f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0544  */
    /* JADX WARN: Code duplicated, block: B:183:0x056a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0570  */
    /* JADX WARN: Code duplicated, block: B:187:0x057a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0585  */
    /* JADX WARN: Code duplicated, block: B:191:0x058e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0590  */
    /* JADX WARN: Code duplicated, block: B:195:0x0593  */
    /* JADX WARN: Code duplicated, block: B:197:0x059d  */
    /* JADX WARN: Code duplicated, block: B:200:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:201:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:203:0x05b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:206:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:209:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:210:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:212:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:214:0x05df  */
    /* JADX WARN: Code duplicated, block: B:217:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:220:0x0605  */
    /* JADX WARN: Code duplicated, block: B:222:0x0609  */
    /* JADX WARN: Code duplicated, block: B:224:0x0614  */
    /* JADX WARN: Code duplicated, block: B:226:0x0616  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0155  */
    /* JADX WARN: Code duplicated, block: B:62:0x0170  */
    /* JADX WARN: Code duplicated, block: B:65:0x018b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0212  */
    /* JADX WARN: Code duplicated, block: B:83:0x022d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0248  */
    /* JADX WARN: Code duplicated, block: B:89:0x0263  */
    /* JADX WARN: Code duplicated, block: B:92:0x027e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0299  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b7  */
    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        String str;
        String str2;
        Long lValueOf;
        al alVar;
        int i7;
        boolean z6;
        String strI;
        final p pVar;
        com.google.android.libraries.navigation.internal.gk.q qVarB;
        es esVar;
        int iOrdinal;
        int i8;
        bi biVar;
        ex exVar;
        int i9;
        bi biVar2;
        Resources resources;
        int identifier;
        int integer;
        int i10;
        ex exVar2;
        int i11;
        int i12;
        ex exVar3;
        int i13;
        int i14;
        ex exVar4;
        int i15;
        int i16;
        ex exVar5;
        int i17;
        int iE;
        bi biVar3;
        boolean z7;
        bi biVar4;
        bd bdVarF;
        com.google.android.libraries.navigation.internal.rt.d dVar = cVar.f34814c;
        com.google.android.libraries.navigation.internal.rl.f fVar = cVar.f34812a;
        if (dVar != null) {
            str = dVar.f34807c;
            if (fVar == com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV && (bdVarF = dVar.a(this.f35539d).f()) != null) {
                ij ijVar = bdVarF.f20975c;
                if ((ijVar.f17218b & 8) != 0) {
                    hz hzVar = ijVar.f17222f;
                    if (hzVar == null) {
                        hzVar = hz.f17180a;
                    }
                    int i18 = hzVar.f17182b;
                    String str3 = (i18 & 2) != 0 ? hzVar.f17184d : null;
                    if ((i18 & 4) != 0) {
                        lValueOf = Long.valueOf(hzVar.f17185e);
                        str2 = str3;
                    } else {
                        str2 = str3;
                    }
                }
                lValueOf = null;
            }
            alVar = cVar.f34813b;
            i7 = this.f35538b + 1;
            this.f35538b = i7;
            hashCode();
            if (this.f35537a == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            ar.k(z6);
            com.google.android.libraries.navigation.internal.gk.d dVar2 = this.f35545j;
            strI = i(str);
            qVarB = dVar2.b();
            ky kyVarS = dVar2.S();
            esVar = (es) ex.f41816a.q();
            int iZ = qVarB.z();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar6 = (ex) esVar.f15117b;
            exVar6.f41817b |= 4194304;
            exVar6.f41840y = iZ;
            int iX = qVarB.x();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar7 = (ex) esVar.f15117b;
            exVar7.f41817b |= 2097152;
            exVar7.f41839x = iX;
            com.google.android.libraries.navigation.internal.rl.f fVar2 = com.google.android.libraries.navigation.internal.rl.f.FREE_NAV;
            iOrdinal = fVar.ordinal();
            if (iOrdinal != 0) {
                i8 = ew.f41813c;
            } else if (iOrdinal != 1) {
                i8 = ew.f41811a;
            } else {
                i8 = ew.f41812b;
            }
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            biVar = esVar.f15117b;
            exVar = (ex) biVar;
            i9 = i8 - 1;
            if (i8 != 0) {
                throw null;
            }
            exVar.f41841z = i9;
            exVar.f41817b |= 268435456;
            if (!biVar.G()) {
                esVar.x();
            }
            ex exVar8 = (ex) esVar.f15117b;
            exVar8.A = alVar.f14776k;
            exVar8.f41817b |= 536870912;
            boolean zI = qVarB.I();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar9 = (ex) esVar.f15117b;
            exVar9.f41817b |= 1;
            exVar9.f41819d = zI;
            boolean zK = qVarB.K();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar10 = (ex) esVar.f15117b;
            exVar10.f41817b |= 2;
            exVar10.f41820e = zK;
            int iU = qVarB.u();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar11 = (ex) esVar.f15117b;
            exVar11.f41817b |= 4;
            exVar11.f41821f = iU;
            int iF = qVarB.f();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar12 = (ex) esVar.f15117b;
            exVar12.f41817b |= 8;
            exVar12.f41822g = iF;
            int iW = qVarB.w();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar13 = (ex) esVar.f15117b;
            exVar13.f41817b |= 16;
            exVar13.f41823h = iW;
            int iH = qVarB.h();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar14 = (ex) esVar.f15117b;
            exVar14.f41817b |= 32;
            exVar14.f41824i = iH;
            int iO = qVarB.o();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar15 = (ex) esVar.f15117b;
            exVar15.f41817b |= 64;
            exVar15.f41825j = iO;
            int iL = qVarB.l();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar16 = (ex) esVar.f15117b;
            exVar16.f41817b |= 128;
            exVar16.f41826k = iL;
            int iS = qVarB.s();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar17 = (ex) esVar.f15117b;
            exVar17.f41817b |= 256;
            exVar17.f41827l = iS;
            int iQ = qVarB.q();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar18 = (ex) esVar.f15117b;
            exVar18.f41817b |= 512;
            exVar18.f41828m = iQ;
            int iR = qVarB.r();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar19 = (ex) esVar.f15117b;
            exVar19.f41817b |= 1024;
            exVar19.f41829n = iR;
            int iV = qVarB.v();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar20 = (ex) esVar.f15117b;
            exVar20.f41817b |= 2048;
            exVar20.f41830o = iV;
            int iM = qVarB.m();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar21 = (ex) esVar.f15117b;
            exVar21.f41817b |= 4096;
            exVar21.f41831p = iM;
            boolean zM = qVarB.M();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar22 = (ex) esVar.f15117b;
            exVar22.f41817b |= 8192;
            exVar22.f41832q = zM;
            boolean zN = qVarB.N();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar23 = (ex) esVar.f15117b;
            exVar23.f41817b |= 16384;
            exVar23.f41833r = zN;
            boolean zO = qVarB.O();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar24 = (ex) esVar.f15117b;
            exVar24.f41817b |= 32768;
            exVar24.f41834s = zO;
            int iN = qVarB.n();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar25 = (ex) esVar.f15117b;
            exVar25.f41817b |= 65536;
            exVar25.f41835t = iN;
            int iG = qVarB.g();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar26 = (ex) esVar.f15117b;
            exVar26.f41817b |= 131072;
            exVar26.f41836u = iG;
            boolean zP = qVarB.P();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar27 = (ex) esVar.f15117b;
            exVar27.f41817b |= 262144;
            exVar27.f41837v = zP;
            int iP = qVarB.p();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar28 = (ex) esVar.f15117b;
            exVar28.f41817b |= 524288;
            exVar28.f41838w = iP;
            int i19 = qVarB.i();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar29 = (ex) esVar.f15117b;
            exVar29.f41817b |= 1073741824;
            exVar29.B = i19;
            int iJ = qVarB.j();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar30 = (ex) esVar.f15117b;
            exVar30.f41817b |= Integer.MIN_VALUE;
            exVar30.C = iJ;
            int iT = qVarB.t();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar31 = (ex) esVar.f15117b;
            exVar31.f41818c |= 1;
            exVar31.D = iT;
            int iD = qVarB.d();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar32 = (ex) esVar.f15117b;
            exVar32.f41818c |= 4;
            exVar32.E = iD;
            int iC = qVarB.c();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar33 = (ex) esVar.f15117b;
            exVar33.f41818c |= 8;
            exVar33.F = iC;
            boolean zJ = qVarB.J();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar34 = (ex) esVar.f15117b;
            exVar34.f41818c |= 16;
            exVar34.G = zJ;
            boolean zL = qVarB.L();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            biVar2 = esVar.f15117b;
            ex exVar35 = (ex) biVar2;
            exVar35.f41818c |= 32;
            exVar35.H = zL;
            if (!biVar2.G()) {
                esVar.x();
            }
            ex exVar36 = (ex) esVar.f15117b;
            exVar36.f41818c |= 128;
            exVar36.I = false;
            float f7 = qVarB.A().f16479b;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar37 = (ex) esVar.f15117b;
            exVar37.f41818c |= 256;
            exVar37.J = f7;
            float f8 = qVarB.A().f16480c;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar38 = (ex) esVar.f15117b;
            exVar38.f41818c |= 512;
            exVar38.K = f8;
            float f9 = qVarB.A().f16481d;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar39 = (ex) esVar.f15117b;
            exVar39.f41818c |= 1024;
            exVar39.L = f9;
            float f10 = qVarB.A().f16482e;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar40 = (ex) esVar.f15117b;
            exVar40.f41818c |= 2048;
            exVar40.M = f10;
            boolean z8 = qVarB.A().f16485h;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar41 = (ex) esVar.f15117b;
            exVar41.f41818c |= 32768;
            exVar41.P = z8;
            int i20 = qVarB.A().f16483f;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar42 = (ex) esVar.f15117b;
            exVar42.f41818c |= 65536;
            exVar42.Q = i20;
            int i21 = qVarB.A().f16484g;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar43 = (ex) esVar.f15117b;
            exVar43.f41818c |= 131072;
            exVar43.R = i21;
            int i22 = qVarB.A().f16486i;
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar44 = (ex) esVar.f15117b;
            exVar44.f41818c |= 262144;
            exVar44.S = i22;
            int iK = qVarB.k();
            if (!esVar.f15117b.G()) {
                esVar.x();
            }
            ex exVar45 = (ex) esVar.f15117b;
            exVar45.f41818c |= 8192;
            exVar45.O = iK;
            if (alVar == al.TRANSIT) {
                iE = qVarB.e();
                if (iE > 0) {
                    if (!esVar.f15117b.G()) {
                        esVar.x();
                    }
                    ex exVar46 = (ex) esVar.f15117b;
                    exVar46.f41818c |= 4;
                    exVar46.E = iE;
                }
                biVar3 = esVar.f15117b;
                if (((ex) biVar3).f41820e || !kyVarS.f17478c) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (!biVar3.G()) {
                    esVar.x();
                }
                biVar4 = esVar.f15117b;
                ex exVar47 = (ex) biVar4;
                exVar47.f41817b |= 2;
                exVar47.f41820e = z7;
                if (!biVar4.G()) {
                    esVar.x();
                }
                ex exVar48 = (ex) esVar.f15117b;
                exVar48.f41817b |= 1;
                exVar48.f41819d = false;
            }
            qVarB.H();
            resources = this.f35539d.getResources();
            identifier = resources.getIdentifier("config_navBarInteractionMode", TypedValues.Custom.S_INT, "android");
            if (identifier != 0) {
                integer = resources.getInteger(identifier);
                if (integer == 0) {
                    i16 = eu.f41806b;
                    if (!esVar.f15117b.G()) {
                        esVar.x();
                    }
                    exVar5 = (ex) esVar.f15117b;
                    i17 = i16 - 1;
                    if (i16 != 0) {
                        throw null;
                    }
                    exVar5.N = i17;
                    exVar5.f41818c |= 4096;
                } else if (integer == 1) {
                    i14 = eu.f41807c;
                    if (!esVar.f15117b.G()) {
                        esVar.x();
                    }
                    exVar4 = (ex) esVar.f15117b;
                    i15 = i14 - 1;
                    if (i14 != 0) {
                        throw null;
                    }
                    exVar4.N = i15;
                    exVar4.f41818c |= 4096;
                } else if (integer == 2) {
                    i12 = eu.f41808d;
                    if (!esVar.f15117b.G()) {
                        esVar.x();
                    }
                    exVar3 = (ex) esVar.f15117b;
                    i13 = i12 - 1;
                    if (i12 != 0) {
                        throw null;
                    }
                    exVar3.N = i13;
                    exVar3.f41818c |= 4096;
                } else {
                    i10 = eu.f41805a;
                    if (!esVar.f15117b.G()) {
                        esVar.x();
                    }
                    exVar2 = (ex) esVar.f15117b;
                    i11 = i10 - 1;
                    if (i10 != 0) {
                        throw null;
                    }
                    exVar2.N = i11;
                    exVar2.f41818c |= 4096;
                }
            }
            pVar = new p(i7, (ex) esVar.v(), strI, str2, lValueOf);
            if (ap.i(ap.NAVIGATION_INTERNAL)) {
                e(pVar);
            } else {
                this.f35549n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sh.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ap.NAVIGATION_INTERNAL.f();
                        q qVar = this.f35523a;
                        p pVar2 = pVar;
                        if (pVar2.f35531a != qVar.f35538b) {
                            qVar.hashCode();
                        } else {
                            qVar.e(pVar2);
                        }
                    }
                });
            }
        }
        str = "";
        str2 = null;
        lValueOf = null;
        alVar = cVar.f34813b;
        i7 = this.f35538b + 1;
        this.f35538b = i7;
        hashCode();
        if (this.f35537a == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        ar.k(z6);
        com.google.android.libraries.navigation.internal.gk.d dVar3 = this.f35545j;
        strI = i(str);
        qVarB = dVar3.b();
        ky kyVarS2 = dVar3.S();
        esVar = (es) ex.f41816a.q();
        int iZ2 = qVarB.z();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar49 = (ex) esVar.f15117b;
        exVar49.f41817b |= 4194304;
        exVar49.f41840y = iZ2;
        int iX2 = qVarB.x();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar50 = (ex) esVar.f15117b;
        exVar50.f41817b |= 2097152;
        exVar50.f41839x = iX2;
        com.google.android.libraries.navigation.internal.rl.f fVar3 = com.google.android.libraries.navigation.internal.rl.f.FREE_NAV;
        iOrdinal = fVar.ordinal();
        if (iOrdinal != 0) {
            i8 = ew.f41813c;
        } else if (iOrdinal != 1) {
            i8 = ew.f41811a;
        } else {
            i8 = ew.f41812b;
        }
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        biVar = esVar.f15117b;
        exVar = (ex) biVar;
        i9 = i8 - 1;
        if (i8 != 0) {
            throw null;
        }
        exVar.f41841z = i9;
        exVar.f41817b |= 268435456;
        if (!biVar.G()) {
            esVar.x();
        }
        ex exVar51 = (ex) esVar.f15117b;
        exVar51.A = alVar.f14776k;
        exVar51.f41817b |= 536870912;
        boolean zI2 = qVarB.I();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar52 = (ex) esVar.f15117b;
        exVar52.f41817b |= 1;
        exVar52.f41819d = zI2;
        boolean zK2 = qVarB.K();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar110 = (ex) esVar.f15117b;
        exVar110.f41817b |= 2;
        exVar110.f41820e = zK2;
        int iU2 = qVarB.u();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar111 = (ex) esVar.f15117b;
        exVar111.f41817b |= 4;
        exVar111.f41821f = iU2;
        int iF2 = qVarB.f();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar112 = (ex) esVar.f15117b;
        exVar112.f41817b |= 8;
        exVar112.f41822g = iF2;
        int iW2 = qVarB.w();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar113 = (ex) esVar.f15117b;
        exVar113.f41817b |= 16;
        exVar113.f41823h = iW2;
        int iH2 = qVarB.h();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar114 = (ex) esVar.f15117b;
        exVar114.f41817b |= 32;
        exVar114.f41824i = iH2;
        int iO2 = qVarB.o();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar115 = (ex) esVar.f15117b;
        exVar115.f41817b |= 64;
        exVar115.f41825j = iO2;
        int iL2 = qVarB.l();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar116 = (ex) esVar.f15117b;
        exVar116.f41817b |= 128;
        exVar116.f41826k = iL2;
        int iS2 = qVarB.s();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar117 = (ex) esVar.f15117b;
        exVar117.f41817b |= 256;
        exVar117.f41827l = iS2;
        int iQ2 = qVarB.q();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar118 = (ex) esVar.f15117b;
        exVar118.f41817b |= 512;
        exVar118.f41828m = iQ2;
        int iR2 = qVarB.r();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar119 = (ex) esVar.f15117b;
        exVar119.f41817b |= 1024;
        exVar119.f41829n = iR2;
        int iV2 = qVarB.v();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar210 = (ex) esVar.f15117b;
        exVar210.f41817b |= 2048;
        exVar210.f41830o = iV2;
        int iM2 = qVarB.m();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar211 = (ex) esVar.f15117b;
        exVar211.f41817b |= 4096;
        exVar211.f41831p = iM2;
        boolean zM2 = qVarB.M();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar212 = (ex) esVar.f15117b;
        exVar212.f41817b |= 8192;
        exVar212.f41832q = zM2;
        boolean zN2 = qVarB.N();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar213 = (ex) esVar.f15117b;
        exVar213.f41817b |= 16384;
        exVar213.f41833r = zN2;
        boolean zO2 = qVarB.O();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar214 = (ex) esVar.f15117b;
        exVar214.f41817b |= 32768;
        exVar214.f41834s = zO2;
        int iN2 = qVarB.n();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar215 = (ex) esVar.f15117b;
        exVar215.f41817b |= 65536;
        exVar215.f41835t = iN2;
        int iG2 = qVarB.g();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar216 = (ex) esVar.f15117b;
        exVar216.f41817b |= 131072;
        exVar216.f41836u = iG2;
        boolean zP2 = qVarB.P();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar217 = (ex) esVar.f15117b;
        exVar217.f41817b |= 262144;
        exVar217.f41837v = zP2;
        int iP2 = qVarB.p();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar218 = (ex) esVar.f15117b;
        exVar218.f41817b |= 524288;
        exVar218.f41838w = iP2;
        int i110 = qVarB.i();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar219 = (ex) esVar.f15117b;
        exVar219.f41817b |= 1073741824;
        exVar219.B = i110;
        int iJ2 = qVarB.j();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar310 = (ex) esVar.f15117b;
        exVar310.f41817b |= Integer.MIN_VALUE;
        exVar310.C = iJ2;
        int iT2 = qVarB.t();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar311 = (ex) esVar.f15117b;
        exVar311.f41818c |= 1;
        exVar311.D = iT2;
        int iD2 = qVarB.d();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar312 = (ex) esVar.f15117b;
        exVar312.f41818c |= 4;
        exVar312.E = iD2;
        int iC2 = qVarB.c();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar313 = (ex) esVar.f15117b;
        exVar313.f41818c |= 8;
        exVar313.F = iC2;
        boolean zJ2 = qVarB.J();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar314 = (ex) esVar.f15117b;
        exVar314.f41818c |= 16;
        exVar314.G = zJ2;
        boolean zL2 = qVarB.L();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        biVar2 = esVar.f15117b;
        ex exVar315 = (ex) biVar2;
        exVar315.f41818c |= 32;
        exVar315.H = zL2;
        if (!biVar2.G()) {
            esVar.x();
        }
        ex exVar316 = (ex) esVar.f15117b;
        exVar316.f41818c |= 128;
        exVar316.I = false;
        float f11 = qVarB.A().f16479b;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar317 = (ex) esVar.f15117b;
        exVar317.f41818c |= 256;
        exVar317.J = f11;
        float f12 = qVarB.A().f16480c;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar318 = (ex) esVar.f15117b;
        exVar318.f41818c |= 512;
        exVar318.K = f12;
        float f13 = qVarB.A().f16481d;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar319 = (ex) esVar.f15117b;
        exVar319.f41818c |= 1024;
        exVar319.L = f13;
        float f14 = qVarB.A().f16482e;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar410 = (ex) esVar.f15117b;
        exVar410.f41818c |= 2048;
        exVar410.M = f14;
        boolean z9 = qVarB.A().f16485h;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar411 = (ex) esVar.f15117b;
        exVar411.f41818c |= 32768;
        exVar411.P = z9;
        int i23 = qVarB.A().f16483f;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar412 = (ex) esVar.f15117b;
        exVar412.f41818c |= 65536;
        exVar412.Q = i23;
        int i24 = qVarB.A().f16484g;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar413 = (ex) esVar.f15117b;
        exVar413.f41818c |= 131072;
        exVar413.R = i24;
        int i25 = qVarB.A().f16486i;
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar414 = (ex) esVar.f15117b;
        exVar414.f41818c |= 262144;
        exVar414.S = i25;
        int iK2 = qVarB.k();
        if (!esVar.f15117b.G()) {
            esVar.x();
        }
        ex exVar415 = (ex) esVar.f15117b;
        exVar415.f41818c |= 8192;
        exVar415.O = iK2;
        if (alVar == al.TRANSIT) {
            iE = qVarB.e();
            if (iE > 0) {
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                ex exVar416 = (ex) esVar.f15117b;
                exVar416.f41818c |= 4;
                exVar416.E = iE;
            }
            biVar3 = esVar.f15117b;
            if (((ex) biVar3).f41820e) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (!biVar3.G()) {
                esVar.x();
            }
            biVar4 = esVar.f15117b;
            ex exVar417 = (ex) biVar4;
            exVar417.f41817b |= 2;
            exVar417.f41820e = z7;
            if (!biVar4.G()) {
                esVar.x();
            }
            ex exVar418 = (ex) esVar.f15117b;
            exVar418.f41817b |= 1;
            exVar418.f41819d = false;
        }
        qVarB.H();
        resources = this.f35539d.getResources();
        identifier = resources.getIdentifier("config_navBarInteractionMode", TypedValues.Custom.S_INT, "android");
        if (identifier != 0) {
            integer = resources.getInteger(identifier);
            if (integer == 0) {
                i16 = eu.f41806b;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                exVar5 = (ex) esVar.f15117b;
                i17 = i16 - 1;
                if (i16 != 0) {
                    throw null;
                }
                exVar5.N = i17;
                exVar5.f41818c |= 4096;
            } else if (integer == 1) {
                i14 = eu.f41807c;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                exVar4 = (ex) esVar.f15117b;
                i15 = i14 - 1;
                if (i14 != 0) {
                    throw null;
                }
                exVar4.N = i15;
                exVar4.f41818c |= 4096;
            } else if (integer == 2) {
                i12 = eu.f41808d;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                exVar3 = (ex) esVar.f15117b;
                i13 = i12 - 1;
                if (i12 != 0) {
                    throw null;
                }
                exVar3.N = i13;
                exVar3.f41818c |= 4096;
            } else {
                i10 = eu.f41805a;
                if (!esVar.f15117b.G()) {
                    esVar.x();
                }
                exVar2 = (ex) esVar.f15117b;
                i11 = i10 - 1;
                if (i10 != 0) {
                    throw null;
                }
                exVar2.N = i11;
                exVar2.f41818c |= 4096;
            }
        }
        pVar = new p(i7, (ex) esVar.v(), strI, str2, lValueOf);
        if (ap.i(ap.NAVIGATION_INTERNAL)) {
            e(pVar);
        } else {
            this.f35549n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sh.k
                @Override // java.lang.Runnable
                public final void run() {
                    ap.NAVIGATION_INTERNAL.f();
                    q qVar = this.f35523a;
                    p pVar2 = pVar;
                    if (pVar2.f35531a != qVar.f35538b) {
                        qVar.hashCode();
                    } else {
                        qVar.e(pVar2);
                    }
                }
            });
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        ap.NAVIGATION_INTERNAL.f();
        c(z6);
    }

    public final void c(boolean z6) {
        ap apVar = ap.NAVIGATION_INTERNAL;
        apVar.f();
        this.f35538b++;
        hashCode();
        apVar.f();
        if (this.f35557v != null) {
            com.google.android.libraries.navigation.internal.nh.m mVarA = this.B.a();
            o oVar = this.f35557v;
            ar.q(oVar);
            mVarA.h(oVar);
            this.f35557v = null;
        }
        if (this.f35558w != null) {
            com.google.android.libraries.navigation.internal.nh.a aVarA = this.C.a();
            n nVar = this.f35558w;
            ar.q(nVar);
            aVarA.c(nVar);
            this.f35558w = null;
        }
        h(z6);
        d();
    }

    public final void d() {
        ap.NAVIGATION_INTERNAL.f();
        this.f35537a = null;
    }

    public final void e(p pVar) {
        ap apVar = ap.NAVIGATION_INTERNAL;
        apVar.f();
        f(pVar);
        g(pVar);
        apVar.f();
        this.f35557v = new o(this, pVar);
        com.google.android.libraries.navigation.internal.nh.m mVarA = this.B.a();
        o oVar = this.f35557v;
        ar.q(oVar);
        mVarA.g(oVar, this.f35549n);
        this.f35558w = new n(this, this.C.c());
        com.google.android.libraries.navigation.internal.nh.a aVarA = this.C.a();
        n nVar = this.f35558w;
        ar.q(nVar);
        aVarA.b(nVar, this.f35549n);
    }

    public final void f(p pVar) {
        ap.NAVIGATION_INTERNAL.f();
        int iA = ew.a(pVar.f35532b.f41841z);
        if (iA == 0) {
            iA = ew.f41811a;
        }
        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) this.f35551p.a(com.google.android.libraries.navigation.internal.kd.ah.f27357b);
        al alVarB = al.b(pVar.f35532b.A);
        if (alVarB == null) {
            alVarB = al.DRIVE;
        }
        jVar.b(alVarB.f14776k);
        ((com.google.android.libraries.navigation.internal.kb.i) this.f35551p.a(com.google.android.libraries.navigation.internal.kd.ah.f27359d)).a();
        ((com.google.android.libraries.navigation.internal.kb.i) this.f35551p.a(iA == ew.f41812b ? com.google.android.libraries.navigation.internal.kd.ah.f27360e : com.google.android.libraries.navigation.internal.kd.ah.f27361f)).a();
        hashCode();
        ar.k(this.f35537a == null);
        Context context = this.f35539d;
        com.google.android.libraries.navigation.internal.gc.l lVar = this.f35540e;
        com.google.android.libraries.navigation.internal.rp.k kVar = this.f35541f;
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f35542g;
        com.google.android.libraries.navigation.internal.hc.ab abVar = this.f35552q;
        com.google.android.libraries.navigation.internal.rc.n nVar = this.f35548m;
        com.google.android.libraries.navigation.internal.rn.a aVar = this.f35560y;
        bl blVar = this.f35549n;
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f35544i;
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f35543h;
        bl blVar2 = this.f35550o;
        com.google.android.libraries.navigation.internal.kc.b bVar2 = this.f35551p;
        com.google.android.libraries.navigation.internal.dq.c cVar = this.f35546k;
        cVar.c();
        cVar.a();
        com.google.android.libraries.navigation.internal.dd.a aVar2 = this.f35553r;
        com.google.android.libraries.navigation.internal.au.k kVar2 = this.f35554s;
        com.google.android.libraries.navigation.internal.ay.c cVar2 = this.f35561z;
        com.google.android.libraries.navigation.internal.gk.d dVar2 = this.f35545j;
        com.google.android.libraries.navigation.internal.gk.q qVarB = dVar2.b();
        dVar2.v();
        boolean zX = this.f35542g.x(com.google.android.libraries.navigation.internal.hi.y.R, false);
        this.f35537a = new com.google.android.libraries.navigation.internal.sm.p(context, lVar, kVar, dVar, abVar, nVar, aVar, blVar, eVar, bVar, blVar2, bVar2, aVar2, kVar2, cVar2, qVarB, com.google.android.libraries.navigation.internal.sm.aa.d(pVar.f35532b, com.google.android.libraries.navigation.internal.hp.b.c(com.google.android.libraries.navigation.internal.ib.a.b(this.f35539d)), com.google.android.libraries.navigation.internal.hp.b.b(), this.f35547l, pVar.f35533c, true, pVar.f35534d, pVar.f35535e, this.f35543h.g().toEpochMilli(), this.f35543h.c(), zX, com.google.android.libraries.navigation.internal.gc.n.b(this.f35539d)), this.f35545j, this.f35555t, this.f35556u, this.A);
    }

    public final void g(p pVar) {
        ap.NAVIGATION_INTERNAL.f();
        ax.m(this.B.b(), new m(this, pVar), this.f35549n);
    }

    public final void h(boolean z6) {
        ap.NAVIGATION_INTERNAL.f();
        com.google.android.libraries.navigation.internal.sm.p pVar = this.f35537a;
        if (pVar == null) {
            return;
        }
        if (pVar.h()) {
            this.f35537a.f(z6, new Runnable() { // from class: com.google.android.libraries.navigation.internal.sh.l
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
        this.f35537a.f35786c.b();
    }
}
