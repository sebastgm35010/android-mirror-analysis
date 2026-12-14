package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class Oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0654y f44126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.huawei.hms.scankit.aiscan.common.A f44127b;

    public Oa(C0654y c0654y) {
        this.f44126a = c0654y;
    }

    private static com.huawei.hms.scankit.aiscan.common.q a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, com.huawei.hms.scankit.aiscan.common.z zVar3, com.huawei.hms.scankit.aiscan.common.z zVar4, com.huawei.hms.scankit.aiscan.common.z zVar5, int i7) {
        float fB;
        float fC;
        float fB2;
        float fC2;
        float f7 = i7 - 3.5f;
        if (zVar4 != null) {
            float fB3 = zVar4.b();
            fB = fB3;
            fC = zVar4.c();
            fB2 = zVar5.b();
            fC2 = zVar5.c();
        } else {
            fB = (zVar2.b() - zVar.b()) + zVar3.b();
            fC = (zVar2.c() - zVar.c()) + zVar3.c();
            fB2 = f7;
            fC2 = fB2;
        }
        return com.huawei.hms.scankit.aiscan.common.q.a(3.5f, 3.5f, f7, 3.5f, fB2, fC2, 3.5f, f7, zVar.b(), zVar.c(), zVar2.b(), zVar2.c(), fB, fC, zVar3.b(), zVar3.c());
    }

    private float b(int i7, int i8, int i9, int i10) {
        float fD;
        float fB;
        float fA = a(i7, i8, i9, i10);
        int iD = i7 - (i9 - i7);
        int iB = 0;
        if (iD < 0) {
            fD = i7 / (i7 - iD);
            iD = 0;
        } else if (iD >= this.f44126a.d()) {
            fD = ((this.f44126a.d() - 1) - i7) / (iD - i7);
            iD = this.f44126a.d() - 1;
        } else {
            fD = 1.0f;
        }
        float f7 = i8;
        int i11 = (int) (f7 - ((i10 - i8) * fD));
        if (i11 < 0) {
            fB = f7 / (i8 - i11);
        } else if (i11 >= this.f44126a.b()) {
            fB = ((this.f44126a.b() - 1) - i8) / (i11 - i8);
            iB = this.f44126a.b() - 1;
        } else {
            iB = i11;
            fB = 1.0f;
        }
        float fA2 = a(i7, i8, (int) (i7 + ((iD - i7) * fB)), iB);
        if (Math.max(fA, fA2) > ((double) Math.min(fA, fA2)) * 1.5d) {
            return Float.NaN;
        }
        return (fA + fA2) - 1.0f;
    }

    private static C0654y a(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.q qVar, int i7) throws C0546a {
        return com.huawei.hms.scankit.aiscan.common.j.a().a(c0654y, i7, i7, qVar, true);
    }

    private static int a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, com.huawei.hms.scankit.aiscan.common.z zVar3, float f7) throws C0546a {
        int iA;
        try {
            iA = ((com.huawei.hms.scankit.aiscan.common.n.a(com.huawei.hms.scankit.aiscan.common.z.a(zVar, zVar2) / f7) + com.huawei.hms.scankit.aiscan.common.n.a(com.huawei.hms.scankit.aiscan.common.z.a(zVar, zVar3) / f7)) / 2) + 7;
            int i7 = iA & 3;
            if (i7 != 0) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        return iA;
                    }
                    throw C0546a.a();
                }
                return iA - 1;
            }
        } catch (C0546a unused) {
            int iA2 = (((int) (com.huawei.hms.scankit.aiscan.common.z.a(zVar, zVar2) / f7)) + ((int) (com.huawei.hms.scankit.aiscan.common.z.a(zVar, zVar3) / f7))) / 2;
            iA = iA2 + 7;
            int i8 = iA & 3;
            if (i8 != 0) {
                if (i8 != 2) {
                    return i8 != 3 ? iA : iA2 + 9;
                }
            }
            return iA + 1;
        }
        return iA + 1;
    }

    public final com.huawei.hms.scankit.aiscan.common.g a(Map<EnumC0549d, ?> map) throws C0546a {
        this.f44127b = map == null ? null : (com.huawei.hms.scankit.aiscan.common.A) map.get(EnumC0549d.f43722h);
        return a(new Sa(this.f44126a, this.f44127b).a());
    }

    protected final com.huawei.hms.scankit.aiscan.common.g a(Ta ta) throws C0546a {
        Qa qaB = ta.b();
        Qa qaC = ta.c();
        Qa qaA = ta.a();
        try {
            float fA = a(qaB, qaC, qaA);
            if (fA >= 1.0f) {
                return a(qaB, qaC, qaA, fA);
            }
            throw C0546a.a();
        } catch (C0546a unused) {
            float fE = ((qaB.e() + qaC.e()) + qaA.e()) / 3.0f;
            if (fE >= 1.0f) {
                return a(qaB, qaC, qaA, fE);
            }
            throw C0546a.a();
        }
    }

    private com.huawei.hms.scankit.aiscan.common.g a(Qa qa, Qa qa2, Qa qa3, float f7) throws C0546a {
        C0655ya[] c0655yaArr;
        C0655ya[] c0655yaArr2;
        C0655ya[] c0655yaArr3;
        int i7;
        int iA;
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr;
        int iA2 = a((com.huawei.hms.scankit.aiscan.common.z) qa, (com.huawei.hms.scankit.aiscan.common.z) qa2, (com.huawei.hms.scankit.aiscan.common.z) qa3, f7);
        _a.f44308s.push(Integer.valueOf(iA2));
        Ya yaB = Ya.b(iA2);
        if (_a.f44304o && _a.f44292c) {
            return a(qa, qa2, qa3, f7, iA2);
        }
        int iC = yaB.c() - 7;
        int length = yaB.b().length;
        int i8 = length * length;
        C0655ya[] c0655yaArr4 = new C0655ya[i8];
        C0655ya[] c0655yaArr5 = new C0655ya[i8];
        C0655ya[] c0655yaArr6 = new C0655ya[2];
        if (yaB.b().length > 0) {
            c0655yaArr = c0655yaArr6;
            c0655yaArr2 = c0655yaArr5;
            c0655yaArr3 = c0655yaArr4;
            i7 = length;
            iA = a(qa, qa2, qa3, f7, iA2, yaB, c0655yaArr3, c0655yaArr2, i7, iC, c0655yaArr);
        } else {
            c0655yaArr = c0655yaArr6;
            c0655yaArr2 = c0655yaArr5;
            c0655yaArr3 = c0655yaArr4;
            i7 = length;
            iA = 0;
        }
        C0655ya c0655ya = c0655yaArr[0];
        com.huawei.hms.scankit.aiscan.common.q qVarA = a(qa, qa2, qa3, c0655ya, c0655yaArr[1], iA2);
        if (_a.f44301l && _a.f44298i) {
            a(qVarA, i7, iA2, qa, qa2, qa3, c0655yaArr3, iA, c0655yaArr2);
        }
        C0654y c0654yA = a(this.f44126a, qVarA, iA2);
        if (c0655ya == null) {
            zVarArr = new com.huawei.hms.scankit.aiscan.common.z[]{qa3, qa, qa2};
        } else {
            zVarArr = new com.huawei.hms.scankit.aiscan.common.z[]{qa3, qa, qa2, c0655ya};
        }
        float f8 = iA2;
        float[] fArr = {0.0f, 0.0f, f8, 0.0f, f8, f8, 0.0f, f8};
        qVarA.a(fArr);
        return new com.huawei.hms.scankit.aiscan.common.g(c0654yA, zVarArr, new com.huawei.hms.scankit.aiscan.common.z[]{a(new com.huawei.hms.scankit.aiscan.common.z(fArr[6], fArr[7])), a(new com.huawei.hms.scankit.aiscan.common.z(fArr[0], fArr[1], qa.d())), a(new com.huawei.hms.scankit.aiscan.common.z(fArr[r9], fArr[r10], qa2.d())), a(new com.huawei.hms.scankit.aiscan.common.z(fArr[4], fArr[5], qa3.d()))}, f7);
    }

    private int a(Qa qa, Qa qa2, Qa qa3, float f7, int i7, Ya ya, C0655ya[] c0655yaArr, C0655ya[] c0655yaArr2, int i8, int i9, C0655ya[] c0655yaArr3) {
        int i10;
        int i11;
        float fB = (qa2.b() - qa.b()) + qa3.b();
        float fC = (qa2.c() - qa.c()) + qa3.c();
        float f8 = i9;
        float f9 = 3.0f / f8;
        float f10 = 1.0f - f9;
        int iB = (int) (qa.b() + ((fB - qa.b()) * f10));
        int iC = (int) (qa.c() + (f10 * (fC - qa.c())));
        if (_a.f44307r[0] && i9 == 22) {
            i11 = 8;
            i10 = 2;
        } else {
            i10 = 4;
            i11 = 16;
        }
        for (int i12 = i10; i12 <= i11; i12 <<= 1) {
            try {
                c0655yaArr3[0] = a(f7, iB, iC, i12);
                break;
            } catch (C0546a unused) {
            }
        }
        float f11 = i7 - 6.5f;
        c0655yaArr3[1] = new C0655ya(f11, f11, qa3.e());
        C0655ya c0655ya = c0655yaArr3[0];
        if (c0655ya != null && com.huawei.hms.scankit.aiscan.common.n.a(iB, iC, c0655ya.b(), c0655yaArr3[0].c()) > f7 * 4.0f) {
            c0655yaArr3[0] = null;
        }
        if (c0655yaArr3[0] == null && i8 > 2) {
            int i13 = i8 - 2;
            c0655yaArr3[1] = new C0655ya(ya.b()[i13] + 0.5f, f11, qa3.e());
            int iC2 = (int) (qa3.c() - (f9 * (qa3.c() - qa.c())));
            int iB2 = (int) ((((ya.b()[i13] - 3.0f) / f8) * (qa2.b() - qa.b())) + qa3.b());
            while (i10 <= i11) {
                try {
                    c0655yaArr3[0] = a(f7, iB2, iC2, i10);
                    break;
                } catch (C0546a unused2) {
                    i10 <<= 1;
                }
            }
            C0655ya c0655ya2 = c0655yaArr3[0];
            if (c0655ya2 != null && com.huawei.hms.scankit.aiscan.common.n.a(iB2, iC2, c0655ya2.b(), c0655yaArr3[0].c()) > f7 * 4.0f) {
                c0655yaArr3[0] = null;
            }
        }
        if (_a.f44301l && _a.f44298i) {
            return a(ya, i9, qa2, qa, qa3, f7, i8, 0, c0655yaArr, c0655yaArr2);
        }
        return 0;
    }

    private int a(Ya ya, int i7, Qa qa, Qa qa2, Qa qa3, float f7, int i8, int i9, C0655ya[] c0655yaArr, C0655ya[] c0655yaArr2) {
        int i10;
        int i11;
        int i12;
        float f8;
        int i13 = i9;
        int i14 = 0;
        while (i14 < i8) {
            if (i14 == 0) {
                i10 = i8 - 1;
                i11 = 1;
            } else {
                i10 = i8;
                i11 = 0;
            }
            int i15 = i14 != i8 + (-1) ? i11 : 1;
            float f9 = 3.0f;
            float f10 = i7;
            float fB = (((ya.b()[i14] - 3.0f) * (qa.b() - qa2.b())) / f10) + qa2.b();
            float fC = (((ya.b()[i14] - 3.0f) * (qa.c() - qa2.c())) / f10) + qa2.c();
            while (i15 < i10) {
                int iC = (int) (fC - (((ya.b()[i15] - f9) * (qa2.c() - qa3.c())) / f10));
                int iB = (int) (fB - (((ya.b()[i15] - f9) * (qa2.b() - qa3.b())) / f10));
                int i16 = 4;
                int i17 = 4;
                while (true) {
                    if (i17 > i16) {
                        i12 = i10;
                        f8 = fB;
                        break;
                    }
                    int i18 = (i14 * i8) + i15;
                    try {
                        c0655yaArr[i18] = a(f7, iB, iC, i17);
                        i12 = i10;
                        try {
                            f8 = fB;
                            try {
                                c0655yaArr2[i18] = new C0655ya(ya.b()[i14] + 0.5f, ya.b()[i15] + 0.5f, qa3.e());
                                i13++;
                                break;
                            } catch (C0546a unused) {
                                continue;
                                i17 <<= 1;
                                i8 = i8;
                                fB = f8;
                                i10 = i12;
                                i16 = 4;
                            }
                        } catch (C0546a unused2) {
                            f8 = fB;
                        }
                    } catch (C0546a unused3) {
                        i12 = i10;
                    }
                    i17 <<= 1;
                    i8 = i8;
                    fB = f8;
                    i10 = i12;
                    i16 = 4;
                }
                i15++;
                i8 = i8;
                fB = f8;
                i10 = i12;
                f9 = 3.0f;
            }
            i14++;
        }
        return i13;
    }

    private void a(com.huawei.hms.scankit.aiscan.common.q qVar, int i7, int i8, Qa qa, Qa qa2, Qa qa3, C0655ya[] c0655yaArr, int i9, C0655ya[] c0655yaArr2) {
        int i10 = i9 + 3;
        int i11 = i10 * 2;
        float[] fArr = new float[i11];
        float[] fArr2 = new float[i11];
        fArr[0] = qa.b();
        fArr[1] = qa.c();
        fArr[2] = qa2.b();
        fArr[3] = qa2.c();
        fArr[4] = qa3.b();
        fArr[5] = qa3.c();
        fArr2[0] = 3.5f;
        fArr2[1] = 3.5f;
        float f7 = i8 - 3.5f;
        fArr2[2] = f7;
        fArr2[3] = 3.5f;
        fArr2[4] = 3.5f;
        fArr2[5] = f7;
        int i12 = 6;
        int i13 = 6;
        for (int i14 = 0; i14 < i7 * i7; i14++) {
            C0655ya c0655ya = c0655yaArr[i14];
            if (c0655ya != null) {
                int i15 = i12 + 1;
                fArr[i12] = c0655ya.b();
                i12 += 2;
                fArr[i15] = c0655yaArr[i14].c();
                int i16 = i13 + 1;
                fArr2[i13] = c0655yaArr2[i14].b();
                i13 += 2;
                fArr2[i16] = c0655yaArr2[i14].c();
            }
        }
        float[] fArrQuadFitting = LoadOpencvJNIUtil.QuadFitting(fArr2, i10, fArr);
        if (fArrQuadFitting.length != 0) {
            qVar.a(fArrQuadFitting[0], fArrQuadFitting[1], fArrQuadFitting[2], fArrQuadFitting[3], fArrQuadFitting[4], fArrQuadFitting[5], fArrQuadFitting[6], fArrQuadFitting[7], fArrQuadFitting[8], fArrQuadFitting[9], fArrQuadFitting[10], fArrQuadFitting[11], fArrQuadFitting[12], fArrQuadFitting[13]);
        }
    }

    private com.huawei.hms.scankit.aiscan.common.g a(Qa qa, Qa qa2, Qa qa3, float f7, int i7) {
        C0654y c0654y = new C0654y(i7, i7);
        float f8 = i7;
        float fB = this.f44126a.b() / f8;
        for (int i8 = 0; i8 < i7; i8++) {
            for (int i9 = 0; i9 < i7; i9++) {
                double d7 = ((double) fB) * 0.5d;
                int i10 = (int) (((double) (i9 * fB)) + d7);
                int i11 = (int) (((double) (i8 * fB)) + d7);
                if (i10 >= -1 && i10 <= this.f44126a.d() && i11 >= -1 && i11 <= this.f44126a.b()) {
                    if (this.f44126a.b(i10, i11)) {
                        c0654y.c(i9, i8);
                    }
                } else {
                    c0654y.c(i9, i8);
                }
            }
        }
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr = {qa3, qa, qa2};
        float[] fArr = {0.0f, 0.0f, f8, 0.0f, f8, f8, 0.0f, f8};
        a(qa, qa2, qa3, null, null, i7).a(fArr);
        return new com.huawei.hms.scankit.aiscan.common.g(c0654y, zVarArr, new com.huawei.hms.scankit.aiscan.common.z[]{a(new com.huawei.hms.scankit.aiscan.common.z(fArr[6], fArr[7])), a(new com.huawei.hms.scankit.aiscan.common.z(fArr[0], fArr[1])), a(new com.huawei.hms.scankit.aiscan.common.z(fArr[2], fArr[3])), a(new com.huawei.hms.scankit.aiscan.common.z(fArr[4], fArr[5]))}, f7);
    }

    protected final float a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, com.huawei.hms.scankit.aiscan.common.z zVar3) {
        return (a(zVar, zVar2) + a(zVar, zVar3)) / 2.0f;
    }

    private float a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2) {
        float fB = b((int) zVar.b(), (int) zVar.c(), (int) zVar2.b(), (int) zVar2.c());
        float fB2 = b((int) zVar2.b(), (int) zVar2.c(), (int) zVar.b(), (int) zVar.c());
        if (Float.isNaN(fB)) {
            return fB2 / 7.0f;
        }
        return Float.isNaN(fB2) ? fB / 7.0f : (fB + fB2) / 14.0f;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f A[RETURN] */
    private float a(int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = 1;
        boolean z6 = Math.abs(i10 - i8) > Math.abs(i9 - i7);
        if (z6) {
            i12 = i7;
            i11 = i8;
            i14 = i9;
            i13 = i10;
        } else {
            i11 = i7;
            i12 = i8;
            i13 = i9;
            i14 = i10;
        }
        int iAbs = Math.abs(i13 - i11);
        int iAbs2 = Math.abs(i14 - i12);
        int i17 = 2;
        int i18 = (-iAbs) / 2;
        int i19 = i11 < i13 ? 1 : -1;
        int i20 = i12 < i14 ? 1 : -1;
        int i21 = i13 + i19;
        int i22 = i11;
        int i23 = i12;
        int i24 = 0;
        while (i22 != i21) {
            if ((i24 == i16 ? i16 : 0) == this.f44126a.b(z6 ? i23 : i22, z6 ? i22 : i23)) {
                if (i24 == 2) {
                    return com.huawei.hms.scankit.aiscan.common.n.a(i22, i23, i11, i12);
                }
                i24++;
            }
            i18 += iAbs2;
            if (i18 > 0) {
                if (i23 == i14) {
                    i15 = 2;
                    if (i24 == i15) {
                        return com.huawei.hms.scankit.aiscan.common.n.a(i21, i14, i11, i12);
                    }
                    return Float.NaN;
                }
                i23 += i20;
                i18 -= iAbs;
            }
            i22 += i19;
            i21 = i21;
            z6 = z6;
            i16 = 1;
            i17 = 2;
        }
        i21 = i21;
        i15 = i17;
        if (i24 == i15) {
            return com.huawei.hms.scankit.aiscan.common.n.a(i21, i14, i11, i12);
        }
        return Float.NaN;
    }

    protected final C0655ya a(float f7, int i7, int i8, float f8) throws C0546a {
        int i9 = (int) (f8 * f7);
        int iMax = Math.max(0, i7 - i9);
        int iMin = Math.min(this.f44126a.d() - 1, i7 + i9) - iMax;
        float f9 = 3.0f * f7;
        if (iMin >= f9) {
            int iMax2 = Math.max(0, i8 - i9);
            int iMin2 = Math.min(this.f44126a.b() - 1, i8 + i9) - iMax2;
            if (iMin2 >= f9) {
                return new C0659za(this.f44126a, iMax, iMax2, iMin, iMin2, f7, this.f44127b).a();
            }
            throw C0546a.a();
        }
        throw C0546a.a();
    }

    private com.huawei.hms.scankit.aiscan.common.z a(com.huawei.hms.scankit.aiscan.common.z zVar) {
        float fB = zVar.b();
        float fC = zVar.c();
        int iD = this.f44126a.d() - 1;
        int iB = this.f44126a.b() - 1;
        if (fB < 0.0f) {
            fB = 0.0f;
        }
        float f7 = iD;
        if (fB > f7) {
            fB = f7;
        }
        if (fC < 0.0f) {
            fC = 0.0f;
        }
        float f8 = iB;
        if (fC > f8) {
            fC = f8;
        }
        return new com.huawei.hms.scankit.aiscan.common.z(fB, fC, zVar.d());
    }
}
