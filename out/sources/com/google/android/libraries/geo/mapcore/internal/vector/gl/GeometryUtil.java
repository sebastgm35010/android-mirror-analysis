package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.bm;
import com.google.android.libraries.geo.mapcore.renderer.bp;

/* JADX INFO: loaded from: classes4.dex */
public class GeometryUtil {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f4340b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f4339a = ((float) Math.sqrt(2.0d)) * 255.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f4341c = new b();

    public static c getGeometryUtilFactory() {
        return f4341c;
    }

    public static int getMaxGeneratedVerticesForLine(int i7, int i8, int i9) {
        int i10;
        if (i7 == 0) {
            return 0;
        }
        if (i8 != 0) {
            i10 = i8 != 1 ? 24 : 8;
        } else {
            i10 = 6;
        }
        return ((i7 - 1) * i10) + 6 + i9 + i9;
    }

    public static int getMaxGeneratedVerticesForPointSpriteLine(float f7, float f8, float f9) {
        if (f9 > 0.0f) {
            return (((int) Math.ceil((f7 * 1.1f) / (f8 * f9))) + 1) * 6;
        }
        return 25;
    }

    public static int getMaxVerticesForExtrudedPolyline(ak akVar) {
        return (akVar.e() * 8) + 6;
    }

    public static void setGeometryUtilFactoryForTest(c cVar) {
        f4341c = cVar;
    }

    public void addExtrudedMultiSegmentRoadsWithNormals(float[] fArr, int[] iArr, float f7, float f8, float[] fArr2, v vVar, int i7, int i8, int i9, float f9, int[] iArr2, boolean z6, float[] fArr3, float[] fArr4, float[] fArr5, float f10, int i10, float f11) {
        if (z6) {
            m.g(fArr, f7, f8, iArr, fArr3, fArr4, fArr5, f10, f11, vVar);
        } else {
            m.e(new e(fArr, fArr.length, f7, f8), fArr2, i7, i8, i9, (int) (4.0f * f9), iArr2, i10, null, iArr, false, f11, vVar);
            vVar.j();
        }
    }

