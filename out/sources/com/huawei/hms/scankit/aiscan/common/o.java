package com.huawei.hms.scankit.aiscan.common;

import com.huawei.hms.scankit.p.C0643va;
import com.huawei.hms.scankit.p.C0646w;
import com.huawei.hms.scankit.p.L;
import com.huawei.hms.scankit.p.M;
import com.huawei.hms.scankit.p.W;
import com.huawei.hms.scankit.p.Xa;
import com.huawei.hms.scankit.p._a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements t {
    public static boolean a(x xVar, float f7, float f8) {
        double dAbs = Math.abs(xVar.h()[0].b() - xVar.h()[1].b()) / f7;
        return (dAbs < 0.55d && ((double) f8) > 1.5d) || dAbs < 0.3d;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.t
    public x a(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        return a(c0646w, a(map), map);
    }

    public t[] a(Map<EnumC0549d, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC0549d.f43716b);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new W(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new Xa());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new com.huawei.hms.scankit.p.E());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new com.huawei.hms.scankit.p.r());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new C0643va());
            }
        }
        return (t[]) arrayList.toArray(new t[arrayList.size()]);
    }

    private x a(C0646w c0646w, t[] tVarArr, Map<EnumC0549d, ?> map) throws C0546a {
        if (tVarArr != null) {
            for (t tVar : tVarArr) {
                try {
                    x xVarA = tVar.a(c0646w, map);
                    if (xVarA != null && xVarA.h() != null) {
                        int i7 = 0;
                        for (z zVar : xVarA.h()) {
                            if (zVar != null) {
                                i7++;
                            }
                        }
                        if (i7 == 0 && xVarA.b() == BarcodeFormat.PDF_417) {
                            throw C0546a.a();
                        }
                    }
                    return xVarA;
                } catch (C0546a unused) {
                }
            }
        }
        throw C0546a.a();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c A[SYNTHETIC] */
    public x a(C0646w c0646w, C0646w c0646w2, Map<EnumC0549d, Object> map, l lVar, L l6) throws C0546a {
        x xVarA;
        boolean z6;
        z[] zVarArrH;
        boolean zContainsKey = map.containsKey(EnumC0549d.f43717c);
        float[] fArr = {1.0f, 0.0f};
        if (c0646w2 != null) {
            xVarA = a(c0646w2, lVar, map, fArr, l6);
        } else {
            if (zContainsKey || !_a.f44290a) {
                xVarA = a(c0646w, lVar, map, fArr);
                z6 = fArr[1] > 1.0f;
                if (xVarA != null) {
                    throw C0546a.a();
                }
                if (z6 && (zVarArrH = xVarA.h()) != null) {
                    for (int i7 = 0; i7 < zVarArrH.length; i7++) {
                        if (zVarArrH[i7] != null) {
                            zVarArrH[i7] = new z(zVarArrH[i7].c(), (c0646w.c() - 1) - zVarArrH[i7].b());
                        }
                    }
                }
                return xVarA;
            }
            xVarA = null;
        }
        if (xVarA != null) {
            throw C0546a.a();
        }
        if (z6) {
            while (i7 < zVarArrH.length) {
                if (zVarArrH[i7] != null) {
                    zVarArrH[i7] = new z(zVarArrH[i7].c(), (c0646w.c() - 1) - zVarArrH[i7].b());
                }
            }
        }
        return xVarA;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    private x a(C0646w c0646w, l lVar, Map<EnumC0549d, Object> map, float[] fArr, L l6) throws C0546a {
        x xVarA;
        x xVarA2;
        float fN = l6.n();
        float fE = c0646w.e() < c0646w.c() ? c0646w.e() : c0646w.c();
        float f7 = fE / 500.0f;
        if (f7 < 1.0f) {
            f7 = 1.0f;
        }
        C0646w c0646wG = lVar.g(c0646w, f7);
        t[] tVarArrA = a(map);
        float fB = l6.a() > 0.0f ? l6.b() / l6.a() : 1.0f;
        x xVar = null;
        try {
            xVarA = a(c0646wG, tVarArrA, (Map<EnumC0549d, ?>) map);
            try {
                if (a(xVarA, fN / f7, fB)) {
                    throw C0546a.a();
                }
            } catch (C0546a unused) {
                xVar = xVarA;
                if (_a.f44301l) {
                    float f8 = fE / 250.0f;
                    float f9 = f8 >= 1.0f ? f8 : 1.0f;
                    c0646wG = lVar.f(c0646w, f9);
                    try {
                        map.put(EnumC0549d.f43718d, 2);
                        xVarA2 = a(lVar.e(c0646wG), tVarArrA, (Map<EnumC0549d, ?>) map);
                        if (a(xVarA2, fN / f9, fB)) {
                            throw C0546a.a();
                        }
                    } catch (C0546a unused2) {
                        map.put(EnumC0549d.f43718d, 1);
                        xVarA2 = a(lVar.f(c0646wG), tVarArrA, (Map<EnumC0549d, ?>) map);
                        if (a(xVarA2, fN / f9, fB)) {
                            throw C0546a.a();
                        }
                    }
                    f7 = f9;
                } else {
                    xVarA = xVar;
                }
                fArr[0] = f7;
                if (xVarA2 != null) {
                    M.a(c0646wG.b(), xVarA2, f7, l6);
                }
                return xVarA2;
            }
        } catch (C0546a unused3) {
        }
        xVarA2 = xVarA;
        fArr[0] = f7;
        if (xVarA2 != null) {
            M.a(c0646wG.b(), xVarA2, f7, l6);
        }
        return xVarA2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.huawei.hms.scankit.aiscan.common.l] */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.huawei.hms.scankit.aiscan.common.x] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.huawei.hms.scankit.aiscan.common.x] */
    private x a(C0646w c0646w, l lVar, Map<EnumC0549d, Object> map, float[] fArr) throws C0546a {
        C0646w c0646wA;
        x xVarA;
        float fMin = (Math.min(c0646w.c(), c0646w.e()) * 1.0f) / 1080.0f;
        if (_a.f44290a) {
            c0646wA = lVar.a(c0646w, fMin);
        } else {
            float f7 = fMin > 1.5f ? fMin : 1.0f;
            c0646wA = lVar.a(c0646w, f7);
            fMin = f7;
        }
        t[] tVarArrA = a(map);
        if (_a.f44291b || !_a.f44290a) {
            int i7 = 0;
            x xVarA2 = null;
            xVarA = lVar;
            while (true) {
                if (i7 < 2) {
                    if (i7 == 1) {
                        xVarA2 = a(xVarA.c(k.a(c0646wA)), tVarArrA, (Map<EnumC0549d, ?>) map);
                        fArr[1] = 2.0f;
                    } else {
                        try {
                            try {
                                xVarA = a(xVarA.b(c0646wA), tVarArrA, (Map<EnumC0549d, ?>) map);
                                break;
                            } catch (C0546a unused) {
                                if (_a.f44301l) {
                                    map.put(EnumC0549d.f43718d, 1);
                                    xVarA = a(xVarA.d(c0646wA), tVarArrA, (Map<EnumC0549d, ?>) map);
                                    break;
                                }
                                i7++;
                                xVarA = xVarA;
                            }
                        } catch (C0546a unused2) {
                            i7++;
                            xVarA = xVarA;
                        }
                    }
                }
                xVarA = xVarA2;
                i7++;
                xVarA = xVarA;
            }
        } else {
            map.put(EnumC0549d.f43718d, 0);
            xVarA = a(c0646wA, tVarArrA, (Map<EnumC0549d, ?>) map);
        }
        if (xVarA != 0) {
            M.a(c0646wA.b(), xVarA, fMin, (L) null);
        }
        fArr[0] = fMin;
        return xVarA;
    }

    public x a(C0646w c0646w, C0646w c0646w2, C0646w c0646w3, Map<EnumC0549d, ?> map, l lVar, L l6) throws C0546a {
        if (c0646w3 != null) {
            return a(c0646w3, lVar, map, l6);
        }
        return a(c0646w, c0646w2, lVar, map);
    }

    public x a(C0646w c0646w, l lVar, Map<EnumC0549d, ?> map, L l6) throws C0546a {
        int iE = c0646w.e();
        int iC = c0646w.c();
        int i7 = iE < iC ? iE : iC;
        float f7 = i7 * 1.0f;
        float f8 = f7 / 128.0f;
        if (f8 < 1.0f && _a.f44292c) {
            c0646w = lVar.e(c0646w, f8);
        }
        C0646w c0646w2 = c0646w;
        float f9 = f7 / 500.0f;
        float f10 = f9 >= 1.0f ? f9 : 1.0f;
        try {
            x xVarA = a(lVar.g(c0646w2, f10), a(map), map);
            if (xVarA != null && xVarA.i() != null) {
                M.a(xVarA.h(), f10, l6);
                return xVarA;
            }
            if (!_a.f44292c && xVarA != null && xVarA.i() == null && xVarA.h().length >= 3) {
            }
            throw C0546a.a();
        } catch (C0546a unused) {
            x xVarA2 = a(i7, c0646w2, lVar, map, l6);
            if (xVarA2 == null) {
                throw C0546a.a();
            }
            if (0 != 0) {
                xVarA2.a();
                xVarA2.b((z[]) null);
                M.a(xVarA2.h(), f10, l6);
            }
            return xVarA2;
        }
    }

    private x a(int i7, C0646w c0646w, l lVar, Map<EnumC0549d, ?> map, L l6) throws C0546a {
        float f7 = (i7 * 1.0f) / 250.0f;
        if (f7 < 1.0f) {
            f7 = 1.0f;
        }
        C0646w c0646wF = lVar.f(c0646w, f7);
        t[] tVarArrA = a(map);
        try {
            try {
                x xVarA = a(lVar.e(c0646wF), tVarArrA, map);
                if (xVarA != null && xVarA.i() != null) {
                    M.a(xVarA.h(), f7, l6);
                    return xVarA;
                }
                throw C0546a.a();
            } catch (C0546a unused) {
                x xVarA2 = a(lVar.f(c0646wF), tVarArrA, map);
                if (xVarA2 != null && xVarA2.i() != null) {
                    M.a(xVarA2.h(), f7, l6);
                    return xVarA2;
                }
                throw C0546a.a();
            }
        } catch (C0546a unused2) {
            x xVarA3 = a(new C0646w(new com.huawei.hms.scankit.p.B(c0646w.a().c())), tVarArrA, map);
            if (xVarA3 != null && xVarA3.i() != null) {
                M.a(xVarA3.h(), 1.0f, l6);
            }
            return xVarA3;
        }
    }

    public x a(C0646w c0646w, C0646w c0646w2, l lVar, Map<EnumC0549d, ?> map) throws C0546a {
        C0646w c0646wA;
        int iE = c0646w.e();
        int iC = c0646w.c();
        int i7 = iE < iC ? iE : iC;
        float f7 = (i7 * 1.0f) / 1080.0f;
        if (f7 <= 1.0f) {
            f7 = 1.0f;
        }
        if (_a.f44290a) {
            c0646wA = lVar.a(c0646w, f7);
        } else {
            float f8 = f7 > 1.5f ? f7 : 1.0f;
            float f9 = f8;
            c0646wA = lVar.a(c0646w, f8);
            f7 = f9;
        }
        try {
            x xVarA = a(c0646wA, a(map), map);
            if (xVarA != null && xVarA.i() != null) {
                M.a(xVarA.h(), f7, (L) null);
                return xVarA;
            }
            if (!_a.f44292c && xVarA != null && xVarA.i() == null && xVarA.h().length >= 3) {
            }
            throw C0546a.a();
        } catch (C0546a unused) {
            x xVarA2 = a(i7, lVar, c0646w, c0646w2, map);
            if (xVarA2 == null) {
                throw C0546a.a();
            }
            if (0 != 0) {
                xVarA2.a();
                xVarA2.b((z[]) null);
            }
            return xVarA2;
        }
    }

    private x a(int i7, l lVar, C0646w c0646w, C0646w c0646w2, Map<EnumC0549d, ?> map) throws C0546a {
        t[] tVarArrA = a(map);
        try {
            if (_a.f44290a) {
                float f7 = (i7 * 1.0f) / 500.0f;
                if (f7 <= 1.0f) {
                    f7 = 1.0f;
                }
                x xVarA = a(lVar.g(lVar.g(c0646w, f7)), tVarArrA, map);
                if (xVarA != null && xVarA.i() != null) {
                    M.a(xVarA.h(), f7, (L) null);
                    return xVarA;
                }
            }
            throw C0546a.a();
        } catch (C0546a unused) {
            float f8 = (i7 * 1.0f) / 1080.0f;
            float f9 = f8 > 1.0f ? f8 : 1.0f;
            x xVarA2 = a(lVar.b(c0646w2, f9), tVarArrA, map);
            if (xVarA2 != null && xVarA2.i() != null) {
                M.a(xVarA2.h(), f9, (L) null);
            }
            return xVarA2;
        }
    }
}
