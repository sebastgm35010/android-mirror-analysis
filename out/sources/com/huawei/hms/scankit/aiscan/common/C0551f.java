package com.huawei.hms.scankit.aiscan.common;

import com.huawei.hms.scankit.p.C0654y;
import com.huawei.hms.scankit.p._a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.aiscan.common.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0551f extends j {
    @Override // com.huawei.hms.scankit.aiscan.common.j
    public C0654y a(C0654y c0654y, int i7, int i8, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22) throws C0546a {
        return a(c0654y, i7, i8, q.a(f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22), false);
    }

    public C0654y b(C0654y c0654y, int i7, int i8, q qVar) throws C0546a {
        if (i7 <= 0 || i8 <= 0) {
            throw C0546a.a();
        }
        C0654y c0654y2 = new C0654y(i7, i8);
        int i9 = i7 * 2;
        float[] fArr = new float[i9];
        for (int i10 = 0; i10 < i8; i10++) {
            float f7 = i10 + 0.5f;
            for (int i11 = 0; i11 < i9; i11 += 2) {
                fArr[i11] = (i11 / 2) + 0.5f;
                fArr[i11 + 1] = f7;
            }
            if (_a.f44301l && _a.f44298i) {
                qVar.b(fArr);
            } else {
                qVar.a(fArr);
            }
            int iD = c0654y.d();
            int iB = c0654y.b();
            for (int i12 = 0; i12 < i9; i12 += 2) {
                try {
                    int i13 = (int) fArr[i12];
                    int i14 = (int) fArr[i12 + 1];
                    if (i13 < -1 || i13 > iD || i14 < -1 || i14 > iB) {
                        c0654y2.c(i12 / 2, i10);
                    } else if (c0654y.b(i13, i14)) {
                        c0654y2.c(i12 / 2, i10);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw C0546a.a();
                }
            }
        }
        return c0654y2;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.j
    public C0654y a(C0654y c0654y, int i7, int i8, q qVar, boolean z6) throws C0546a {
        boolean z7 = _a.f44299j;
        if ((z7 && z6) || ((!z7 && !z6) || _a.f44306q)) {
            return b(c0654y, i7, i8, qVar);
        }
        return a(c0654y, i7, i8, qVar);
    }

    public C0654y a(C0654y c0654y, int i7, int i8, q qVar) throws C0546a {
        if (i7 > 0 && i8 > 0) {
            C0654y c0654y2 = new C0654y(i7, i8);
            float[] fArr = new float[10];
            int i9 = 0;
            int i10 = 0;
            while (i10 < i8) {
                int i11 = i9;
                while (i11 < i7) {
                    float f7 = i11;
                    fArr[i9] = (f7 - 0.2f) + 0.5f;
                    float f8 = i10;
                    float f9 = f8 + 0.5f;
                    fArr[1] = f9;
                    fArr[2] = f7 + 0.2f + 0.5f;
                    fArr[3] = f9;
                    float f10 = f7 + 0.5f;
                    fArr[4] = f10;
                    fArr[5] = (f8 - 0.2f) + 0.5f;
                    fArr[6] = f10;
                    fArr[7] = f8 + 0.2f + 0.5f;
                    fArr[8] = f10;
                    fArr[9] = f9;
                    if (_a.f44301l && _a.f44298i) {
                        qVar.b(fArr);
                    } else {
                        qVar.a(fArr);
                    }
                    int iD = c0654y.d();
                    int iB = c0654y.b();
                    int i12 = i9;
                    int i13 = i12;
                    while (i12 < 5) {
                        int i14 = i12 * 2;
                        try {
                            int i15 = (int) fArr[i14];
                            int i16 = (int) fArr[i14 + 1];
                            if (i15 >= -1 && i15 <= iD && i16 >= -1 && i16 <= iB) {
                                if (c0654y.b(i15, i16)) {
                                    i13++;
                                }
                            }
                            i12++;
                        } catch (ArrayIndexOutOfBoundsException unused) {
                            throw C0546a.a();
                        }
                    }
                    if (i13 >= 3) {
                        c0654y2.c(i11, i10);
                    }
                    i11++;
                    i9 = 0;
                }
                i10++;
                i9 = 0;
            }
            return c0654y2;
        }
        throw C0546a.a();
    }
}