    public void addExtrudedPolyline(ak akVar, float f7, z zVar, float f8, float f9, boolean z6, v vVar) {
        int i7;
        if (akVar.e() - 1 > 0) {
            int[] iArr = akVar.f3637b;
            int iE = akVar.e();
            int i8 = zVar.f3783a;
            int i9 = zVar.f3784b;
            if (iE <= 1) {
                return;
            }
            int i10 = vVar.f4419f;
            z zVar2 = new z(i8, i9);
            z zVar3 = new z(iArr[0], iArr[1]);
            z zVar4 = new z();
            z zVar5 = new z();
            z zVar6 = new z();
            z zVar7 = new z();
            z zVar8 = new z();
            z zVar9 = new z();
            z zVar10 = new z();
            z zVar11 = new z();
            z zVar12 = zVar7;
            z zVar13 = new z();
            z.N(zVar3, zVar2, zVar3);
            z zVar14 = zVar5;
            int i11 = 1;
            float f10 = 0.0f;
            while (i11 < iE) {
                int i12 = i11 + i11;
                int i13 = i10;
                int i14 = iE;
                zVar4.J(iArr[i12], iArr[i12 + 1]);
                z.N(zVar4, zVar2, zVar4);
                z.N(zVar4, zVar3, zVar6);
                int i15 = zVar6.f3783a;
                z zVar15 = zVar2;
                int[] iArr2 = iArr;
                int i16 = zVar6.f3784b;
                int i17 = i11;
                z zVar16 = zVar6;
                float fHypot = (float) Math.hypot(i15, i16);
                if (fHypot == 0.0f) {
                    zVar8.J((int) f7, 0);
                } else {
                    int i18 = -i16;
                    zVar8.f3783a = i18;
                    zVar8.f3784b = i15;
                    bg bgVar = new bg(i18, i15);
                    bg.k(bgVar, f7 / fHypot, bgVar);
                    zVar8.J((int) bgVar.f3713b, (int) bgVar.f3714c);
                }
                float f11 = true != z6 ? f9 : f10;
                f10 += fHypot * f8;
                float f12 = true != z6 ? f9 : f10;
                z.N(zVar3, zVar8, zVar9);
                z.F(zVar3, zVar8, zVar10);
                z.N(zVar4, zVar8, zVar11);
                z.F(zVar4, zVar8, zVar13);
                vVar.g(zVar10, 0.0f, f11);
                vVar.g(zVar9, 1.0f, f11);
                vVar.g(zVar11, 1.0f, f12);
                vVar.g(zVar13, 0.0f, f12);
                vVar.g(zVar4, 0.5f, f12);
                zVar3.U(zVar4);
                i11 = i17 + 1;
                zVar2 = zVar15;
                i10 = i13;
                iE = i14;
                iArr = iArr2;
                zVar6 = zVar16;
            }
            int i19 = iE;
            int[] iArr3 = iArr;
            int i20 = i10;
            z zVar17 = zVar6;
            int i21 = i19 - 1;
            for (int i22 = 0; i22 < i21; i22++) {
                int i23 = i20 + (i22 * 5);
                int i24 = i23 + 2;
                vVar.e(i23, i23 + 1, i24);
                vVar.e(i23, i24, i23 + 3);
            }
            int i25 = 0;
            while (true) {
                i7 = i19 - 2;
                if (i25 >= i7) {
                    break;
                }
                int i26 = i25 + i25;
                zVar3.J(iArr3[i26], iArr3[i26 + 1]);
                zVar4.J(iArr3[i26 + 2], iArr3[i26 + 3]);
                z zVar18 = zVar14;
                zVar18.J(iArr3[i26 + 4], iArr3[i26 + 5]);
                z zVar19 = zVar17;
                z.N(zVar4, zVar3, zVar19);
                z zVar20 = zVar12;
                z.N(zVar18, zVar4, zVar20);
                int i27 = i20 + (i25 * 5);
                int i28 = i27 + 4;
                int i29 = i27 + 5;
                if (bg.a(bg.f3712a, new bg(zVar19.f3783a, zVar19.f3784b), new bg(zVar20.f3783a, zVar20.f3784b)) > 0.0f) {
                    vVar.e(i27 + 2, i27 + 6, i28);
                } else {
                    vVar.e(i27 + 3, i28, i29);
                }
                i25++;
                zVar17 = zVar19;
                zVar12 = zVar20;
                zVar14 = zVar18;
            }
            z zVar21 = zVar12;
            z zVar22 = zVar14;
            z zVar23 = zVar17;
            int i30 = i19 + i19;
            int i31 = iArr3[0];
            int i32 = iArr3[i30 - 2];
            if (i31 == i32) {
                int i33 = iArr3[1];
                int i34 = iArr3[i30 - 1];
                if (i33 == i34) {
                    zVar3.J(i32, i34);
                    zVar4.J(iArr3[0], iArr3[1]);
                    zVar22.J(iArr3[2], iArr3[3]);
                    z.N(zVar4, zVar3, zVar23);
                    z.N(zVar22, zVar4, zVar21);
                    int i35 = i20 + (i7 * 5);
                    if (bg.a(bg.f3712a, new bg(zVar23.f3783a, zVar23.f3784b), new bg(zVar21.f3783a, zVar21.f3784b)) > 0.0f) {
                        vVar.e(i35 + 2, i20 + 1, i35 + 4);
                    } else {
                        vVar.e(i35 + 3, i20 + 4, i20);
                    }
                }
            }
            vVar.j();
        }
    }

