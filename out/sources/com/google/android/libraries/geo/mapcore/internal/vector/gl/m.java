package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.geo.mapcore.api.model.bi;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4395a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f4396b = {d.a(2), d.a(1), d.a(4), d.a(3)};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f4397c = {d.a(4), d.a(3), d.a(2), d.a(1)};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f4398d = {d.a(6), d.a(5)};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f4399e = {d.a(6), d.a(5), d.a(7), d.a(6), d.a(5)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f4400f = 0.5f / GeometryUtil.f4339a;

    public static float a(float f7) {
        while (f7 > 5.368709E8f) {
            f7 -= 1.0737418E9f;
        }
        while (f7 < -5.368709E8f) {
            f7 += 1.0737418E9f;
        }
        return f7;
    }

    static int b(float f7) {
        return ((int) (((f7 * f4400f) + 0.5f) * 255.0f)) & 255;
    }

    static int c(float f7) {
        return (char) (((f7 * f4400f) + 0.5f) * 65535.0f);
    }

    public static j d(float[] fArr) {
        ar.k(fArr.length == 4);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < 4) {
            ar.k(fArr[i7] <= 255.0f);
            float f7 = fArr[i7] * 0.003921569f;
            i7++;
            int i10 = (int) (f7 * 65535.0f);
            i9 = (i9 << 8) | (i10 & 255);
            i8 = (i8 << 8) | ((i10 >> 8) & 255);
        }
        return new j(i8, i9);
    }

    public static void e(l lVar, float[] fArr, int i7, int i8, int i9, int i10, int[] iArr, int i11, float[] fArr2, int[] iArr2, boolean z6, float f7, v vVar) {
        if (lVar.a() < 4) {
            return;
        }
        g gVar = new g(lVar, vVar.f4420g, i10, i11, fArr2, iArr2, iArr, fArr);
        gVar.f4364i = i7;
        gVar.f4365j = i8;
        gVar.f4366k = i9;
        gVar.f4367l = z6;
        i iVar = new i(gVar);
        iVar.f4387l = 0;
        iVar.f4386k = 0;
        iVar.f4385j = iArr2.length == 0 ? gVar.f4369n : iArr2[0];
        iVar.f4384i = f7;
        int iA = lVar.a() / 2;
        float[] fArr3 = new float[iA];
        fArr3[0] = f7;
        bg bgVar = new bg();
        bg bgVar2 = new bg();
        for (int i12 = 1; i12 < iA; i12++) {
            int i13 = i12 - 1;
            lVar.d(i13 + i13, bgVar);
            lVar.d(i12 + i12, bgVar2);
            bg bgVar3 = new bg();
            bg.r(bgVar2, bgVar, bgVar3);
            if (z6) {
                bgVar3.f3713b = a(bgVar3.f3713b);
            }
            fArr3[i12] = fArr3[i13] + bgVar3.d();
        }
        int i14 = iVar.f4386k;
        h hVar = new h(iArr[i14]);
        hVar.f4374d = f7;
        hVar.f4373c = fArr3[Math.min(iA - 1, iVar.f4385j)] - f7;
        hVar.f4372b = 0.0f;
        hVar.f4375e = gVar.f4368m ? 0.0f : fArr[i14];
        k kVar = new k();
        bi biVarB = bi.b();
        bg bgVarA = biVarB.a();
        bg bgVarA2 = biVarB.a();
        bg bgVarC = lVar.c();
        if (bgVarC == null) {
            lVar.d(0, iVar.f4376a);
            lVar.d(2, iVar.f4377b);
            iVar.a();
            bg.n(iVar.f4380e, bgVarA2);
            bg.j(iVar.f4376a, o(iVar.f4380e, hVar.f4375e, kVar.f4391a), bgVarA);
            bi biVarB2 = bi.b();
            bg bgVarA3 = biVarB2.a();
            bgVarA3.q(iVar.f4380e);
            bg.l(bgVarA3, bgVarA3);
            bg bgVar4 = iVar.f4380e;
            if (t(gVar.f4364i) && !gVar.f4363h) {
                bg bgVar5 = new bg();
                bg.r(bgVarA2, bgVar4, bgVar5);
                int[] iArr3 = f4396b;
                q(vVar, gVar, bgVarA, iArr3[0], -1.0f, bgVar5, hVar);
                vVar.k();
                bg bgVarA4 = biVarB2.a();
                bg.j(bgVarA2, iVar.f4380e, bgVarA4);
                q(vVar, gVar, bgVarA, iArr3[1], -1.0f, bgVarA4, hVar);
                biVarB2.c(bgVarA4);
            } else if (gVar.f4363h) {
                q(vVar, gVar, bgVarA, f4396b[2], iVar.f4384i, bgVarA3, hVar);
            } else {
                q(vVar, gVar, bgVarA, f4396b[2], iVar.f4384i, bgVarA3, hVar);
            }
            int[] iArr4 = f4396b;
            q(vVar, gVar, bgVarA, iArr4[2], iVar.f4384i, bgVarA3, hVar);
            q(vVar, gVar, bgVarA, iArr4[3], iVar.f4384i, bgVar4, hVar);
            biVarB2.c(bgVarA3);
        } else {
            iVar.f4376a = bgVarC;
            lVar.d(0, iVar.f4377b);
            lVar.d(2, iVar.f4378c);
            iVar.a();
            u(vVar, gVar, hVar, iVar, kVar, fArr3, bgVarA, true);
        }
        iVar.f4387l = 1;
        if (lVar.a() > 4) {
            int i15 = 2;
            while (i15 < lVar.a() - 2) {
                i15 += 2;
                lVar.d(i15, iVar.f4378c);
                u(vVar, gVar, hVar, iVar, kVar, fArr3, bgVarA, false);
                iVar.f4387l++;
            }
        } else {
            iVar.f4378c.q(iVar.f4377b);
            iVar.f4381f.q(iVar.f4380e);
        }
        float fD = iVar.f4384i + iVar.f4379d.d();
        iVar.f4384i = fD;
        hVar.f4372b = (fD - hVar.f4374d) / hVar.f4373c;
        bg bgVarB = lVar.b();
        if (bgVarB == null) {
            bg.j(iVar.f4378c, o(iVar.f4381f, hVar.f4375e, kVar.f4391a), bgVarA);
            if (t(gVar.f4365j) && !gVar.f4363h) {
                boolean z7 = gVar.f4360e;
                int[] iArr5 = f4397c;
                int iM = m(z7, iArr5[0]);
                float f8 = iVar.f4384i;
                bg bgVar6 = iVar.f4381f;
                bg bgVar7 = kVar.f4392b;
                bg.l(bgVar6, bgVar7);
                q(vVar, gVar, bgVarA, iM, f8, bgVar7, hVar);
                q(vVar, gVar, bgVarA, m(gVar.f4360e, iArr5[1]), iVar.f4384i, iVar.f4381f, hVar);
                float f9 = iVar.f4384i + 2.0f;
                bg.n(iVar.f4381f, bgVarA2);
                bg.l(bgVarA2, bgVarA2);
                int iM2 = m(gVar.f4360e, iArr5[2]);
                bg bgVar8 = iVar.f4381f;
                float f10 = -f9;
                bg bgVar9 = kVar.f4392b;
                bg.r(bgVarA2, bgVar8, bgVar9);
                q(vVar, gVar, bgVarA, iM2, f10, bgVar9, hVar);
                int iM3 = m(gVar.f4360e, iArr5[3]);
                bg bgVar10 = iVar.f4381f;
                bg bgVar11 = kVar.f4392b;
                bg.j(bgVarA2, bgVar10, bgVar11);
                q(vVar, gVar, bgVarA, iM3, f10, bgVar11, hVar);
                vVar.k();
            } else if (gVar.f4363h) {
                gVar.f4370o.d(2, iVar.f4378c);
                bg bgVar12 = iVar.f4378c;
                bg bgVar13 = iVar.f4377b;
                bg bgVar14 = kVar.f4392b;
                bg.r(bgVar12, bgVar13, bgVar14);
                if (gVar.f4367l) {
                    bgVar14.f3713b = a(bgVar14.f3713b);
                }
                bg bgVar15 = iVar.f4381f;
                bg.n(bgVar14, bgVar15);
                bg.m(bgVar15, bgVar15);
                bg.k(bgVar15, 255.0f, bgVar15);
                boolean z8 = bg.a(bg.f3712a, iVar.f4379d, bgVar14) > 0.0f;
                bg bgVar16 = iVar.f4380e;
                bg bgVar17 = iVar.f4381f;
                bg bgVar18 = iVar.f4377b;
                bg bgVarN = n(bgVar16, bgVar17);
                bg bgVarO = o(bgVarN, hVar.f4375e, kVar.f4391a);
                bg bgVar19 = kVar.f4394d;
                bg.j(bgVar18, bgVarO, bgVar19);
                r(vVar, gVar, bgVar19, iVar.f4380e, iVar.f4381f, bgVarN, iVar.f4384i, hVar, hVar, false, z8);
                vVar.k();
            } else {
                int[] iArr6 = f4397c;
                int i16 = iArr6[0];
                float f11 = iVar.f4384i;
                bg bgVar20 = iVar.f4381f;
                bg bgVar21 = kVar.f4392b;
                bg.l(bgVar20, bgVar21);
                q(vVar, gVar, bgVarA, i16, f11, bgVar21, hVar);
                q(vVar, gVar, bgVarA, iArr6[1], iVar.f4384i, iVar.f4381f, hVar);
                vVar.k();
            }
        } else {
            iVar.f4378c = bgVarB;
            u(vVar, gVar, hVar, iVar, kVar, fArr3, bgVarA, false);
            vVar.k();
        }
        biVarB.c(bgVarA);
        biVarB.c(bgVarA2);
    }

    static void f(int i7, int[] iArr, int i8, int i9, int i10, float[] fArr, int i11, int i12, int i13, int i14, int[] iArr2, int i15, float[] fArr2, int[] iArr3, boolean z6, float f7, int[] iArr4, int[] iArr5, v vVar) {
        e(new f(iArr, i7, i8, i9, i10, z6, iArr4, iArr5), fArr, i11, i12, i13, i14, iArr2, i15, fArr2, iArr3, z6, f7, vVar);
        vVar.j();
    }

    static void g(float[] fArr, float f7, float f8, int[] iArr, float[] fArr2, float[] fArr3, float[] fArr4, float f9, float f10, v vVar) {
        float[] fArr5 = fArr;
        int length = fArr5.length;
        if (length < 4) {
            return;
        }
        int i7 = length >> 1;
        int i8 = (iArr == null || iArr.length == 0) ? i7 : iArr[0];
        float f11 = fArr2[0] * f9;
        float f12 = fArr3[0] * f9;
        float f13 = fArr4[0] * f9;
        if (f11 > 0.0f) {
            bi biVarB = bi.b();
            bg bgVarA = biVarB.a();
            bg bgVarA2 = biVarB.a();
            bg bgVarA3 = biVarB.a();
            float f14 = f13 + f10;
            bgVarA.f3713b = a(fArr5[0] - f7);
            bgVarA.f3714c = fArr5[1] - f8;
            bgVarA2.f3713b = a(fArr5[2] - f7);
            bgVarA2.f3714c = fArr5[3] - f8;
            bg.r(bgVarA2, bgVarA, bgVarA3);
            bgVarA3.f3713b = a(bgVarA3.f3713b);
            float fD = bgVarA3.d();
            bg bgVarA4 = biVarB.a();
            bg bgVarA5 = biVarB.a();
            float f15 = f11;
            float f16 = f12;
            float f17 = f14;
            int i9 = 0;
            int i10 = 0;
            boolean z6 = false;
            float f18 = 0.0f;
            int i11 = 1;
            int i12 = i8;
            float f19 = fD;
            int i13 = 0;
            while (i13 < i7) {
                int i14 = i13;
                if (i9 >= 20) {
                    break;
                }
                float f20 = f17 - f10;
                float f21 = f20 - f18;
                float f22 = f18;
                float fD2 = f19;
                int i15 = i14;
                while (f21 > fD2) {
                    int i16 = i11 + 1;
                    if (i16 == i7) {
                        z6 = true;
                        int i17 = i11;
                        i11 = i16;
                        i15 = i17;
                        break;
                    }
                    bgVarA.q(bgVarA2);
                    int i18 = i16 + i16;
                    bgVarA2.f3713b = a(fArr5[i18] - f7);
                    bgVarA2.f3714c = fArr5[i18 + 1] - f8;
                    bg.r(bgVarA2, bgVarA, bgVarA3);
                    bgVarA3.f3713b = a(bgVarA3.f3713b);
                    f22 += fD2;
                    fD2 = bgVarA3.d();
                    f21 = f20 - f22;
                    i15 = i11;
                    i11 = i16;
                }
                if (z6) {
                    break;
                }
                bg.k(bgVarA3, f21 / fD2, bgVarA4);
                bg.j(bgVarA4, bgVarA, bgVarA4);
                bgVarA4.f3713b = a(bgVarA4.f3713b);
                bgVarA5.q(bgVarA3);
                float f23 = f15 / 2.0f;
                bg bgVar = bgVarA3;
                bi biVarB2 = bi.b();
                bg.m(bgVarA5, bgVarA5);
                bg.n(bgVarA5, bgVarA5);
                bg bgVarA6 = biVarB2.a();
                int i19 = i7;
                bg bgVarA7 = biVarB2.a();
                bg bgVar2 = bgVarA2;
                bg bgVarA8 = biVarB2.a();
                bg bgVar3 = bgVarA;
                bg bgVarA9 = biVarB2.a();
                int i20 = i15;
                float f24 = -f23;
                s(f24, f23, bgVarA5, bgVarA6);
                s(f24, f24, bgVarA5, bgVarA7);
                s(f23, f24, bgVarA5, bgVarA8);
                s(f23, f23, bgVarA5, bgVarA9);
                boolean z7 = !vVar.n(vVar.f4419f + 6);
                int i21 = i12;
                int i22 = i9;
                float f25 = f17;
                bg bgVar4 = bgVarA4;
                bg bgVar5 = bgVarA5;
                vVar.f(bgVarA6.f3713b + bgVarA4.f3713b, bgVarA6.f3714c + bgVarA4.f3714c, f25, 0, 1);
                vVar.f(bgVarA7.f3713b + bgVar4.f3713b, bgVarA7.f3714c + bgVar4.f3714c, f25, 0, 0);
                vVar.f(bgVarA8.f3713b + bgVar4.f3713b, bgVarA8.f3714c + bgVar4.f3714c, f25, 1, 0);
                vVar.f(bgVarA6.f3713b + bgVar4.f3713b, bgVarA6.f3714c + bgVar4.f3714c, f25, 0, 1);
                vVar.f(bgVarA8.f3713b + bgVar4.f3713b, bgVarA8.f3714c + bgVar4.f3714c, f25, 1, 0);
                vVar.f(bgVarA9.f3713b + bgVar4.f3713b, bgVarA9.f3714c + bgVar4.f3714c, f25, 1, 1);
                biVarB2.c(bgVarA6);
                biVarB2.c(bgVarA7);
                biVarB2.c(bgVarA8);
                biVarB2.c(bgVarA9);
                i9 = z7 ? i22 + 1 : i22;
                int i23 = i21;
                if (i20 >= i23) {
                    int i24 = i10 + 1;
                    i23 = (iArr == null || i24 >= iArr.length) ? i19 : iArr[i24];
                    if (i24 < fArr2.length) {
                        f15 = f9 * fArr2[i24];
                    }
                    if (i24 < fArr3.length) {
                        i10 = i24;
                        f16 = fArr3[i24] * f9;
                    } else {
                        i10 = i24;
                    }
                }
                i12 = i23;
                f17 += f15 + f16;
                bgVarA5 = bgVar5;
                i13 = i20;
                bgVarA4 = bgVar4;
                f19 = fD2;
                f18 = f22;
                i7 = i19;
                bgVarA2 = bgVar2;
                bgVarA = bgVar3;
                bgVarA3 = bgVar;
                fArr5 = fArr;
            }
            bg bgVar6 = bgVarA4;
            bg bgVar7 = bgVarA3;
            bg bgVar8 = bgVarA5;
            bg bgVar9 = bgVarA;
            bg bgVar10 = bgVarA2;
            vVar.j();
            biVarB.c(bgVar6);
            biVarB.c(bgVar8);
            biVarB.c(bgVar9);
            biVarB.c(bgVar10);
            biVarB.c(bgVar7);
        }
    }

    static void h(int[] iArr, int i7, int i8, int[] iArr2, float[] fArr, float[] fArr2, float[] fArr3, float f7, float f8, v vVar) {
        int length = iArr.length;
        if (length < 4) {
            return;
        }
        float[] fArr4 = new float[length];
        for (int i9 = 0; i9 < iArr.length; i9 += 2) {
            fArr4[i9] = iArr[i9] - i7;
            int i10 = i9 + 1;
            fArr4[i10] = iArr[i10] - i8;
        }
        g(fArr4, 0.0f, 0.0f, iArr2, fArr, fArr2, fArr3, f7, f8, vVar);
    }

    static void i(int i7, int i8, float[] fArr, v vVar) {
        j jVarD = d(fArr);
        int i9 = jVarD.f4389a;
        int i10 = jVarD.f4390b;
        byte[] bArrO = vVar.o(i7);
        vVar.m(i8, bArrO);
        byte[] bArr = vVar.f4417d;
        bArr[0] = (byte) i9;
        bArr[1] = (byte) (i9 >>> 8);
        bArr[2] = (byte) (i9 >>> 16);
        bArr[3] = (byte) (i9 >> 24);
        bArr[4] = (byte) i10;
        bArr[5] = (byte) (i10 >>> 8);
        bArr[6] = (byte) (i10 >>> 16);
        bArr[7] = (byte) (i10 >> 24);
        int i11 = vVar.f4418e;
        while (i11 < bArrO.length) {
            byte[] bArr2 = vVar.f4417d;
            bArrO[i11] = bArr2[0];
            bArrO[i11 + 1] = bArr2[1];
            bArrO[i11 + 2] = bArr2[2];
            bArrO[i11 + 3] = bArr2[3];
            bArrO[i11 + 4] = bArr2[4];
            bArrO[i11 + 5] = bArr2[5];
            bArrO[i11 + 6] = bArr2[6];
            bArrO[i11 + 7] = bArr2[7];
            i11 += vVar.f4416c;
        }
        vVar.i(bArrO);
    }

    private static float j(bg bgVar, bg bgVar2) {
        return (float) Math.atan2(bg.a(bg.f3712a, bgVar, bgVar2), bgVar.c(bgVar2));
    }

    private static float k(bg bgVar, bg bgVar2, bg bgVar3, bg bgVar4, bg bgVar5) {
        bg.r(bgVar2, bgVar, bgVar4);
        bg.r(bgVar3, bgVar, bgVar5);
        return bgVar5.c(bgVar4) / bgVar4.c(bgVar4);
    }

    private static int l(v vVar, g gVar, h hVar, int i7) {
        int i8;
        int i9;
        int i10;
        int i11 = i7 << 24;
        if (vVar.f4415b) {
            int i12 = i11 & ViewCompat.MEASURED_STATE_MASK;
            int i13 = gVar.f4361f;
            float f7 = hVar.f4372b * 255.0f;
            i10 = hVar.f4371a & 255;
            i8 = i12 | ((i13 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
            i9 = 16711680 & (((int) f7) << 16);
        } else {
            i8 = i11 & ViewCompat.MEASURED_STATE_MASK;
            i9 = gVar.f4362g;
            i10 = hVar.f4371a & 255;
        }
        return i8 | i9 | i10;
    }

    private static int m(boolean z6, int i7) {
        return z6 ? i7 : i7 + 8;
    }

    private static bg n(bg bgVar, bg bgVar2) {
        bg bgVar3 = new bg();
        bg.j(bgVar, bgVar2, bgVar3);
        double dAbs = Math.abs(255.0d / Math.cos(j(bgVar, bgVar2) / 2.0f));
        bg.m(bgVar3, bgVar3);
        bg.k(bgVar3, (float) dAbs, bgVar3);
        return bgVar3;
    }

    private static bg o(bg bgVar, float f7, bg bgVar2) {
        if (f7 == 0.0f) {
            bgVar2.p(0.0f, 0.0f);
            return bgVar2;
        }
        float fD = bgVar.d();
        if (fD == 0.0f) {
            bgVar2.q(bgVar);
            return bgVar2;
        }
        bg.k(bgVar, f7 / fD, bgVar2);
        return bgVar2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0071 A[LOOP:0: B:18:0x006e->B:20:0x0071, LOOP_END] */
    private static void p(v vVar, g gVar, bg bgVar, float f7, h hVar, bg bgVar2, bg bgVar3, int i7) {
        bg[] bgVarArr;
        int iAbs;
        bg[] bgVarArr2;
        int i8;
        int i9 = gVar.f4366k;
        if (i9 != 0) {
            float fJ = j(bgVar2, bgVar3);
            if (i9 != 1) {
                if (i9 != 2 || (iAbs = (int) (((double) (Math.abs(fJ) * 10.0f)) / 3.141592653589793d)) <= 0) {
                    bgVarArr = new bg[0];
                }
                for (bg bgVar4 : bgVarArr2) {
                    q(vVar, gVar, bgVar, i7, f7, bgVar4, hVar);
                    q(vVar, gVar, bgVar, f4399e[2], f7, bg.f3712a, hVar);
                }
            }
            iAbs = 2;
            bg[] bgVarArr3 = new bg[iAbs - 1];
            for (int i10 = 1; i10 < iAbs; i10++) {
                bg bgVar5 = new bg();
                double d7 = (i10 * fJ) / iAbs;
                double dCos = ((double) bgVar2.f3713b) * Math.cos(d7);
                double d8 = bgVar2.f3714c;
                bgVar5.f3713b = (float) (dCos - (Math.sin(d7) * d8));
                bgVar5.f3714c = (float) ((((double) bgVar2.f3713b) * Math.sin(d7)) + (d8 * Math.cos(d7)));
                bgVarArr3[i10 - 1] = bgVar5;
            }
            bgVarArr2 = bgVarArr3;
            while (i8 < bgVarArr2.length) {
                q(vVar, gVar, bgVar, i7, f7, bgVar4, hVar);
                q(vVar, gVar, bgVar, f4399e[2], f7, bg.f3712a, hVar);
            }
        }
        bgVarArr = new bg[0];
        bgVarArr2 = bgVarArr;
        while (i8 < bgVarArr2.length) {
            q(vVar, gVar, bgVar, i7, f7, bgVar4, hVar);
            q(vVar, gVar, bgVar, f4399e[2], f7, bg.f3712a, hVar);
        }
    }

    private static void q(v vVar, g gVar, bg bgVar, int i7, float f7, bg bgVar2, h hVar) {
        j jVar = gVar.f4359d;
        if (gVar.f4360e) {
            int iL = l(vVar, gVar, hVar, i7);
            float f8 = vVar.f4421h * f7;
            double d7 = f8 >= 0.0f ? 1.0d : -1.0d;
            int iMin = ((int) Math.min(65535.0d, ((d7 * Math.min(((double) f8) * d7, 131068.0d)) + 131068.0d) * 0.25d)) | ((b(bgVar2.f3713b) << 16) & 16711680) | ((b(bgVar2.f3714c) << 24) & ViewCompat.MEASURED_STATE_MASK);
            if (jVar == null) {
                vVar.d(vVar.f4422i, bgVar.f3713b, bgVar.f3714c, 0.0f);
                vVar.f4422i.putInt(iL);
                vVar.f4422i.putInt(iMin);
                vVar.f4419f++;
                return;
            }
            vVar.d(vVar.f4422i, bgVar.f3713b, bgVar.f3714c, 0.0f);
            vVar.f4422i.putInt(iL);
            vVar.f4422i.putInt(iMin);
            vVar.f4422i.putInt(jVar.f4389a);
            vVar.f4422i.putInt(jVar.f4390b);
            vVar.f4419f++;
            return;
        }
        int iL2 = l(vVar, gVar, hVar, i7);
        int iC = c(bgVar2.f3713b);
        int iC2 = c(bgVar2.f3714c);
        int i8 = (iC >> 8) | ((iC2 << 8) & 16711680) | ((iC2 << 24) & ViewCompat.MEASURED_STATE_MASK) | (65280 & (iC << 8));
        if (jVar == null) {
            vVar.d(vVar.f4422i, bgVar.f3713b, bgVar.f3714c, f7);
            vVar.f4422i.putInt(iL2);
            vVar.f4422i.putInt(i8);
            vVar.f4419f++;
            return;
        }
        vVar.d(vVar.f4422i, bgVar.f3713b, bgVar.f3714c, f7);
        vVar.f4422i.putInt(iL2);
        vVar.f4422i.putInt(i8);
        vVar.f4422i.putInt(jVar.f4389a);
        vVar.f4422i.putInt(jVar.f4390b);
        vVar.f4419f++;
    }

    private static void r(v vVar, g gVar, bg bgVar, bg bgVar2, bg bgVar3, bg bgVar4, float f7, h hVar, h hVar2, boolean z6, boolean z7) {
        bg bgVar5;
        bg bgVar6;
        bg bgVar7;
        bg bgVar8;
        bg bgVar9;
        bg bgVar10;
        bg bgVar11;
        bi biVarB = bi.b();
        bg bgVarA = biVarB.a();
        bgVarA.q(bgVar2);
        bg.l(bgVarA, bgVarA);
        bg bgVarA2 = biVarB.a();
        bgVarA2.q(bgVar2);
        bg bgVarA3 = biVarB.a();
        bgVarA3.p(0.0f, 0.0f);
        bg bgVarA4 = biVarB.a();
        bgVarA4.q(bgVar3);
        bg.l(bgVarA4, bgVarA4);
        bg bgVarA5 = biVarB.a();
        bgVarA5.q(bgVar3);
        bg bgVarA6 = biVarB.a();
        bgVarA6.q(bgVar4);
        bg.l(bgVarA6, bgVarA6);
        bg bgVarA7 = biVarB.a();
        bgVarA7.q(bgVar4);
        if (z7) {
            int[] iArr = f4399e;
            bgVar5 = bgVarA7;
            bgVar6 = bgVarA6;
            q(vVar, gVar, bgVar, iArr[0], f7, bgVarA, hVar);
            q(vVar, gVar, bgVar, iArr[1], f7, bgVarA2, hVar);
            q(vVar, gVar, bgVar, iArr[0], f7, bgVarA, hVar);
            q(vVar, gVar, bgVar, iArr[2], f7, bgVarA3, hVar);
            bg bgVar12 = new bg();
            bg.l(bgVar2, bgVar12);
            bg bgVar13 = new bg();
            bg.l(bgVar3, bgVar13);
            p(vVar, gVar, bgVar, f7, hVar, bgVar12, bgVar13, iArr[0]);
            q(vVar, gVar, bgVar, iArr[3], f7, bgVarA4, hVar);
            q(vVar, gVar, bgVar, iArr[4], f7, bgVarA5, hVar);
            if (z6) {
                q(vVar, gVar, bgVar, iArr[3], f7, bgVarA4, hVar2);
                q(vVar, gVar, bgVar, iArr[4], f7, bgVarA5, hVar2);
            }
            bgVar9 = bgVarA3;
            bgVar10 = bgVarA4;
            bgVar8 = bgVarA2;
            bgVar11 = bgVarA5;
            bgVar7 = bgVarA;
        } else {
            bgVar5 = bgVarA7;
            bgVar6 = bgVarA6;
            int[] iArr2 = f4399e;
            q(vVar, gVar, bgVar, iArr2[0], f7, bgVarA, hVar);
            q(vVar, gVar, bgVar, iArr2[1], f7, bgVarA2, hVar);
            q(vVar, gVar, bgVar, iArr2[2], f7, bgVarA3, hVar);
            p(vVar, gVar, bgVar, f7, hVar, bgVar2, bgVar3, iArr2[4]);
            bgVar7 = bgVarA;
            bgVar8 = bgVarA2;
            bgVar9 = bgVarA3;
            bgVar10 = bgVarA4;
            bgVar11 = bgVarA5;
            q(vVar, gVar, bgVar, iArr2[4], f7, bgVarA5, hVar);
            q(vVar, gVar, bgVar, iArr2[3], f7, bgVar10, hVar);
            q(vVar, gVar, bgVar, iArr2[4], f7, bgVar11, hVar);
            if (z6) {
                q(vVar, gVar, bgVar, iArr2[3], f7, bgVar10, hVar2);
                q(vVar, gVar, bgVar, iArr2[4], f7, bgVar11, hVar2);
            }
        }
        biVarB.c(bgVar7);
        biVarB.c(bgVar8);
        biVarB.c(bgVar9);
        biVarB.c(bgVar10);
        biVarB.c(bgVar11);
        biVarB.c(bgVar6);
        biVarB.c(bgVar5);
    }

    private static void s(float f7, float f8, bg bgVar, bg bgVar2) {
        bgVar2.p(f7, f8);
        bg.g(bgVar2, bgVar, bgVar2);
    }

    private static boolean t(int i7) {
        return i7 == 2 || i7 == 1 || i7 == 4;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0157  */
    /* JADX WARN: Code duplicated, block: B:36:0x0171  */
    /* JADX WARN: Code duplicated, block: B:38:0x017b  */
    /* JADX WARN: Code duplicated, block: B:39:0x017e  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x0206  */
    private static void u(v vVar, g gVar, h hVar, i iVar, k kVar, float[] fArr, bg bgVar, boolean z6) {
        h hVar2;
        bg bgVar2;
        bg bgVarN;
        float f7;
        bg bgVar3;
        bg bgVar4;
        int i7;
        int[] iArr;
        int i8;
        bg bgVar5;
        int i9 = iVar.f4387l;
        int i10 = iVar.f4385j;
        float f8 = fArr[i9];
        iVar.f4384i = f8;
        hVar.f4372b = (f8 - hVar.f4374d) / hVar.f4373c;
        bg.r(iVar.f4378c, iVar.f4377b, iVar.f4382g);
        if (gVar.f4367l) {
            bg bgVar6 = iVar.f4382g;
            bgVar6.f3713b = a(bgVar6.f3713b);
        }
        boolean z7 = true;
        boolean z8 = i9 >= i10;
        bg bgVar7 = iVar.f4382g;
        bg bgVar8 = iVar.f4381f;
        bg.n(bgVar7, bgVar8);
        bg.m(bgVar8, bgVar8);
        bg.k(bgVar8, 255.0f, bgVar8);
        boolean z9 = bg.a(bg.f3712a, iVar.f4379d, iVar.f4382g) > 0.0f;
        bg.j(iVar.f4380e, iVar.f4381f, iVar.f4383h);
        float fC = iVar.f4381f.c(iVar.f4383h);
        if (fC <= 1.0f || iVar.f4379d.c(iVar.f4382g) < 0.0f) {
            hVar2 = new h(hVar);
            bg bgVar9 = iVar.f4377b;
            bg bgVarO = o(iVar.f4383h, hVar.f4375e, kVar.f4391a);
            bgVar2 = kVar.f4392b;
            bg.j(bgVar9, bgVarO, bgVar2);
            if (z8) {
                i7 = iVar.f4386k + 1;
                iVar.f4386k = i7;
                iArr = gVar.f4356a;
                if (i7 < iArr.length) {
                    i8 = iArr[i7];
                } else {
                    i8 = gVar.f4369n;
                }
                iVar.f4385j = i8;
                hVar.f4375e = gVar.f4358c[i7];
                hVar.f4371a = gVar.f4357b[i7];
                hVar.f4372b = 0.0f;
                float f9 = fArr[Math.min(fArr.length - 1, i8)];
                float f10 = fArr[iVar.f4387l];
                hVar.f4373c = f9 - f10;
                hVar.f4374d = f10;
            } else {
                z7 = false;
            }
            bgVarN = n(iVar.f4380e, iVar.f4381f);
            iVar.f4383h = bgVarN;
            if (z6) {
                bg bgVar10 = iVar.f4381f;
                f7 = iVar.f4384i;
                bgVar3 = new bg(bgVar10);
                bg.l(bgVar3, bgVar3);
                bgVar4 = new bg(bgVar10);
                bg bgVar11 = new bg(bgVarN);
                bg.l(bgVar11, bgVar11);
                new bg(bgVarN);
                if (z9) {
                    int[] iArr2 = f4399e;
                    q(vVar, gVar, bgVar2, iArr2[3], f7, bgVar3, hVar);
                    vVar.k();
                    q(vVar, gVar, bgVar2, iArr2[4], f7, bgVar4, hVar);
                } else {
                    int[] iArr3 = f4399e;
                    q(vVar, gVar, bgVar2, iArr3[3], f7, bgVar3, hVar);
                    vVar.k();
                    q(vVar, gVar, bgVar2, iArr3[4], f7, bgVar4, hVar);
                }
            } else {
                r(vVar, gVar, bgVar2, iVar.f4380e, iVar.f4381f, bgVarN, iVar.f4384i, hVar2, hVar, z7, z9);
            }
        } else {
            bg bgVar12 = iVar.f4383h;
            bg.k(bgVar12, 65025.0f / fC, bgVar12);
            if (z9) {
                bg bgVar13 = iVar.f4377b;
                bg bgVar14 = iVar.f4383h;
                bgVar5 = kVar.f4394d;
                bg.j(bgVar13, bgVar14, bgVar5);
            } else {
                bg bgVar15 = iVar.f4377b;
                bg bgVar16 = iVar.f4383h;
                bgVar5 = kVar.f4394d;
                bg.r(bgVar15, bgVar16, bgVar5);
            }
            if (gVar.f4368m || k(iVar.f4377b, iVar.f4376a, bgVar5, kVar.f4392b, kVar.f4393c) >= 0.5f || k(iVar.f4377b, iVar.f4378c, bgVar5, kVar.f4392b, kVar.f4393c) >= 0.5f) {
                hVar2 = new h(hVar);
                bg bgVar17 = iVar.f4377b;
                bg bgVarO2 = o(iVar.f4383h, hVar.f4375e, kVar.f4391a);
                bgVar2 = kVar.f4392b;
                bg.j(bgVar17, bgVarO2, bgVar2);
                if (z8) {
                    i7 = iVar.f4386k + 1;
                    iVar.f4386k = i7;
                    iArr = gVar.f4356a;
                    if (i7 < iArr.length) {
                        i8 = iArr[i7];
                    } else {
                        i8 = gVar.f4369n;
                    }
                    iVar.f4385j = i8;
                    hVar.f4375e = gVar.f4358c[i7];
                    hVar.f4371a = gVar.f4357b[i7];
                    hVar.f4372b = 0.0f;
                    float f11 = fArr[Math.min(fArr.length - 1, i8)];
                    float f12 = fArr[iVar.f4387l];
                    hVar.f4373c = f11 - f12;
                    hVar.f4374d = f12;
                } else {
                    z7 = false;
                }
                bgVarN = n(iVar.f4380e, iVar.f4381f);
                iVar.f4383h = bgVarN;
                if (z6) {
                    bg bgVar18 = iVar.f4381f;
                    f7 = iVar.f4384i;
                    bgVar3 = new bg(bgVar18);
                    bg.l(bgVar3, bgVar3);
                    bgVar4 = new bg(bgVar18);
                    bg bgVar19 = new bg(bgVarN);
                    bg.l(bgVar19, bgVar19);
                    new bg(bgVarN);
                    if (z9) {
                        int[] iArr4 = f4399e;
                        q(vVar, gVar, bgVar2, iArr4[3], f7, bgVar3, hVar);
                        vVar.k();
                        q(vVar, gVar, bgVar2, iArr4[4], f7, bgVar4, hVar);
                    } else {
                        int[] iArr5 = f4399e;
                        q(vVar, gVar, bgVar2, iArr5[3], f7, bgVar3, hVar);
                        vVar.k();
                        q(vVar, gVar, bgVar2, iArr5[4], f7, bgVar4, hVar);
                    }
                } else {
                    r(vVar, gVar, bgVar2, iVar.f4380e, iVar.f4381f, bgVarN, iVar.f4384i, hVar2, hVar, z7, z9);
                }
            } else {
                bg.j(iVar.f4377b, o(iVar.f4383h, hVar.f4375e, kVar.f4391a), bgVar);
                int[] iArr6 = f4398d;
                int i11 = iArr6[0];
                float f13 = iVar.f4384i;
                bg bgVar20 = iVar.f4383h;
                bg bgVar21 = kVar.f4392b;
                bg.l(bgVar20, bgVar21);
                q(vVar, gVar, bgVar, i11, f13, bgVar21, hVar);
                q(vVar, gVar, bgVar, iArr6[1], iVar.f4384i, iVar.f4383h, hVar);
                if (z8) {
                    int i12 = iVar.f4386k + 1;
                    iVar.f4386k = i12;
                    int[] iArr7 = gVar.f4356a;
                    int i13 = i12 < iArr7.length ? iArr7[i12] : gVar.f4369n;
                    iVar.f4385j = i13;
                    float f14 = gVar.f4358c[i12];
                    hVar.f4375e = f14;
                    hVar.f4371a = gVar.f4357b[i12];
                    hVar.f4372b = 0.0f;
                    float f15 = fArr[Math.min(fArr.length - 1, i13)];
                    float f16 = fArr[iVar.f4387l];
                    hVar.f4373c = f15 - f16;
                    hVar.f4374d = f16;
                    bg.j(iVar.f4377b, o(iVar.f4383h, f14, kVar.f4391a), bgVar);
                    int i14 = iArr6[0];
                    float f17 = iVar.f4384i;
                    bg bgVar22 = iVar.f4383h;
                    bg bgVar23 = kVar.f4392b;
                    bg.l(bgVar22, bgVar23);
                    q(vVar, gVar, bgVar, i14, f17, bgVar23, hVar);
                    q(vVar, gVar, bgVar, iArr6[1], iVar.f4384i, iVar.f4383h, hVar);
                }
            }
        }
        iVar.f4380e.q(iVar.f4381f);
        iVar.f4379d.q(iVar.f4382g);
        iVar.f4376a.q(iVar.f4377b);
        iVar.f4377b.q(iVar.f4378c);
    }
}
