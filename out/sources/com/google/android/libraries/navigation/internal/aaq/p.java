package com.google.android.libraries.navigation.internal.aaq;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.Visibility;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.ae;
import com.google.android.libraries.navigation.internal.aad.ah;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.android.libraries.navigation.internal.aar.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8121a = "p";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f8122b = com.google.android.libraries.navigation.internal.aau.k.p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal f8123c = new ae();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f8124d = new ae();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aar.c f8125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aar.e f8126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aau.j f8127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aar.m f8128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aau.h f8129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final c f8131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final e f8132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final h[] f8133m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final h[] f8134n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final ConcurrentLinkedQueue f8135o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8136p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final String f8137q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final Executor f8138r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final b f8139s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    private final o f8140t;

    /* JADX WARN: Multi-variable type inference failed */
    public p(@NonNull com.google.android.libraries.navigation.internal.aar.c cVar, @NonNull com.google.android.libraries.navigation.internal.aar.m mVar, @NonNull com.google.android.libraries.navigation.internal.aau.h hVar, int i7) {
        c cVar2 = new c(16);
        ExecutorService executorServiceC = ah.c("sv-mesh", 4);
        b bVar = b.f8036a;
        e eVar = e.f8045a;
        o oVar = o.f8120a;
        com.google.android.libraries.navigation.internal.aad.s.k(cVar, "pano");
        this.f8125e = cVar;
        int i8 = 1;
        com.google.android.libraries.navigation.internal.aad.s.a(!cVar.i(), "NULL_TARGET");
        this.f8137q = cVar.f8196b;
        com.google.android.libraries.navigation.internal.aad.s.d(!cVar.i(), "NULL_TARGET");
        this.f8126f = cVar.f8197c;
        com.google.android.libraries.navigation.internal.aad.s.d(!cVar.i(), "NULL_TARGET");
        com.google.android.libraries.navigation.internal.aau.j jVar = new com.google.android.libraries.navigation.internal.aau.j();
        int i9 = 0;
        jVar.b(0, 0, 0, cVar.f8197c);
        int i10 = 1;
        while (i10 < cVar.f8204j.size()) {
            com.google.android.libraries.navigation.internal.aad.q qVar = (com.google.android.libraries.navigation.internal.aad.q) cVar.f8204j.get(i10);
            int iIntValue = ((Integer) qVar.f6118a).intValue();
            int iIntValue2 = ((Integer) qVar.f6119b).intValue();
            int i11 = i8 << i10;
            Integer num = cVar.f8202h;
            int iIntValue3 = iIntValue / num.intValue();
            int iMin = Math.min(iIntValue % num.intValue() != 0 ? iIntValue3 + 1 : iIntValue3, i11);
            Integer num2 = cVar.f8203i;
            int iIntValue4 = iIntValue2 / num2.intValue();
            int iMin2 = Math.min(iIntValue2 % num2.intValue() != 0 ? iIntValue4 + 1 : iIntValue4, i11);
            int i12 = i9;
            while (i12 < iMin) {
                int i13 = i12 + 1;
                int i14 = i9;
                while (i14 < iMin2) {
                    Integer num3 = cVar.f8202h;
                    int i15 = iMin2;
                    int iIntValue5 = (num3.intValue() * i13) - iIntValue;
                    int i16 = i14 + 1;
                    int i17 = i12;
                    Integer num4 = cVar.f8203i;
                    jVar.b(i10, i17, i14, new com.google.android.libraries.navigation.internal.aar.e(cVar.f8196b, i17, i14, i10, num3.intValue() - Math.max(0, iIntValue5), num4.intValue() - Math.max(0, (num4.intValue() * i16) - iIntValue2)));
                    iMin = iMin;
                    i12 = i17;
                    iMin2 = i15;
                    i14 = i16;
                    oVar = oVar;
                    i9 = 0;
                }
                i12 = i13;
            }
            i10++;
            i8 = 1;
            i9 = 0;
        }
        this.f8127g = jVar;
        com.google.android.libraries.navigation.internal.aad.s.b(true, "Invalid maxNumCachedTextures: %s", 16);
        this.f8130j = 16;
        com.google.android.libraries.navigation.internal.aad.s.k(mVar, "tileProvider");
        this.f8128h = mVar;
        com.google.android.libraries.navigation.internal.aad.s.k(hVar, "frameRequestor");
        this.f8129i = hVar;
        this.f8131k = cVar2;
        com.google.android.libraries.navigation.internal.aad.s.k(executorServiceC, "backgroundThreadPool");
        this.f8138r = executorServiceC;
        this.f8139s = bVar;
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        this.f8132l = eVar;
        this.f8140t = oVar;
        this.f8133m = new h[cVar.b() + 1];
        this.f8134n = new h[cVar.b() + 1];
        this.f8135o = new ConcurrentLinkedQueue();
        this.f8136p = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void h(@NonNull h[] hVarArr) {
        for (int i7 = 0; i7 < hVarArr.length; i7++) {
            h hVar = hVarArr[i7];
            if (hVar != null) {
                try {
                    if (hVar.f8085h != null) {
                        com.google.android.libraries.navigation.internal.aad.p.f(h.f8078a, 3);
                        er erVar = hVar.f8080c;
                        int size = erVar.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            g gVar = (g) hVar.f8085h.get((com.google.android.libraries.navigation.internal.aar.e) erVar.get(i8));
                            if (gVar.f8067g) {
                                gVar.f8066f.h(gVar.f8068h);
                                gVar.f8066f.h(gVar.f8069i);
                                gVar.f8066f.h(gVar.f8070j);
                                gVar.f8068h = null;
                                gVar.f8069i = null;
                                gVar.f8070j = null;
                                gVar.f8067g = false;
                            } else {
                                com.google.android.libraries.navigation.internal.aad.p.f(g.f8061a, 6);
                            }
                        }
                        hVar.f8085h = null;
                        hVar.f8086i = null;
                    }
                } catch (Error | RuntimeException unused) {
                    com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 6);
                }
                hVarArr[i7] = null;
            }
        }
    }

    public final void a() {
        if (this.f8136p) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 6);
            return;
        }
        this.f8136p = true;
        com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 4);
        try {
            c cVar = this.f8131k;
            if (cVar.f8043g) {
                cVar.f8042f.clear();
                cVar.f8041e.clear();
                cVar.f8038b.d(16, cVar.f8040d);
                Arrays.fill(cVar.f8040d, 0);
                cVar.f8043g = false;
            } else {
                com.google.android.libraries.navigation.internal.aad.p.f(c.f8037a, 6);
            }
        } catch (Error | RuntimeException unused) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 6);
        }
        h(this.f8133m);
        h(this.f8134n);
        this.f8135o.clear();
        this.f8127g.f8357a.clear();
    }

    @VisibleForTesting
    final void b(int i7, final boolean z6) {
        com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 3);
        h[] hVarArr = z6 ? this.f8134n : this.f8133m;
        if (hVarArr[i7] != null) {
            return;
        }
        com.google.android.libraries.navigation.internal.aau.j jVar = this.f8127g;
        com.google.android.libraries.navigation.internal.aad.s.b(i7 >= 0, "illegal zoomLevel: %s", Integer.valueOf(i7));
        ArrayList arrayList = new ArrayList();
        int i8 = 2 << i7;
        for (int i9 = 0; i9 < i8; i9++) {
            for (int i10 = 0; i10 < i8; i10++) {
                com.google.android.libraries.navigation.internal.aar.e eVar = (com.google.android.libraries.navigation.internal.aar.e) jVar.a(i7, i9, i10);
                if (eVar != null) {
                    arrayList.add(eVar);
                }
            }
        }
        final h hVar = new h(i7, er.o(arrayList), d.f8044a, b.f8036a);
        hVarArr[i7] = hVar;
        this.f8138r.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaq.n
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v0 */
            /* JADX WARN: Type inference failed for: r14v1, types: [int] */
            /* JADX WARN: Type inference failed for: r14v11 */
            /* JADX WARN: Type inference failed for: r5v5, types: [int] */
            @Override // java.lang.Runnable
            public final void run() {
                int i11;
                float fD;
                int i12;
                float fC;
                n nVar = this;
                p pVar = nVar.f8117a;
                com.google.android.libraries.navigation.internal.aar.c cVar = pVar.f8125e;
                com.google.android.libraries.navigation.internal.aad.s.k(cVar, "pano");
                boolean z7 = true;
                com.google.android.libraries.navigation.internal.aad.s.a(!cVar.i(), "NULL_TARGET");
                com.google.android.libraries.navigation.internal.aad.p.f(h.f8078a, 3);
                com.google.android.libraries.navigation.internal.aad.s.d(!cVar.i(), "NULL_TARGET");
                int size = cVar.f8204j.size();
                h hVar2 = hVar;
                int i13 = hVar2.f8079b;
                com.google.android.libraries.navigation.internal.aad.s.b(i13 < size, "Illegal zoom level [%s] >= [%s]", Integer.valueOf(i13), Integer.valueOf(cVar.f8204j.size()));
                com.google.android.libraries.navigation.internal.aad.q qVar = (com.google.android.libraries.navigation.internal.aad.q) cVar.f8204j.get(i13);
                HashMap map = new HashMap(jy.a(hVar2.f8080c.size()));
                float[] fArr = new float[hVar2.f8080c.size() * 4];
                int i14 = 0;
                while (i14 < hVar2.f8080c.size()) {
                    boolean z8 = z6;
                    ?? r14 = z7 != z8 ? z7 : 2;
                    com.google.android.libraries.navigation.internal.aar.e eVar2 = (com.google.android.libraries.navigation.internal.aar.e) hVar2.f8080c.get(i14);
                    int iCeil = (int) Math.ceil((eVar2.f8220e / cVar.d()) * 32.0f * (eVar2.f8220e / ((Integer) qVar.f6118a).intValue()));
                    int iCeil2 = (int) Math.ceil((eVar2.f8221f / cVar.c()) * 32.0f * (eVar2.f8221f / ((Integer) qVar.f6119b).intValue()));
                    com.google.android.libraries.navigation.internal.aad.s.k(cVar, "pano");
                    com.google.android.libraries.navigation.internal.aad.s.a(!cVar.i(), "NULL_TARGET");
                    com.google.android.libraries.navigation.internal.aad.s.k(eVar2, "coord");
                    com.google.android.libraries.navigation.internal.aad.s.b(eVar2.f8219d <= cVar.b(), "Coord OOB: %s vs %s", eVar2, cVar);
                    ?? r6 = iCeil * r14;
                    com.google.android.libraries.navigation.internal.aad.s.b(r6 > 0, "gridMeshQuadWidth:%s", Integer.valueOf((int) r6));
                    int i15 = r14 * iCeil2;
                    com.google.android.libraries.navigation.internal.aad.s.b(i15 > 0, "gridMeshQuadHeight:%s", Integer.valueOf(i15));
                    com.google.android.libraries.navigation.internal.aad.s.i(200.0f, "defaultRadiusM");
                    g gVar = new g(String.format("Tile#Z%s@[X%s,Y%s]", Integer.valueOf(eVar2.f8219d), Integer.valueOf(eVar2.f8217b), Integer.valueOf(eVar2.f8218c)), r6, i15);
                    int iB = cVar.b() - eVar2.f8219d;
                    com.google.android.libraries.navigation.internal.aad.s.d(!cVar.i(), "NULL_TARGET");
                    int iIntValue = cVar.f8201g.intValue() >> iB;
                    int iA = cVar.a() >> iB;
                    int iD = eVar2.f8217b * cVar.d();
                    int iC = eVar2.f8218c * cVar.c();
                    int iD2 = (eVar2.f8217b + 1) * cVar.d();
                    int iC2 = (eVar2.f8218c + 1) * cVar.c();
                    int iD3 = cVar.d();
                    int iC3 = cVar.c();
                    if (iD2 > iIntValue) {
                        int i16 = iIntValue - iD;
                        fD = i16 / cVar.d();
                        i11 = i16;
                        iD2 = iIntValue;
                    } else {
                        i11 = iD3;
                        fD = 1.0f;
                    }
                    if (iC2 > iA) {
                        int i17 = iA - iC;
                        i12 = i17;
                        fC = i17 / cVar.c();
                        iC2 = iA;
                    } else {
                        i12 = iC3;
                        fC = 1.0f;
                    }
                    com.google.android.libraries.navigation.internal.aad.s.e(iD < iD2 && iC < iC2, "Illegal Tile %s for %s", eVar2, cVar);
                    com.google.android.libraries.navigation.internal.aar.n nVarF = cVar.f();
                    com.google.android.libraries.navigation.internal.aas.a aVarG = z8 ? cVar.g() : null;
                    float[] fArr2 = {0.0f, 0.0f, 0.0f, 1.0f};
                    com.google.android.libraries.navigation.internal.aar.c cVar2 = cVar;
                    int i18 = 0;
                    while (i18 <= gVar.f8062b) {
                        int i19 = i14;
                        int i20 = 0;
                        while (true) {
                            int i21 = gVar.f8063c;
                            if (i20 <= i21) {
                                float f7 = fC;
                                float f8 = i18;
                                int i22 = i18;
                                int i23 = gVar.f8062b;
                                g gVar2 = gVar;
                                float f9 = iD;
                                int i24 = iD;
                                float f10 = i11;
                                int i25 = i11;
                                float f11 = iIntValue;
                                int i26 = iIntValue;
                                float f12 = iC;
                                int i27 = iC;
                                float f13 = i12;
                                int i28 = i12;
                                float f14 = iA;
                                int i29 = iA;
                                float f15 = f8 / i23;
                                float f16 = i20 / i21;
                                float f17 = 90.0f - (((f12 + (f13 * f16)) / f14) * 180.0f);
                                float f18 = (((f9 + (f10 * f15)) / f11) * 360.0f) - 180.0f;
                                com.google.android.libraries.navigation.internal.aar.i.c(f17, f18, fArr2);
                                float fAbs = aVarG != null ? Math.abs(aVarG.a(nVarF, f17, f18 + nVarF.f8261b, 200.0f)) : 200.0f;
                                float f19 = fArr2[0] * fAbs;
                                fArr2[0] = f19;
                                float f20 = fArr2[1] * fAbs;
                                fArr2[1] = f20;
                                float f21 = fArr2[2] * fAbs;
                                fArr2[2] = f21;
                                gVar2.e(i22, i20, f19, f20, f21, f15 * fD, f16 * f7);
                                i20++;
                                i18 = i22;
                                fC = f7;
                                gVar = gVar2;
                                iD = i24;
                                i11 = i25;
                                iIntValue = i26;
                                iC = i27;
                                i12 = i28;
                                iA = i29;
                            }
                        }
                        i18++;
                        i14 = i19;
                        gVar = gVar;
                        i11 = i11;
                        i12 = i12;
                        iA = iA;
                    }
                    g gVar3 = gVar;
                    int i30 = i14;
                    float[] fArr3 = fArr;
                    Visibility.computeBoundingSphere(gVar3.f8071k, 0, gVar3.f8064d * gVar3.f8065e, fArr3, i30 * 4);
                    HashMap map2 = map;
                    map2.put(eVar2, gVar3);
                    i14 = i30 + 1;
                    nVar = this;
                    map = map2;
                    fArr = fArr3;
                    qVar = qVar;
                    pVar = pVar;
                    cVar = cVar2;
                    z7 = true;
                }
                p pVar2 = pVar;
                float[] fArr4 = fArr;
                HashMap map3 = map;
                synchronized (hVar2) {
                    hVar2.f8087j = map3;
                    hVar2.f8088k = fArr4;
                }
                com.google.android.libraries.navigation.internal.aad.p.f(h.f8078a, 3);
                pVar2.f8135o.add(hVar2);
                pVar2.f8129i.b();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(@NonNull com.google.android.libraries.navigation.internal.aar.d dVar, Bitmap bitmap) {
        int iIntValue;
        String str = f8121a;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
        com.google.android.libraries.navigation.internal.aad.s.k(dVar, "key");
        if (this.f8136p) {
            com.google.android.libraries.navigation.internal.aad.p.f(str, 5);
            return;
        }
        if (bitmap == null) {
            return;
        }
        this.f8131k.a(this.f8126f);
        try {
            c cVar = this.f8131k;
            com.google.android.libraries.navigation.internal.aad.s.k(dVar, "key");
            if (cVar.f8043g) {
                Integer num = (Integer) cVar.f8042f.get(dVar);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    cVar.f8042f.put(dVar, 0);
                    com.google.android.libraries.navigation.internal.aad.s.d(!cVar.f8041e.isEmpty(), String.format("Failed to gc handles: %s", cVar));
                    iIntValue = ((Integer) cVar.f8041e.pop()).intValue();
                }
                cVar.f8039c.i(iIntValue, bitmap);
                cVar.f8042f.put(dVar, Integer.valueOf(iIntValue));
                com.google.android.libraries.navigation.internal.aad.p.f(c.f8037a, 3);
            } else {
                com.google.android.libraries.navigation.internal.aad.p.f(c.f8037a, 6);
            }
        } catch (Error | RuntimeException unused) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 6);
        }
        this.f8129i.b();
    }

    @VisibleForTesting
    final void d(int i7, int i8, @NonNull com.google.android.libraries.navigation.internal.aar.e eVar, boolean z6) {
        g gVarA = (z6 ? this.f8134n : this.f8133m)[eVar.f8219d].a(eVar);
        Integer numA = this.f8131k.a(eVar);
        if (gVarA == null || numA == null) {
            eVar.a();
            return;
        }
        this.f8139s.a();
        this.f8139s.b(numA.intValue());
        this.f8139s.i(i8);
        gVarA.c(i7);
        gVarA.d();
    }

    @VisibleForTesting
    final void e(@NonNull float[] fArr, int i7, float f7, boolean z6, @NonNull List list) throws IllegalStateException {
        com.google.android.libraries.navigation.internal.aad.t.b(i7 != 0, "glShaderProgramHandle");
        GLES20.glUseProgram(i7);
        this.f8139s.j(GLES20.glGetUniformLocation(i7, "uMVPMatrix"), fArr);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i7, "alpha"), f7);
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i7, "u_Texture");
        GLES20.glDisable(2929);
        this.f8139s.e();
        if (z6) {
            try {
                d(i7, iGlGetUniformLocation, this.f8126f, false);
            } catch (Error | RuntimeException unused) {
                com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 6);
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                d(i7, iGlGetUniformLocation, (com.google.android.libraries.navigation.internal.aar.e) it.next(), z6);
            } catch (Error | RuntimeException unused2) {
                com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 6);
            }
        }
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34963, 0);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f8137q, ((p) obj).f8137q);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    final void f() {
        com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 2);
        h hVar = (h) this.f8135o.poll();
        while (hVar != null) {
            try {
                if (hVar.f8085h == null) {
                    synchronized (hVar) {
                        try {
                            Map map = hVar.f8087j;
                            if (map != null) {
                                hVar.f8085h = map;
                                hVar.f8087j = null;
                                hVar.f8086i = hVar.f8088k;
                                hVar.f8088k = null;
                                er erVar = hVar.f8080c;
                                int size = erVar.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    ((g) hVar.f8085h.get((com.google.android.libraries.navigation.internal.aar.e) erVar.get(i7))).b();
                                }
                                com.google.android.libraries.navigation.internal.aad.p.f(h.f8078a, 3);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Error | RuntimeException unused) {
                com.google.android.libraries.navigation.internal.aad.p.f(f8121a, 6);
            }
            hVar = (h) this.f8135o.poll();
        }
    }

    public final boolean g() {
        return (this.f8136p || this.f8131k.a(this.f8126f) == null || this.f8133m[0].a(this.f8126f) == null || this.f8134n[0].a(this.f8126f) == null) ? false : true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8137q});
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("panoId", this.f8137q);
        return ajVarF.c("originalImageMaxTileZoom", this.f8125e.b()).toString();
    }
}