    public void addExtrudedRoadsWithNormals(int[] iArr, int[] iArr2, z zVar, float f7, v vVar, int i7, int i8, int i9, float f8, int i10, boolean z6, float f9, float f10, float f11, float f12, int i11, float f13) {
        int[] iArr3;
        float[] fArr;
        boolean z7 = true;
        int length = iArr.length >> 1;
        int length2 = iArr2 != null ? iArr2.length : 0;
        float[] fArr2 = {f7};
        int[] iArr4 = new int[1];
        int[] iArr5 = {i10};
        float[] fArr3 = {f9};
        float[] fArr4 = {f10};
        float[] fArr5 = {f11};
        int i12 = 0;
        int i13 = 0;
        while (i13 <= length2) {
            int i14 = i13 < length2 ? iArr2[i13] : length;
            int i15 = i14 - i12;
            iArr4[0] = i15;
            if (z6) {
                iArr3 = iArr4;
                m.h(iArr, zVar.f3783a, zVar.f3784b, iArr2, fArr3, fArr4, fArr5, f12, f13, vVar);
                fArr = fArr2;
            } else {
                iArr3 = iArr4;
                fArr = fArr2;
                m.f(i15 + i15, iArr, i12 + i12, zVar.f3783a, zVar.f3784b, fArr, i7, i8, i9, (int) (4.0f * f8), iArr5, i11, null, iArr3, false, f13, null, null, vVar);
            }
            i13++;
            length2 = length2;
            fArr2 = fArr;
            z7 = z7;
            i12 = i14;
            fArr5 = fArr5;
            fArr4 = fArr4;
            fArr3 = fArr3;
            iArr4 = iArr3;
        }
    }

    public void addExtrudedRoadsWithNormalsAndWidths(int[] iArr, int[] iArr2, z zVar, float f7, v vVar, int i7, int i8, int i9, float f8, int i10, int i11, float[] fArr) {
        if (bp.a().b()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f4340b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1258)).p("addExtrudedRoadsWithNormalsAndWidths called with vertex shader texture fetching enabled");
        }
        int length = iArr.length >> 1;
        int length2 = iArr2 != null ? iArr2.length : 0;
        float[] fArr2 = {f7};
        int[] iArr3 = new int[1];
        int[] iArr4 = {i10};
        int i12 = 0;
        int i13 = 0;
        while (i13 <= length2) {
            int i14 = i13 < length2 ? iArr2[i13] : length;
            int i15 = i14 - i12;
            iArr3[0] = i15;
            int[] iArr5 = iArr3;
            m.f(i15 + i15, iArr, i12 + i12, zVar.f3783a, zVar.f3784b, fArr2, i7, i8, i9, (int) (f8 * 4.0f), iArr4, i11, fArr, iArr5, false, 0.0f, null, null, vVar);
            i13++;
            i12 = i14;
            iArr3 = iArr5;
        }
    }

    public void copyExtrudedRoadsWithNormals(v vVar, int i7, int i8, int i9) {
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = m.f4395a;
            byte[] bArrO = vVar.o(i7 + i10);
            vVar.m(i9, bArrO);
            vVar.i(bArrO);
        }
    }

    public void copyExtrudedRoadsWithNormalsAndWidths(v vVar, int i7, int i8, int i9, float[] fArr) {
        for (int i10 = 0; i10 < i8; i10++) {
            m.i(i7 + i10, i9, fArr, vVar);
        }
    }

    public v getBuilder(String str, int i7, boolean z6, int i8, int i9, bm bmVar) {
        return v.b(str, i9, i7, z6, i8, false, bmVar);
    }

    public v getBuilderWithNormalizedDistance(String str, int i7, boolean z6, int i8, int i9, bm bmVar) {
        return v.b(str, i9, i7, z6, i8, true, bmVar);
    }

    public boolean supportsVertexTextureFetching() {
        return bp.a().b();
    }

    public void addExtrudedMultiSegmentRoadsWithNormals(int[] iArr, int[] iArr2, z zVar, float[] fArr, v vVar, int i7, int i8, int i9, float f7, int[] iArr3, boolean z6, float[] fArr2, float[] fArr3, float[] fArr4, boolean z7, float f8, float f9, int[] iArr4, int[] iArr5) {
        if (z6) {
            m.h(iArr, zVar.f3783a, zVar.f3784b, iArr2, fArr2, fArr3, fArr4, f8, f9, vVar);
        } else {
            m.f(iArr.length, iArr, 0, zVar.f3783a, zVar.f3784b, fArr, i7, i8, i9, (int) (4.0f * f7), iArr3, 0, null, iArr2, z7, f9, iArr4, iArr5, vVar);
        }
    }
}
