package com.google.android.libraries.navigation.internal.aaq;

import android.opengl.Matrix;
import android.opengl.Visibility;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.ae;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.google.android.libraries.navigation.internal.aar.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8173a = "w";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final e f8178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    public int f8179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    public final Map f8180e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aar.m f8181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aau.h f8182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final v f8183k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal f8175f = com.google.android.libraries.navigation.internal.aau.k.q();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal f8176g = com.google.android.libraries.navigation.internal.aau.k.p();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal f8177h = com.google.android.libraries.navigation.internal.aau.k.p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f8174b = new ae();

    public w(@NonNull com.google.android.libraries.navigation.internal.aar.m mVar, @NonNull com.google.android.libraries.navigation.internal.aau.h hVar, double d7) {
        e eVar = e.f8045a;
        v vVar = v.f8172a;
        com.google.android.libraries.navigation.internal.aad.s.k(mVar, "tileProvider");
        this.f8181i = mVar;
        com.google.android.libraries.navigation.internal.aad.s.b(true, "tileMemoryCacheSize[%s] < %s", 17, 2);
        com.google.android.libraries.navigation.internal.aad.s.k(hVar, "frameRequestor");
        this.f8182j = hVar;
        com.google.android.libraries.navigation.internal.aad.s.h(d7, "displayDensityRatio cannot be NaN");
        com.google.android.libraries.navigation.internal.aad.s.b(d7 > 0.0d, "displayDensityRatio[%s] <= 0", Double.valueOf(d7));
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        this.f8178c = eVar;
        this.f8183k = vVar;
        this.f8179d = 0;
        this.f8180e = new HashMap();
    }

    @Nullable
    @VisibleForTesting
    public final p a(@NonNull com.google.android.libraries.navigation.internal.aar.c cVar) {
        if (cVar.i()) {
            return null;
        }
        p pVar = (p) this.f8180e.get(cVar.f8196b);
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(cVar, this.f8181i, this.f8182j, 16);
        c cVar2 = pVar2.f8131k;
        if (cVar2.f8043g) {
            com.google.android.libraries.navigation.internal.aad.p.f(c.f8037a, 6);
        } else {
            Arrays.fill(cVar2.f8040d, 0);
            cVar2.f8038b.g(16, cVar2.f8040d);
            int[] iArr = cVar2.f8040d;
            for (int i7 = 0; i7 < 16; i7++) {
                int i8 = iArr[i7];
                if (i8 != 0) {
                    cVar2.f8041e.push(Integer.valueOf(i8));
                }
            }
            cVar2.f8041e.size();
            com.google.android.libraries.navigation.internal.aad.s.d(!cVar2.f8041e.isEmpty(), "Failed to allocate GL texture pool.");
            cVar2.f8043g = true;
            if (com.google.android.libraries.navigation.internal.aad.p.f(c.f8037a, 3)) {
                Arrays.toString(cVar2.f8040d);
            }
        }
        pVar2.b(0, false);
        pVar2.b(0, true);
        pVar2.f8128h.a(pVar2.f8126f);
        this.f8180e.put(cVar.f8196b, pVar2);
        return pVar2;
    }

    public final void b() {
        String str = f8173a;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
        this.f8178c.j(String.format("%s.delete()::start", str));
        Iterator it = this.f8180e.values().iterator();
        while (it.hasNext()) {
            ((p) it.next()).a();
        }
        this.f8180e.clear();
        this.f8178c.j(String.format("%s.delete()::end", f8173a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public final boolean c(@Nullable p pVar, double d7, double d8, @Nullable float[] fArr, @NonNull com.google.android.libraries.navigation.internal.aar.i iVar, boolean z6) {
        int length;
        float[] fArrG;
        int i7;
        int i8;
        int i9;
        int i10 = 1;
        if (pVar == null) {
            return true;
        }
        int i11 = 0;
        if (fArr == null) {
            fArrG = iVar.g();
        } else {
            float[] fArr2 = (float[]) f8175f.get();
            System.arraycopy(fArr, 0, fArr2, 0, 4);
            int i12 = 0;
            while (true) {
                length = fArr2.length;
                if (i12 >= length) {
                    break;
                }
                fArr2[i12] = fArr2[i12] * ((float) d8);
                i12++;
            }
            float[] fArr3 = (float[]) f8176g.get();
            com.google.android.libraries.navigation.internal.aad.s.k(fArr2, "eyePos");
            com.google.android.libraries.navigation.internal.aad.s.b(length >= 3, "illegal length %s < %s", Integer.valueOf(length), 3);
            com.google.android.libraries.navigation.internal.aad.s.k(fArr3, "outputMatrix");
            int length2 = fArr3.length;
            com.google.android.libraries.navigation.internal.aad.s.b(length2 == 16, "illegal length %s != %s", Integer.valueOf(length2), 16);
            float[] fArr4 = (float[]) com.google.android.libraries.navigation.internal.aar.i.f8237c.get();
            com.google.android.libraries.navigation.internal.aar.i.c(com.google.android.libraries.navigation.internal.aau.k.i(iVar.f8240e, -89.9f, 89.9f), iVar.f8241f, fArr4);
            float f7 = fArr4[0] + fArr2[0];
            fArr4[0] = f7;
            float f8 = fArr4[1] + fArr2[1];
            fArr4[1] = f8;
            float f9 = fArr4[2] + fArr2[2];
            fArr4[2] = f9;
            float f10 = fArr2[0];
            float f11 = fArr2[1];
            float f12 = fArr2[2];
            float[] fArr5 = com.google.android.libraries.navigation.internal.aar.i.f8238d;
            Matrix.setLookAtM(fArr3, 0, f10, f11, f12, f7, f8, f9, fArr5[0], fArr5[1], fArr5[2]);
            fArrG = (float[]) f8177h.get();
            Matrix.multiplyMM(fArrG, 0, iVar.h(), 0, fArr3, 0);
        }
        int i13 = this.f8179d;
        float f13 = (float) d7;
        boolean z7 = fArr != null;
        com.google.android.libraries.navigation.internal.aad.s.k(iVar, "rendererRaycaster");
        com.google.android.libraries.navigation.internal.aad.s.k(fArrG, "customLookAtAndProjMatrix");
        com.google.android.libraries.navigation.internal.aad.t.a(i13 != 0, "glShaderProgramHandle");
        double d9 = f13;
        com.google.android.libraries.navigation.internal.aad.t.a(d9 >= 0.0d && d9 <= 1.0d, String.format("Invalid opacity %s", Float.valueOf(f13)));
        if (pVar.f8136p) {
            com.google.android.libraries.navigation.internal.aad.p.f(p.f8121a, 5);
        } else {
            String str = p.f8121a;
            com.google.android.libraries.navigation.internal.aad.p.f(str, 2);
            pVar.f8132l.j(String.format("%s.onDrawFrame()::START", str));
            float[] fArr6 = pVar.f8125e.f().f8266g;
            float[] fArr7 = (float[]) p.f8122b.get();
            Matrix.multiplyMM(fArr7, 0, fArrG, 0, fArr6, 0);
            List<com.google.android.libraries.navigation.internal.aar.e> list = (List) p.f8123c.get();
            List list2 = (List) p.f8124d.get();
            list.clear();
            list2.clear();
            float f14 = iVar.f8246k;
            float fExp = (float) Math.exp(((double) (-iVar.f8242g)) * com.google.android.libraries.navigation.internal.aau.k.f8358a);
            int iFloor = (int) Math.floor(com.google.android.libraries.navigation.internal.aau.k.k(((fExp * 0.25f) * pVar.f8125e.a()) / iVar.f8244i) + (f14 > 1.0f ? 1.0f : 2.0f));
            int i14 = -1;
            int iMin = Math.min(pVar.f8125e.b(), Math.max(0, (int) com.google.android.libraries.navigation.internal.aau.k.i((pVar.f8125e.b() - 1) - iFloor, 1.0f, iVar.f8242g + 3.0f)));
            pVar.f();
            h[] hVarArr = z7 ? pVar.f8134n : pVar.f8133m;
            if (hVarArr[iMin] == null && z6) {
                pVar.b(iMin, false);
                pVar.b(iMin, true);
            }
            while (true) {
                if (iMin < 0) {
                    list.add(pVar.f8126f);
                    break;
                }
                h hVar = hVarArr[iMin];
                if (hVar != null && hVar.b()) {
                    h hVar2 = hVarArr[iMin];
                    com.google.android.libraries.navigation.internal.aad.s.k(fArr7, "mvpMatrix");
                    com.google.android.libraries.navigation.internal.aad.s.k(list, "output");
                    if (hVar2.f8080c.size() == i10) {
                        list.add((com.google.android.libraries.navigation.internal.aar.e) hVar2.f8080c.get(i11));
                        i7 = i14;
                    } else {
                        com.google.android.libraries.navigation.internal.aad.s.e(hVar2.b(), "getVisibleTiles(%s)", Integer.valueOf(hVar2.f8079b));
                        Arrays.fill(hVar2.f8082e, i14);
                        float[] fArr8 = hVar2.f8086i;
                        int size = hVar2.f8080c.size();
                        int[] iArr = hVar2.f8082e;
                        i7 = i14;
                        int iFrustumCullSpheres = Visibility.frustumCullSpheres(fArr7, 0, fArr8, 0, size, iArr, 0, iArr.length);
                        if (iFrustumCullSpheres != 0) {
                            int iMin2 = Math.min(Math.max(i11, iFrustumCullSpheres), hVar2.f8082e.length);
                            int i15 = i11;
                            while (i15 < iMin2) {
                                int i16 = hVar2.f8082e[i15];
                                if (i16 < 0 || i16 >= hVar2.f8080c.size()) {
                                    i8 = iMin2;
                                    i9 = i15;
                                    if (com.google.android.libraries.navigation.internal.aad.p.f(h.f8078a, 6)) {
                                        Arrays.toString(fArr7);
                                        Arrays.toString(hVar2.f8082e);
                                    }
                                } else {
                                    com.google.android.libraries.navigation.internal.aar.e eVar = (com.google.android.libraries.navigation.internal.aar.e) hVar2.f8080c.get(i16);
                                    g gVar = (g) hVar2.f8085h.get(eVar);
                                    float[] fArr9 = gVar.f8071k;
                                    char[] cArr = gVar.f8072l;
                                    i8 = iMin2;
                                    i9 = i15;
                                    if (Visibility.visibilityTest(fArr7, 0, fArr9, 0, cArr, 0, cArr.length) > 0) {
                                        list.add(eVar);
                                    }
                                }
                                i15 = i9 + 1;
                                iMin2 = i8;
                            }
                        }
                    }
                    if (!list.isEmpty()) {
                        if (list.size() < 15) {
                            break;
                        }
                        list.clear();
                    } else {
                        continue;
                    }
                } else {
                    i7 = i14;
                }
                iMin--;
                i14 = i7;
                i10 = 1;
                i11 = 0;
            }
            for (com.google.android.libraries.navigation.internal.aar.e eVar2 : list) {
                boolean z8 = pVar.f8131k.a(eVar2) != null;
                if (!z8 && z6) {
                    pVar.f8128h.a(eVar2);
                }
                while (true) {
                    if (z8) {
                        list2.add(eVar2);
                        break;
                    }
                    if (eVar2.a()) {
                        break;
                    }
                    eVar2 = (com.google.android.libraries.navigation.internal.aar.e) pVar.f8127g.a(eVar2.f8219d - 1, eVar2.f8217b / 2, eVar2.f8218c / 2);
                    if (eVar2 == null) {
                        eVar2 = pVar.f8126f;
                    }
                    z8 = pVar.f8131k.a(eVar2) != null;
                }
            }
            Collections.sort(list2);
            pVar.e(fArr7, i13, f13, z7, list2);
            e eVar3 = pVar.f8132l;
            String str2 = p.f8121a;
            eVar3.j(String.format("%s.onDrawFrame()::END", str2));
            if (com.google.android.libraries.navigation.internal.aad.p.f(str2, 3)) {
                list.size();
                list2.size();
            }
        }
        return pVar.g();
    }
}
