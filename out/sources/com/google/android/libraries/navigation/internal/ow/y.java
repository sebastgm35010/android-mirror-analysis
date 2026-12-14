package com.google.android.libraries.navigation.internal.ow;

import android.graphics.Bitmap;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class y extends b implements com.google.android.libraries.navigation.internal.ox.d, com.google.android.libraries.navigation.internal.nu.g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f30916m;
    private int A;
    private boolean B;
    private final com.google.android.libraries.navigation.internal.kc.b C;
    private final List D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.libraries.geo.mapcore.renderer.ax f30917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.oj.t f30918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final he f30919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.pz.o f30920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final w f30921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final az f30922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final com.google.android.libraries.geo.mapcore.api.model.z f30923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f30924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.an f30925k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final gn f30926l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f30927n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pz.u f30928o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ai f30929p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.renderer.eu f30930q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ad f30931r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ace.ao f30932s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ps.bn f30933t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f30934u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.a f30935v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f30936w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f30937x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f30938y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f30939z;

    public y(com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.geo.mapcore.api.model.k kVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.navigation.internal.ps.by byVar, com.google.android.libraries.navigation.internal.nu.an anVar, he heVar, x xVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.oj.t tVar, gn gnVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.nu.a aVar) throws Throwable {
        com.google.android.libraries.geo.mapcore.api.model.z zVar;
        com.google.android.libraries.navigation.internal.ps.g gVar;
        int[] iArr;
        w wVar;
        com.google.android.libraries.navigation.internal.ps.g gVar2;
        float[] fArr;
        int i7;
        float fA;
        float f7;
        int i8;
        super(gnVar);
        this.f30929p = new com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ai();
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
        this.f30923i = zVar2;
        this.f30934u = 1.0f;
        this.f30936w = true;
        this.f30924j = true;
        com.google.android.libraries.navigation.internal.ya.br brVarA = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.p
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            }
        });
        this.f30937x = brVarA;
        this.f30939z = false;
        this.A = -1;
        this.B = false;
        this.D = new ArrayList();
        this.f30935v = aVar;
        this.f30932s = aoVar;
        this.f30917c = axVar;
        this.C = axVar.f4563s;
        this.f30926l = gnVar;
        this.f30918d = tVar;
        this.f30919e = heVar;
        this.f30925k = anVar;
        this.f30930q = new com.google.android.libraries.geo.mapcore.renderer.eu();
        this.f30938y = com.google.android.libraries.navigation.internal.ya.bw.a(new s(brVarA));
        int i9 = f30916m;
        this.f30927n = i9;
        f30916m = i9 + 2;
        try {
            com.google.android.libraries.navigation.internal.ps.g gVarD = com.google.android.libraries.navigation.internal.ps.g.d(aoVar, kVar, hVar, byVar, true);
            w wVarB = xVar.b(this, gVarD);
            this.f30921g = wVarB;
            wVarB.f30914a = gVarD.f32685l;
            com.google.android.libraries.geo.mapcore.api.model.be beVar = gVarD.f32680g;
            com.google.android.libraries.navigation.internal.ya.ar.k(beVar.f3703c.length > 0 || beVar.f3702b.length > 0);
            com.google.android.libraries.navigation.internal.ps.bn bnVar = gVarD.f32681h;
            this.f30933t = bnVar;
            com.google.android.libraries.navigation.internal.ps.bn bnVarC = c(anVar, heVar, bnVar);
            F(bnVarC);
            if (!aoVar.f11489e || bnVarC == null) {
                this.f30922h = null;
            } else {
                this.f30922h = e(this, xVar, hVar, kVar, gVarD, aoVar, anVar);
            }
            int[] iArr2 = gVarD.f32680g.f3702b;
            int length = iArr2.length;
            if (length == 0 || (length & 1) != 0) {
                zVar = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0, 0);
            } else {
                com.google.android.libraries.navigation.internal.nw.i iVarB = com.google.android.libraries.navigation.internal.nw.j.b(iArr2);
                zVar = new com.google.android.libraries.geo.mapcore.api.model.z(iVarB.f29672a, iVarB.f29674c, 0);
            }
            zVar2.U(zVar);
            boolean z6 = gVarD.f32685l;
            com.google.android.libraries.geo.mapcore.api.model.be beVar2 = gVarD.f32680g;
            int iD = beVar2.d();
            int[] iArr3 = beVar2.f3705e;
            if (iD == 0 || (iArr3 != null && iArr3.length < 2)) {
                gVar = gVarD;
            } else {
                int[] iArr4 = beVar2.f3702b;
                int length2 = iArr4.length;
                if (length2 > 0) {
                    float[] fArr2 = beVar2.f3704d;
                    if (fArr2 != null && fArr2.length >= length2) {
                        iArr = iArr3;
                        fArr = fArr2;
                        wVar = wVarB;
                        gVar2 = gVarD;
                    } else if ((length2 & 1) != 0) {
                        fArr2 = new float[0];
                        iArr = iArr3;
                        fArr = fArr2;
                        wVar = wVarB;
                        gVar2 = gVarD;
                    } else {
                        com.google.android.libraries.navigation.internal.nw.i iVarB2 = com.google.android.libraries.navigation.internal.nw.j.b(iArr4);
                        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = new com.google.android.libraries.geo.mapcore.api.model.z(iVarB2.f29672a, iVarB2.f29674c, 0);
                        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = new com.google.android.libraries.geo.mapcore.api.model.z(iVarB2.f29673b, iVarB2.f29675d, 0);
                        w wVar2 = wVarB;
                        double dA = 1.0d / com.google.android.libraries.navigation.internal.nw.j.a(zVar4.d(), zVar3.d());
                        double dB = zVar4.b() - zVar3.b();
                        float[] fArr3 = new float[length2];
                        com.google.android.libraries.geo.mapcore.api.model.z zVar5 = new com.google.android.libraries.geo.mapcore.api.model.z();
                        int i10 = 0;
                        while (i10 < (iArr4.length >> 1)) {
                            int i11 = i10 + i10;
                            int i12 = i11 + 1;
                            zVar5.J(iArr4[i11], iArr4[i12]);
                            fArr3[i11] = (float) (com.google.android.libraries.navigation.internal.nw.j.a(zVar5.d(), zVar3.d()) * dA);
                            fArr3[i12] = (float) (1.0d - ((zVar5.b() - zVar3.b()) * (1.0d / dB)));
                            i10++;
                            wVar2 = wVar2;
                            iArr3 = iArr3;
                            iArr4 = iArr4;
                            gVarD = gVarD;
                        }
                        iArr = iArr3;
                        gVar2 = gVarD;
                        wVar = wVar2;
                        fArr = fArr3;
                    }
                } else {
                    iArr = iArr3;
                    wVar = wVarB;
                    gVar2 = gVarD;
                    fArr = beVar2.f3704d;
                    if (fArr == null) {
                        float[] fArr4 = beVar2.f3703c;
                        int length3 = fArr4.length;
                        if (length3 == 0 || (length3 & 1) != 0) {
                            fArr = new float[0];
                        } else {
                            float[] fArr5 = new float[length3];
                            int i13 = length3 >> 1;
                            float[] fArr6 = new float[i13];
                            float[] fArr7 = new float[i13];
                            int i14 = 0;
                            int i15 = 0;
                            while (i14 < fArr4.length) {
                                fArr6[i15] = fArr4[i14];
                                fArr7[i15] = fArr4[i14 + 1];
                                i14 += 2;
                                i15++;
                            }
                            float fB = com.google.android.libraries.navigation.internal.za.b.b(fArr6);
                            float fA2 = com.google.android.libraries.navigation.internal.za.b.a(fArr6);
                            float fB2 = com.google.android.libraries.navigation.internal.za.b.b(fArr7);
                            float f8 = 1.0f / (fA2 - fB);
                            float fA3 = 1.0f / (com.google.android.libraries.navigation.internal.za.b.a(fArr7) - fB2);
                            for (int i16 = 0; i16 < (fArr4.length >> 1); i16++) {
                                int i17 = i16 + i16;
                                fArr5[i17] = (fArr6[i16] - fB) * f8;
                                fArr5[i17 + 1] = 1.0f - ((fArr7[i16] - fB2) * fA3);
                            }
                            fArr = fArr5;
                        }
                    }
                }
                int[] iArr5 = beVar2.f3702b;
                float[] fArr8 = beVar2.f3703c;
                int i18 = iD * 3;
                int length4 = iArr5.length;
                int i19 = zVar2.f3783a;
                int i20 = zVar2.f3784b;
                com.google.android.libraries.navigation.internal.hp.k kVar2 = new com.google.android.libraries.navigation.internal.hp.k(16);
                for (int i21 = 0; i21 < i18; i21++) {
                    int i22 = iArr == null ? i21 : iArr[i21];
                    boolean z7 = !z6;
                    int i23 = i22 + i22;
                    if (length4 > 0) {
                        if (z7) {
                            i8 = iArr5[i23] - i19;
                            int i24 = com.google.android.libraries.geo.mapcore.internal.vector.gl.m.f4395a;
                            while (i8 > 536870912) {
                                i8 -= 1073741824;
                            }
                            while (i8 < -536870912) {
                                i8 += 1073741824;
                            }
                        } else {
                            i8 = iArr5[i23] - i19;
                        }
                        fA = i8;
                        i7 = i23 + 1;
                        f7 = iArr5[i7] - i20;
                    } else {
                        i7 = i23 + 1;
                        fA = com.google.android.libraries.geo.mapcore.internal.vector.gl.m.a(fArr8[i23]);
                        f7 = fArr8[i7];
                    }
                    float f9 = fArr[i23];
                    float f10 = fArr[i7];
                    kVar2.a(Float.floatToIntBits(fA));
                    kVar2.a(Float.floatToIntBits(f7));
                    kVar2.a(Float.floatToIntBits(f9));
                    kVar2.a(Float.floatToIntBits(f10));
                }
                com.google.android.libraries.geo.mapcore.renderer.fb fbVar = new com.google.android.libraries.geo.mapcore.renderer.fb("client_area", kVar2.d(), i18, 81, 4, 16, (com.google.android.libraries.geo.mapcore.renderer.bm) null);
                fbVar.e(false);
                wVar.v(fbVar);
                gVar = gVar2;
            }
            int i25 = gVar.f32538r;
            com.google.android.libraries.navigation.internal.ps.ba baVar = gVar.f32537q;
            com.google.android.libraries.navigation.internal.ps.az azVar = new com.google.android.libraries.navigation.internal.ps.az();
            azVar.f32483a = baVar.f32494c;
            azVar.f32484b = baVar.f32495d;
            azVar.f32485c = baVar.f32496e;
            if (anVar != null) {
                azVar.f32484b = anVar.a();
                com.google.android.libraries.navigation.internal.ace.eq eqVarE = anVar.e();
                if (eqVarE != null) {
                    azVar.f32485c = eqVarE.f11938c;
                }
            }
            com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ad adVar = new com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ad(azVar.e(), i25, null);
            this.f30931r = adVar;
            this.f30929p.f(adVar);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(gVar);
            com.google.android.libraries.navigation.internal.pz.o oVar = new com.google.android.libraries.navigation.internal.pz.o(arrayList);
            this.f30920f = oVar;
            this.f30928o = new com.google.android.libraries.navigation.internal.pz.u(oVar);
            this.f30921g.B(false);
            this.f30921g.f4530n = com.google.android.libraries.navigation.internal.pz.u.f33163a;
            this.f30930q.g(1.0f, 1.0f, 1.0f, 1.0f);
            w wVar3 = this.f30921g;
            wVar3.f4536t = 519;
            E((int) wVar3.D().f4512b);
            A();
        } catch (IOException unused) {
            this.f30921g = xVar.b(this, null);
            this.f30922h = null;
            this.f30933t = com.google.android.libraries.navigation.internal.ps.bn.f32553a;
            this.f30931r = null;
            this.f30920f = null;
            this.f30928o = com.google.android.libraries.navigation.internal.pz.u.f33163a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List C(com.google.android.libraries.navigation.internal.ace.gi giVar, com.google.android.libraries.geo.mapcore.api.model.k kVar) {
        int i7;
        com.google.android.libraries.navigation.internal.adh.x xVar = giVar.f12138c;
        com.google.android.libraries.navigation.internal.adh.bq bqVar = giVar.f12139d;
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        com.google.android.libraries.navigation.internal.yc.em emVar2 = new com.google.android.libraries.navigation.internal.yc.em();
        emVar2.j(bqVar);
        int iB = kVar.b(xVar);
        if (bqVar.isEmpty() || ((Integer) bqVar.get(bqVar.size() - 1)).intValue() != iB) {
            emVar2.h(Integer.valueOf(iB));
        }
        com.google.android.libraries.navigation.internal.adh.bq bqVar2 = giVar.f12144i;
        com.google.android.libraries.navigation.internal.yc.er erVarG = emVar2.g();
        ArrayList arrayList = new ArrayList(((lr) erVarG).f40144c);
        nk it = erVarG.iterator();
        while (it.hasNext()) {
            arrayList.add(new ArrayList());
        }
        int i8 = 0;
        if (!bqVar2.isEmpty()) {
            int iIntValue = ((Integer) bqVar2.get(0)).intValue();
            int iIntValue2 = ((Integer) erVarG.get(0)).intValue();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (iIntValue < iIntValue2) {
                    ((List) arrayList.get(i9)).add(Integer.valueOf(iIntValue - i10));
                    i11++;
                    if (i11 == bqVar2.size()) {
                        break;
                    }
                    iIntValue = ((Integer) bqVar2.get(i11)).intValue();
                } else {
                    i9++;
                    if (i9 == ((lr) erVarG).f40144c) {
                        break;
                    }
                    i10 = iIntValue2;
                    iIntValue2 = ((Integer) erVarG.get(i9)).intValue();
                }
            }
        }
        int iA = kVar.a();
        com.google.android.libraries.navigation.internal.yc.er erVarG2 = emVar2.g();
        int i12 = ((lr) erVarG2).f40144c;
        int i13 = 0;
        int iIntValue3 = 0;
        int i14 = 0;
        while (i13 < i12) {
            Integer num = (Integer) erVarG2.get(i13);
            int i15 = iIntValue3 * iA;
            com.google.android.libraries.navigation.internal.adh.x xVarJ = xVar.j(i15, (iIntValue3 + 1) * iA);
            com.google.android.libraries.navigation.internal.adh.x xVarJ2 = xVar.j(i15, num.intValue() * iA);
            if (!xVarJ2.w(xVarJ2.d() - iA).equals(xVarJ)) {
                if (Integer.MAX_VALUE - xVarJ2.d() < xVarJ.d()) {
                    throw new IllegalArgumentException("ByteString would be too long: " + xVarJ2.d() + "+" + xVarJ.d());
                }
                xVarJ2 = com.google.android.libraries.navigation.internal.adh.dq.g(xVarJ2, xVarJ);
            }
            List list = (List) arrayList.get(i14);
            ArrayList arrayList2 = new ArrayList(1);
            int iA2 = kVar.a();
            if (list.isEmpty()) {
                arrayList2.add(xVarJ2);
                i7 = iA;
            } else {
                Iterator it2 = list.iterator();
                int i16 = i8;
                while (it2.hasNext()) {
                    int iIntValue4 = ((Integer) it2.next()).intValue();
                    if (i16 < iIntValue4) {
                        arrayList2.add(xVarJ2.j(i16 * iA2, (iIntValue4 + 1) * iA2));
                    }
                    i16 = iIntValue4 + 1;
                    iA = iA;
                }
                i7 = iA;
                int iB2 = kVar.b(xVarJ2);
                if (i16 < iB2 - 1) {
                    arrayList2.add(xVarJ2.j(i16 * iA2, iB2 * iA2));
                }
            }
            emVar.j(arrayList2);
            iIntValue3 = num.intValue();
            i13++;
            i14++;
            iA = i7;
            i8 = 0;
        }
        return emVar.g();
    }

    protected static void D(com.google.android.libraries.navigation.internal.ace.ff ffVar, int i7, com.google.android.libraries.navigation.internal.adh.x xVar, com.google.android.libraries.navigation.internal.nu.an anVar, int i8, int i9, int i10) {
        com.google.android.libraries.navigation.internal.ace.fb fbVar = (com.google.android.libraries.navigation.internal.ace.fb) com.google.android.libraries.navigation.internal.ace.fe.f12014a.q();
        int i11 = com.google.android.libraries.navigation.internal.ace.fd.f12008a;
        if (!fbVar.f15117b.G()) {
            fbVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = fbVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.fe feVar = (com.google.android.libraries.navigation.internal.ace.fe) biVar;
        int i12 = i11 - 1;
        if (i11 == 0) {
            throw null;
        }
        feVar.f12021g = i12;
        feVar.f12016b |= 4;
        if (!biVar.G()) {
            fbVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = fbVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.fe feVar2 = (com.google.android.libraries.navigation.internal.ace.fe) biVar2;
        int i13 = i11 - 1;
        if (i11 == 0) {
            throw null;
        }
        feVar2.f12022h = i13;
        feVar2.f12016b |= 8;
        if (!biVar2.G()) {
            fbVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = fbVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.fe feVar3 = (com.google.android.libraries.navigation.internal.ace.fe) biVar3;
        feVar3.f12016b |= 2;
        feVar3.f12018d = i7;
        if (!biVar3.G()) {
            fbVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.fe feVar4 = (com.google.android.libraries.navigation.internal.ace.fe) fbVar.f15117b;
        xVar.getClass();
        feVar4.f12016b |= 1;
        feVar4.f12017c = xVar;
        if (!fbVar.f15117b.G()) {
            fbVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar4 = fbVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.fe feVar5 = (com.google.android.libraries.navigation.internal.ace.fe) biVar4;
        feVar5.f12016b |= 1024;
        feVar5.f12029o = i8;
        if (!biVar4.G()) {
            fbVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar5 = fbVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.fe feVar6 = (com.google.android.libraries.navigation.internal.ace.fe) biVar5;
        feVar6.f12016b |= 2048;
        feVar6.f12030p = i9;
        if (!biVar5.G()) {
            fbVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.fe feVar7 = (com.google.android.libraries.navigation.internal.ace.fe) fbVar.f15117b;
        int i14 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        feVar7.f12023i = i14;
        feVar7.f12016b |= 16;
        com.google.android.libraries.navigation.internal.ace.eq eqVarE = anVar.e();
        if (eqVarE != null) {
            fbVar.E(com.google.android.libraries.navigation.internal.ace.er.f11944f, eqVarE);
        } else if (anVar.a() != -1) {
            int iA = anVar.a();
            if (!fbVar.f15117b.G()) {
                fbVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.fe feVar8 = (com.google.android.libraries.navigation.internal.ace.fe) fbVar.f15117b;
            feVar8.f12016b |= 256;
            feVar8.f12027m = iA;
        }
        ffVar.d(fbVar);
    }

    private final void E(int i7) {
        com.google.android.libraries.geo.mapcore.renderer.ax axVar;
        com.google.android.libraries.navigation.internal.ace.ao aoVar = this.f30932s;
        long j7 = aoVar.f11495k;
        long j8 = aoVar.f11496l;
        long j9 = i7;
        this.f30921g.t(new com.google.android.libraries.geo.mapcore.renderer.af(j9, j7, j8, this.f30927n));
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.pz.j) it.next()).t(new com.google.android.libraries.geo.mapcore.renderer.af(j9, j7, j8, this.f30927n + 1));
            j8 = j8;
        }
        if (!this.f30939z || (axVar = this.f30917c) == null) {
            return;
        }
        axVar.h(this.f30921g);
    }

    private static boolean F(com.google.android.libraries.navigation.internal.ps.bn bnVar) {
        if (bnVar != null) {
            int i7 = 0;
            while (true) {
                com.google.android.libraries.navigation.internal.ps.ai[] aiVarArr = bnVar.f32559c;
                if (i7 >= aiVarArr.length) {
                    break;
                }
                if (!aiVarArr[i7].M.c()) {
                    return true;
                }
                i7++;
            }
        }
        return false;
    }

    private static com.google.android.libraries.navigation.internal.ps.bn c(com.google.android.libraries.navigation.internal.nu.an anVar, he heVar, com.google.android.libraries.navigation.internal.ps.bn bnVar) {
        if (anVar instanceof dr) {
            return ((dr) anVar).g();
        }
        return anVar instanceof bb ? heVar.f30864g.l(((bb) anVar).f30391a) : bnVar;
    }

    private final void d(boolean z6) {
        com.google.android.libraries.geo.mapcore.renderer.ax axVar;
        synchronized (this) {
            try {
                if (this.f30384b) {
                    return;
                }
                if (z6 && !this.f30939z) {
                    this.f30939z = true;
                    w wVar = this.f30921g;
                    if (wVar != null && (axVar = this.f30917c) != null) {
                        axVar.d(wVar, this);
                        this.f30917c.h(this.f30921g);
                    }
                }
                az azVar = this.f30922h;
                if (azVar != null) {
                    if (z6) {
                        azVar.j();
                    } else {
                        azVar.aq();
                    }
                }
                synchronized (this) {
                    this.B = z6;
                }
                this.f30926l.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void A() {
        this.f30383a = false;
        final com.google.android.libraries.navigation.internal.io.d dVar = new com.google.android.libraries.navigation.internal.io.d((this.f30922h != null ? 1 : 0) + 1, new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f30909a.u();
            }
        });
        this.f30925k.f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.r
            @Override // java.lang.Runnable
            public final void run() {
                dVar.a();
            }
        });
        az azVar = this.f30922h;
        if (azVar != null) {
            azVar.n(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.r
                @Override // java.lang.Runnable
                public final void run() {
                    dVar.a();
                }
            });
        }
    }

    public synchronized void B() {
        com.google.android.libraries.geo.mapcore.renderer.ev evVarV;
        try {
            com.google.android.libraries.geo.mapcore.renderer.dx dxVar = com.google.android.libraries.geo.mapcore.renderer.dx.INVALID;
            if (this.f30383a) {
                int iMax = (int) Math.max(0.0f, this.f30918d.u().f30062k);
                if (this.f30936w) {
                    this.f30936w = false;
                    float f7 = this.f30934u;
                    this.f30930q.g(f7, f7, f7, f7);
                    az azVar = this.f30922h;
                    if (azVar != null) {
                        azVar.f30374r = f7;
                        azVar.d();
                    }
                }
                com.google.android.libraries.navigation.internal.ps.bn bnVarC = c(this.f30925k, this.f30919e, this.f30933t);
                int iA = bnVarC.a(0);
                for (int i7 = 1; i7 < bnVarC.b(); i7++) {
                    if (bnVarC.a(i7) < iMax) {
                        iA = iMax;
                    }
                }
                if (iA > iMax) {
                    iA = -1;
                }
                if (this.f30924j || this.A != iA) {
                    this.f30924j = false;
                    this.A = iA;
                    com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("updateStyle");
                    try {
                        com.google.android.libraries.navigation.internal.ps.ai aiVarF = iA == -1 ? com.google.android.libraries.navigation.internal.ps.ai.f32375c : bnVarC.f(iA);
                        com.google.android.libraries.geo.mapcore.renderer.af afVarD = this.f30921g.D();
                        int i8 = aiVarF.H;
                        if (afVarD.f4512b != i8) {
                            E(i8);
                        }
                        com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ad adVar = this.f30931r;
                        if (adVar != null) {
                            com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ai aiVar = this.f30929p;
                            if (aiVar.f4072c.f4066a.containsKey(adVar)) {
                                byte bA = aiVar.f4072c.a(adVar);
                                int i9 = aiVarF.f32382j;
                                com.google.android.libraries.navigation.internal.ps.bm[] bmVarArr = aiVarF.f32386n;
                                com.google.android.libraries.navigation.internal.pp.b bVar = (com.google.android.libraries.navigation.internal.pp.b) aiVar.f4076g.get(bA);
                                if (i9 <= 0 || aiVarF.f32376d) {
                                    i9 = 0;
                                }
                                bVar.b(i9, (bmVarArr.length <= 0 || aiVarF.f32377e) ? 0 : bmVarArr[0].f32541b);
                            }
                        }
                        w wVar = this.f30921g;
                        com.google.android.libraries.geo.mapcore.renderer.ec ecVar = wVar.f4529m;
                        com.google.android.libraries.geo.mapcore.renderer.eu euVar = this.f30930q;
                        if (ecVar != euVar) {
                            wVar.u(euVar);
                            this.f30921g.s(1, 771);
                        }
                        if (F(bnVarC)) {
                            evVarV = this.f30919e.v(aiVarF.M);
                            if (evVarV == null) {
                                ((com.google.android.libraries.navigation.internal.kb.i) this.C.a(com.google.android.libraries.navigation.internal.kd.q.ao)).a();
                            }
                        } else {
                            int i10 = aiVarF.f32382j;
                            if (aiVarF.f32376d) {
                                ((Bitmap) this.f30937x.a()).eraseColor(0);
                            } else {
                                ((Bitmap) this.f30937x.a()).setPixel(0, 0, i10);
                            }
                            evVarV = (com.google.android.libraries.geo.mapcore.renderer.ev) this.f30938y.a();
                        }
                        if (evVarV != null) {
                            this.f30921g.A(0, evVarV);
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
                }
                this.f30921g.B(this.B);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.g
    public final synchronized void a(float f7) {
        if (this.f30934u != f7) {
            this.f30934u = f7;
            this.f30936w = true;
            this.f30926l.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void aq() {
        d(false);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.g
    public final void b(final com.google.android.libraries.navigation.internal.nu.an anVar) {
        anVar.f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.n
            @Override // java.lang.Runnable
            public final void run() {
                final y yVar = this.f30906a;
                com.google.android.libraries.navigation.internal.nu.an anVar2 = anVar;
                synchronized (yVar) {
                    yVar.f30925k = anVar2;
                    yVar.A();
                }
                yVar.n(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        y yVar2 = yVar;
                        synchronized (yVar2) {
                            yVar2.f30924j = true;
                        }
                    }
                });
            }
        });
    }

    protected abstract az e(y yVar, x xVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.geo.mapcore.api.model.k kVar, com.google.android.libraries.navigation.internal.ps.g gVar, com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.navigation.internal.nu.an anVar);

    protected final List f() {
        this.D.clear();
        az azVar = this.f30922h;
        if (azVar != null) {
            azVar.b(this.D);
        }
        return this.D;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void g() {
        az azVar = this.f30922h;
        if (azVar != null) {
            azVar.g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void h() {
        boolean z6;
        synchronized (this) {
            z6 = !this.f30384b;
            this.f30384b = true;
        }
        if (z6) {
            s();
            if (this.f30939z) {
                this.f30917c.m(this.f30921g);
                this.f30926l.b();
            }
            az azVar = this.f30922h;
            if (azVar != null) {
                azVar.h();
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void j() {
        d(true);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void k() {
        super.k();
        this.f30921g.f4530n = com.google.android.libraries.navigation.internal.pz.u.f33163a;
        az azVar = this.f30922h;
        if (azVar != null) {
            azVar.k();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void l() {
        this.f30935v.c(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void m() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void o(com.google.android.libraries.navigation.internal.nu.ap apVar) {
        super.o(apVar);
        this.f30921g.f4530n = this.f30928o;
        az azVar = this.f30922h;
        if (azVar != null) {
            azVar.o(new t(this, apVar));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void p() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void q() {
        this.f30935v.e(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ar
    public final /* synthetic */ com.google.android.libraries.navigation.internal.adh.cy r() {
        return this.f30932s;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b
    protected final void y(int i7) {
        z(i7, this);
    }
}
