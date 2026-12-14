package com.huawei.hms.scankit;

import android.util.Log;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import com.huawei.hms.scankit.p.C0646w;
import com.huawei.hms.scankit.p.C0654y;
import com.huawei.hms.scankit.p.L;
import com.huawei.hms.scankit.p.M;
import com.huawei.hms.scankit.p.Xa;
import com.huawei.hms.scankit.p._a;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.huawei.hms.scankit.aiscan.common.m f43932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0646w f43933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0646w f43934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0646w f43935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f43936e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f43937f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f43938g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f43939h = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f43941j = 1.778f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f43942k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f43943l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.huawei.hms.scankit.aiscan.common.l f43940i = new com.huawei.hms.scankit.aiscan.common.l();

    m(com.huawei.hms.scankit.aiscan.common.m mVar) {
        this.f43932a = mVar;
        this.f43933b = new C0646w(new com.huawei.hms.scankit.p.A(this.f43932a));
        this.f43934c = new C0646w(new com.huawei.hms.scankit.p.B(this.f43932a));
    }

    static com.huawei.hms.scankit.aiscan.common.x a(List<L> list, m mVar) {
        for (L l6 : list) {
            if (_a.f44291b || l6.h() > 0.4d) {
                int iJ = (int) l6.j();
                int iK = (int) l6.k();
                if (iJ > mVar.f43932a.c() / 3 && iJ < (mVar.f43932a.c() * 2) / 3 && iK > mVar.f43932a.a() / 3 && iK < (mVar.f43932a.a() * 2) / 3) {
                    float fA = mVar.a(mVar.f43935d);
                    com.huawei.hms.scankit.aiscan.common.x xVar = new com.huawei.hms.scankit.aiscan.common.x(1.0f);
                    xVar.a(fA);
                    xVar.a(l6);
                    return xVar;
                }
            }
        }
        return null;
    }

    public com.huawei.hms.scankit.aiscan.common.x b(List<BarcodeFormat> list, L l6) {
        com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
        HashMap map = new HashMap();
        map.put(EnumC0549d.f43716b, list);
        try {
            com.huawei.hms.scankit.aiscan.common.x xVarA = l6 != null ? oVar.a(this.f43933b, this.f43934c, this.f43935d, map, this.f43940i, l6) : oVar.a(this.f43933b, this.f43934c, null, map, this.f43940i, null);
            try {
                if (_a.f44292c || xVarA == null || xVarA.i() != null || xVarA.h() == null || xVarA.h().length < 3) {
                    return xVarA;
                }
                float fB = H.b(this.f43932a.c(), this.f43932a.a(), xVarA.h());
                if (Math.abs(1.0f - fB) <= 0.001d) {
                    return xVarA;
                }
                this.f43939h = fB;
                this.f43936e = true;
                return xVarA;
            } catch (C0546a unused) {
                return xVarA;
            }
        } catch (C0546a unused2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8 A[PHI: r5 r7
  0x00e8: PHI (r5v8 com.huawei.hms.scankit.aiscan.common.x) = (r5v7 com.huawei.hms.scankit.aiscan.common.x), (r5v9 com.huawei.hms.scankit.aiscan.common.x) binds: [B:57:0x00e8, B:42:0x00f2] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r7v7 float) = (r7v6 float), (r7v8 float) binds: [B:57:0x00e8, B:42:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4 A[Catch: a -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {a -> 0x00e8, blocks: (B:10:0x0037, B:43:0x00f4, B:19:0x005d, B:21:0x006b, B:27:0x0085, B:29:0x008f, B:35:0x009f, B:33:0x0098, B:18:0x005a, B:13:0x0045, B:15:0x0049), top: B:59:0x0037, inners: #2 }] */
    public com.huawei.hms.scankit.aiscan.common.x c(List<BarcodeFormat> list, L l6) {
        float fMin;
        com.huawei.hms.scankit.aiscan.common.x xVarA;
        float f7;
        com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
        HashMap map = new HashMap();
        map.put(EnumC0549d.f43716b, list);
        com.huawei.hms.scankit.aiscan.common.x xVarA2 = null;
        float f8 = 1.0f;
        try {
            if (l6 != null) {
                C0646w c0646w = this.f43935d;
                if (c0646w != null) {
                    fMin = Math.min(c0646w.e(), this.f43935d.c()) / 800.0f;
                    if (fMin < 1.25f) {
                        fMin = 1.0f;
                    }
                    try {
                        C0646w c0646wH = this.f43940i.h(this.f43935d, fMin);
                        try {
                            try {
                                xVarA = oVar.a(c0646wH, map);
                            } catch (C0546a unused) {
                                Log.e("DecodeProcessor", "decodePdf417  AIScanException");
                                float fI = (l6.i() + 180.0f) % 90.0f;
                                if (_a.f44292c || l6.h() <= 0.8d || (fI >= 3.0f && fI <= 87.0f)) {
                                    xVarA = xVarA2;
                                } else {
                                    com.huawei.hms.scankit.aiscan.common.m mVarC = c0646wH.a().c();
                                    if (fI < 3.0f) {
                                        f7 = fI * (-2.0f);
                                    } else {
                                        f7 = fI > 87.0f ? 2.0f * (90.0f - fI) : 0.0f;
                                    }
                                    xVarA = oVar.a(new C0646w(new com.huawei.hms.scankit.p.B(new com.huawei.hms.scankit.aiscan.common.r(LoadOpencvJNIUtil.imageRotate(mVarC.b(), mVarC.a(), mVarC.c(), mVarC.a(), mVarC.c(), f7, 1.0d), mVarC.c(), mVarC.a(), 0, 0, mVarC.c(), mVarC.a(), false))), map);
                                }
                            }
                        } catch (C0546a unused2) {
                            if (_a.f44302m) {
                                xVarA2 = oVar.a(this.f43940i.g(this.f43935d, fMin), map);
                            }
                            float fI2 = (l6.i() + 180.0f) % 90.0f;
                            if (_a.f44292c) {
                                xVarA = xVarA2;
                            } else {
                                xVarA = xVarA2;
                            }
                            xVarA2 = xVarA;
                            if (xVarA2 != null) {
                                M.a(xVarA2.h(), fMin, l6);
                            } else {
                                f8 = fMin;
                            }
                            return a(xVarA2, f8, 0, 0);
                        }
                        xVarA2 = xVarA;
                    } catch (C0546a unused3) {
                    }
                } else {
                    xVarA2 = oVar.a(this.f43933b, map);
                    fMin = 1.0f;
                }
                if (xVarA2 != null) {
                    M.a(xVarA2.h(), fMin, l6);
                } else {
                    f8 = fMin;
                }
            } else {
                int iMin = Math.min(this.f43933b.e(), this.f43933b.c());
                if (iMin > 1080) {
                    float f9 = iMin / 1080.0f;
                    if (f9 >= 1.25f) {
                        f8 = f9;
                    }
                }
                try {
                    xVarA2 = oVar.a(this.f43940i.a(this.f43933b, f8), map);
                } catch (C0546a unused4) {
                    xVarA2 = oVar.a(this.f43940i.b(this.f43934c, f8), map);
                }
            }
        } catch (C0546a unused5) {
        }
        return a(xVarA2, f8, 0, 0);
    }

    public com.huawei.hms.scankit.aiscan.common.x d(List<BarcodeFormat> list, L l6) {
        HashMap map = new HashMap();
        map.put(EnumC0549d.f43716b, list);
        if (l6 == null) {
            com.huawei.hms.scankit.aiscan.common.x xVarA = a(map);
            if (xVarA != null && xVarA.i() == null && _a.f44302m) {
                _a.f44298i = true;
                xVarA = a(map);
                _a.f44298i = false;
            }
            com.huawei.hms.scankit.aiscan.common.x xVar = xVarA;
            if (xVar == null || xVar.i() != null || !_a.f44303n) {
                return xVar;
            }
            _a.f44299j = true;
            com.huawei.hms.scankit.aiscan.common.x xVarA2 = a(map);
            _a.f44299j = false;
            return xVarA2;
        }
        _a.f44297h = true;
        com.huawei.hms.scankit.aiscan.common.x xVarA3 = a(map, l6);
        _a.f44297h = false;
        if (xVarA3 != null && xVarA3.i() == null && _a.f44301l) {
            _a.f44298i = true;
            xVarA3 = f(list, l6);
            _a.f44298i = false;
        }
        if (xVarA3 != null && xVarA3.i() == null && _a.f44302m) {
            _a.f44299j = true;
            xVarA3 = a(map, l6);
            _a.f44299j = false;
        }
        if ((xVarA3 != null && xVarA3.i() != null) || !_a.f44303n) {
            return xVarA3;
        }
        _a.f44300k = true;
        com.huawei.hms.scankit.aiscan.common.x xVarA4 = a(map, l6);
        _a.f44300k = false;
        return xVarA4;
    }

    public com.huawei.hms.scankit.aiscan.common.x e(List<BarcodeFormat> list, L l6) {
        float fE;
        C0646w c0646w;
        HashMap map = new HashMap();
        map.put(EnumC0549d.f43716b, list);
        try {
            com.huawei.hms.scankit.aiscan.common.m mVarC = l6 != null ? this.f43935d.a().c() : this.f43932a;
            if (!_a.f44290a || (this.f43933b.e() <= 800 && this.f43933b.c() <= 800)) {
                fE = 1.0f;
            } else {
                fE = (this.f43933b.e() > this.f43933b.c() ? this.f43933b.e() : this.f43933b.c()) / 800.0f;
                mVarC = this.f43940i.h(new C0646w(new com.huawei.hms.scankit.p.A(mVarC)), fE).a().c();
            }
            com.huawei.hms.scankit.aiscan.common.m mVar = mVarC;
            float f7 = fE;
            if (mVar == null) {
                throw C0546a.a();
            }
            if (!_a.f44290a || _a.f44291b) {
                c0646w = new C0646w(new com.huawei.hms.scankit.p.A(mVar));
            } else {
                C0654y c0654yA = a(mVar.b(), mVar.c(), mVar.a());
                c0646w = new C0646w(new com.huawei.hms.scankit.p.A(mVar));
                c0646w.a(c0654yA);
            }
            com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
            try {
                com.huawei.hms.scankit.aiscan.common.x xVarA = oVar.a(c0646w, map);
                if (xVarA == null || xVarA.i() == null) {
                    throw C0546a.a();
                }
                M.a(xVarA.h(), f7, l6);
                return xVarA;
            } catch (C0546a unused) {
                return a(oVar, mVar, c0646w, map, f7, l6);
            }
        } catch (C0546a unused2) {
            return null;
        }
    }

    public com.huawei.hms.scankit.aiscan.common.x f(List<BarcodeFormat> list, L l6) {
        C0646w c0646wG;
        C0646w c0646w;
        com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
        HashMap map = new HashMap();
        map.put(EnumC0549d.f43716b, list);
        float fE = 1.0f;
        if (l6 == null) {
            if (!_a.f44290a || (this.f43933b.e() <= 500 && this.f43933b.c() <= 500)) {
                c0646wG = this.f43933b;
            } else {
                fE = (this.f43933b.e() > this.f43933b.c() ? this.f43933b.e() : this.f43933b.c()) / 500.0f;
                c0646wG = this.f43940i.c(this.f43933b, fE);
            }
        } else if (!_a.f44290a || (c0646w = this.f43935d) == null || (c0646w.e() <= 500 && this.f43935d.c() <= 500)) {
            c0646wG = this.f43935d;
        } else {
            fE = (this.f43935d.e() > this.f43935d.c() ? this.f43935d.e() : this.f43935d.c()) / 500.0f;
            c0646wG = this.f43940i.g(this.f43935d, fE);
        }
        try {
            com.huawei.hms.scankit.aiscan.common.x xVarA = oVar.a(c0646wG, map);
            if (xVarA == null) {
                return xVarA;
            }
            try {
                if (xVarA.i() == null) {
                    return xVarA;
                }
                M.a(xVarA.h(), fE, l6);
                return xVarA;
            } catch (C0546a unused) {
                return xVarA;
            }
        } catch (C0546a unused2) {
            return null;
        }
    }

    private C0646w b(C0646w c0646w) {
        int iE = c0646w.e();
        int iC = c0646w.c();
        int i7 = (int) (((double) iE) * 0.75d);
        int i8 = (int) (((double) iC) * 0.75d);
        int i9 = (iE - i7) / 2;
        this.f43942k += i9;
        int i10 = (iC - i8) / 2;
        this.f43943l += i10;
        return c0646w.a(i9, i10, i7, i8);
    }

    public C0646w a() {
        return this.f43933b;
    }

    static com.huawei.hms.scankit.aiscan.common.x a(m mVar) {
        float fA = mVar.a(mVar.f43933b);
        com.huawei.hms.scankit.aiscan.common.x xVar = new com.huawei.hms.scankit.aiscan.common.x(1.0f);
        xVar.b(fA);
        xVar.b(new L(false, 0.0f, 0.0f, mVar.f43933b.e(), mVar.f43933b.e(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        return xVar;
    }

    private void b(List<L> list) {
        for (L l6 : list) {
            l6.a(this.f43932a.c(), this.f43932a.a(), this.f43942k, this.f43943l);
            float fMin = Math.min(Math.abs(l6.i() % 90.0f), 90.0f - Math.abs(l6.i() % 90.0f));
            if (l6.c() * l6.f() > this.f43932a.a() * 0.9f * this.f43932a.c() && fMin < 5.0f) {
                l6.b(this.f43932a.c(), this.f43932a.a());
            }
        }
    }

    public com.huawei.hms.scankit.aiscan.common.x a(Map<EnumC0549d, Object> map, L l6) {
        C0646w c0646w;
        float f7;
        com.huawei.hms.scankit.aiscan.common.x xVar;
        C0646w c0646w2;
        com.huawei.hms.scankit.aiscan.common.x xVar2;
        com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
        C0646w c0646w3 = this.f43935d;
        if (c0646w3 == null) {
            return null;
        }
        _a.f44293d = true;
        int iE = c0646w3.e() > this.f43935d.c() ? this.f43935d.e() : this.f43935d.c();
        if (_a.f44290a && iE > 500) {
            float f8 = iE / 500.0f;
            if (f8 < 1.0f) {
                f8 = 1.0f;
            }
            c0646w = this.f43940i.g(this.f43935d, f8);
            f7 = f8;
        } else {
            c0646w = this.f43935d;
            f7 = 1.0f;
        }
        try {
            if (_a.f44300k) {
                c0646w = new C0646w(new com.huawei.hms.scankit.p.A(com.huawei.hms.scankit.aiscan.common.C.a(c0646w.a().c())));
            }
            com.huawei.hms.scankit.aiscan.common.x xVarA = oVar.a(c0646w, map);
            if (xVarA != null) {
                try {
                    if (xVarA.i() == null && xVarA.h() != null && xVarA.h().length >= 3) {
                        xVar = new com.huawei.hms.scankit.aiscan.common.x(null, null, xVarA.h(), BarcodeFormat.QR_CODE);
                        try {
                            xVarA = a(c0646w, map, xVarA, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d});
                        } catch (C0546a unused) {
                            c0646w2 = c0646w;
                            xVar2 = xVarA;
                            com.huawei.hms.scankit.aiscan.common.x xVarA2 = a(c0646w2, xVar2, xVar, oVar, map, f7, l6);
                            if ((xVarA2 == null || xVarA2.i() == null) && !_a.f44292c && xVarA2 != null && xVarA2.h() != null && xVarA2.h().length >= 3) {
                                M.a(xVarA2.h(), f7, l6);
                                float fA = H.a(this.f43932a.c(), this.f43932a.a(), xVarA2.h());
                                if (Math.abs(1.0f - fA) > 0.001d) {
                                    this.f43937f = fA;
                                    this.f43936e = true;
                                }
                            }
                            return xVarA2;
                        }
                    }
                } catch (C0546a unused2) {
                    xVar = null;
                }
            }
            if (xVarA != null && xVarA.i() != null) {
                M.a(xVarA.h(), f7, l6);
                return xVarA;
            }
            throw C0546a.a();
        } catch (C0546a unused3) {
            xVar = null;
            c0646w2 = c0646w;
            xVar2 = null;
        }
    }

    public boolean b() {
        return this.f43936e;
    }

    public float e() {
        return this.f43938g;
    }

    public float d() {
        return this.f43939h;
    }

    private C0646w c(C0646w c0646w) {
        int iE = c0646w.e();
        int iC = c0646w.c();
        if (iE < iC) {
            if (iC / iE <= 1.2d) {
                return c0646w;
            }
            int i7 = (int) (((double) iE) * 1.2d);
            int i8 = (iC - i7) / 2;
            this.f43943l = i8;
            return c0646w.a(0, i8, iE, i7);
        }
        if (iE / iC <= 1.2d) {
            return c0646w;
        }
        int i9 = (int) (((double) iC) * 1.2d);
        int i10 = (iE - i9) / 2;
        this.f43942k = i10;
        return c0646w.a(i10, 0, i9, iC);
    }

    public float c() {
        return this.f43937f;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e8 A[Catch: a -> 0x0127, TryCatch #1 {a -> 0x0127, blocks: (B:45:0x009e, B:47:0x00e8, B:49:0x0101, B:51:0x0107, B:53:0x010d, B:54:0x0123), top: B:62:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0101 A[Catch: a -> 0x0127, TryCatch #1 {a -> 0x0127, blocks: (B:45:0x009e, B:47:0x00e8, B:49:0x0101, B:51:0x0107, B:53:0x010d, B:54:0x0123), top: B:62:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010d A[Catch: a -> 0x0127, LOOP:0: B:52:0x010b->B:53:0x010d, LOOP_END, TryCatch #1 {a -> 0x0127, blocks: (B:45:0x009e, B:47:0x00e8, B:49:0x0101, B:51:0x0107, B:53:0x010d, B:54:0x0123), top: B:62:0x009e }] */
    private com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, com.huawei.hms.scankit.aiscan.common.x xVar, com.huawei.hms.scankit.aiscan.common.x xVar2, com.huawei.hms.scankit.aiscan.common.o oVar, Map<EnumC0549d, Object> map, float f7, L l6) {
        int iMax;
        int iMax2;
        float[] fArr;
        byte[] bArrQRCornerDetect;
        com.huawei.hms.scankit.aiscan.common.x xVarA;
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr;
        int i7;
        try {
            if (_a.f44290a) {
                c0646w.a(a(c0646w.d(), c0646w.e(), c0646w.c()));
                xVar = oVar.a(c0646w, map);
                if (xVar != null && xVar.i() == null && xVar.h() != null && xVar.h().length >= 3) {
                    com.huawei.hms.scankit.aiscan.common.x xVar3 = new com.huawei.hms.scankit.aiscan.common.x(null, null, xVar.h(), BarcodeFormat.QR_CODE);
                    try {
                        xVar = a(c0646w, map, xVar, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d});
                    } catch (C0546a unused) {
                        xVar2 = xVar3;
                        if (xVar == null && (_a.f44309t || (!_a.f44292c && _a.f44302m))) {
                            try {
                                c0646w.a(c0646w.b().c());
                                com.huawei.hms.scankit.aiscan.common.x xVarA2 = oVar.a(c0646w, map);
                                if (xVarA2 != null && xVarA2.i() != null) {
                                    M.a(xVarA2.h(), f7, l6);
                                    return xVarA2;
                                }
                                throw C0546a.a();
                            } catch (C0546a unused2) {
                                if (xVar != null) {
                                    try {
                                        iMax = (int) Math.max(l6.d(), 0.0f);
                                        iMax2 = (int) Math.max(l6.e(), 0.0f);
                                        int iMin = (int) Math.min(l6.f(), this.f43932a.c() - iMax);
                                        int iMin2 = (int) Math.min(l6.c(), this.f43932a.a() - iMax2);
                                        fArr = new float[8];
                                        bArrQRCornerDetect = LoadOpencvJNIUtil.QRCornerDetect(this.f43932a.a(iMax, iMax2, iMin, iMin2).b(), iMin, iMin2, fArr);
                                        if (bArrQRCornerDetect.length != 0) {
                                            C0654y c0654yA = a(bArrQRCornerDetect, 256, 256);
                                            C0646w c0646w2 = new C0646w(new com.huawei.hms.scankit.p.A(null));
                                            c0646w2.a(c0654yA);
                                            xVarA = oVar.a(c0646w2, map);
                                            if (xVarA != null) {
                                                zVarArr = new com.huawei.hms.scankit.aiscan.common.z[4];
                                                for (i7 = 0; i7 < 4; i7++) {
                                                    int i8 = i7 * 2;
                                                    zVarArr[i7] = new com.huawei.hms.scankit.aiscan.common.z(fArr[i8] + iMax, fArr[i8 + 1] + iMax2);
                                                }
                                                xVarA.b(zVarArr);
                                                return xVarA;
                                            }
                                        }
                                    } catch (C0546a unused3) {
                                        Log.e("DecodeProcessor", "decodeQRUseDetResHard AIScanException");
                                    }
                                } else {
                                    iMax = (int) Math.max(l6.d(), 0.0f);
                                    iMax2 = (int) Math.max(l6.e(), 0.0f);
                                    int iMin3 = (int) Math.min(l6.f(), this.f43932a.c() - iMax);
                                    int iMin4 = (int) Math.min(l6.c(), this.f43932a.a() - iMax2);
                                    fArr = new float[8];
                                    bArrQRCornerDetect = LoadOpencvJNIUtil.QRCornerDetect(this.f43932a.a(iMax, iMax2, iMin3, iMin4).b(), iMin3, iMin4, fArr);
                                    if (bArrQRCornerDetect.length != 0) {
                                        C0654y c0654yA2 = a(bArrQRCornerDetect, 256, 256);
                                        C0646w c0646w3 = new C0646w(new com.huawei.hms.scankit.p.A(null));
                                        c0646w3.a(c0654yA2);
                                        xVarA = oVar.a(c0646w3, map);
                                        if (xVarA != null) {
                                            zVarArr = new com.huawei.hms.scankit.aiscan.common.z[4];
                                            while (i7 < 4) {
                                                int i9 = i7 * 2;
                                                zVarArr[i7] = new com.huawei.hms.scankit.aiscan.common.z(fArr[i9] + iMax, fArr[i9 + 1] + iMax2);
                                            }
                                            xVarA.b(zVarArr);
                                            return xVarA;
                                        }
                                    }
                                }
                                return xVar2;
                            }
                        }
                        if ((xVar != null || xVar.i() == null) && _a.f44297h) {
                            iMax = (int) Math.max(l6.d(), 0.0f);
                            iMax2 = (int) Math.max(l6.e(), 0.0f);
                            int iMin5 = (int) Math.min(l6.f(), this.f43932a.c() - iMax);
                            int iMin6 = (int) Math.min(l6.c(), this.f43932a.a() - iMax2);
                            fArr = new float[8];
                            bArrQRCornerDetect = LoadOpencvJNIUtil.QRCornerDetect(this.f43932a.a(iMax, iMax2, iMin5, iMin6).b(), iMin5, iMin6, fArr);
                            if (bArrQRCornerDetect.length != 0) {
                                C0654y c0654yA3 = a(bArrQRCornerDetect, 256, 256);
                                C0646w c0646w4 = new C0646w(new com.huawei.hms.scankit.p.A(null));
                                c0646w4.a(c0654yA3);
                                xVarA = oVar.a(c0646w4, map);
                                if (xVarA != null && xVarA.i() != null) {
                                    zVarArr = new com.huawei.hms.scankit.aiscan.common.z[4];
                                    while (i7 < 4) {
                                        int i10 = i7 * 2;
                                        zVarArr[i7] = new com.huawei.hms.scankit.aiscan.common.z(fArr[i10] + iMax, fArr[i10 + 1] + iMax2);
                                    }
                                    xVarA.b(zVarArr);
                                    return xVarA;
                                }
                            }
                        }
                        return xVar2;
                    }
                }
                if (xVar != null && xVar.i() != null) {
                    M.a(xVar.h(), f7, l6);
                    return xVar;
                }
            }
            throw C0546a.a();
        } catch (C0546a unused4) {
        }
    }

    public com.huawei.hms.scankit.aiscan.common.x a(Map<EnumC0549d, Object> map) {
        com.huawei.hms.scankit.aiscan.common.m mVarC;
        float f7;
        com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
        com.huawei.hms.scankit.aiscan.common.m mVar = this.f43932a;
        if (!_a.f44290a || (this.f43933b.e() <= 800 && this.f43933b.c() <= 800)) {
            mVarC = mVar;
            f7 = 1.0f;
        } else {
            float fMax = Math.max(this.f43933b.e(), this.f43933b.c()) / 800.0f;
            if (_a.f44292c && (this.f43933b.e() > this.f43933b.c() * this.f43941j || this.f43933b.c() > this.f43933b.e() * this.f43941j)) {
                fMax = Math.min(this.f43933b.e(), this.f43933b.c()) / 860.0f;
            }
            mVarC = this.f43940i.d(this.f43933b, fMax).a().c();
            f7 = fMax;
        }
        if (mVarC == null) {
            return null;
        }
        C0646w c0646w = new C0646w(new com.huawei.hms.scankit.p.A(mVarC));
        Xa.a(this.f43932a);
        try {
            if (_a.f44290a) {
                c0646w.a(a(mVarC.b(), mVarC.c(), mVarC.a()));
            }
            com.huawei.hms.scankit.aiscan.common.x xVarA = oVar.a(c0646w, map);
            if (xVarA != null && xVarA.i() != null) {
                return a(xVarA, f7, 0, 0);
            }
            com.huawei.hms.scankit.aiscan.common.x xVar = (xVarA == null || xVarA.h() == null || xVarA.h().length < 3) ? null : new com.huawei.hms.scankit.aiscan.common.x(null, null, xVarA.h(), BarcodeFormat.QR_CODE);
            com.huawei.hms.scankit.aiscan.common.x xVar2 = xVar == null ? new com.huawei.hms.scankit.aiscan.common.x(null, null, null, BarcodeFormat.QR_CODE) : xVar;
            if (_a.f44292c) {
                xVar2 = a(oVar, mVarC, xVar2, map, f7, 0, 0);
            }
            if (xVar2 != null && xVar2.i() != null) {
                return xVar2;
            }
            if (xVar2 != null && xVar2.h() != null) {
                xVar = xVar2;
            }
            if (!_a.f44292c && xVar != null && xVar.h() != null && xVar.h().length >= 3) {
                a(xVar, f7, 0, 0);
                float fA = H.a(this.f43932a.c(), this.f43932a.a(), xVar.h());
                if (Math.abs(1.0f - fA) > 0.001d) {
                    this.f43937f = fA;
                    this.f43936e = true;
                }
            }
            return xVar;
        } catch (C0546a unused) {
        }
    }

    private com.huawei.hms.scankit.aiscan.common.x a(com.huawei.hms.scankit.aiscan.common.o oVar, com.huawei.hms.scankit.aiscan.common.m mVar, com.huawei.hms.scankit.aiscan.common.x xVar, Map<EnumC0549d, Object> map, float f7, int i7, int i8) {
        C0646w c0646w;
        com.huawei.hms.scankit.aiscan.common.x xVarA;
        if (!_a.f44290a) {
            return null;
        }
        try {
            try {
                c0646w = new C0646w(new com.huawei.hms.scankit.p.A(mVar));
                try {
                    com.huawei.hms.scankit.aiscan.common.x xVarA2 = oVar.a(c0646w, map);
                    if (xVarA2 != null && xVarA2.i() != null) {
                        return a(xVarA2, f7, i7, i8);
                    }
                    if (xVarA2 != null && xVarA2.h() != null && xVarA2.h().length >= 3) {
                        xVar.b(xVarA2.h());
                    }
                    if (xVar != null) {
                        try {
                            if (xVar.h() != null && xVar.h().length >= 3 && !_a.f44298i && (xVarA = a(c0646w, map, xVar, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d})) != null && xVarA.i() != null) {
                                return a(xVarA, f7, i7, i8);
                            }
                        } catch (C0546a unused) {
                        }
                    }
                    return a(c0646w, oVar, mVar, xVar, map, f7);
                } catch (C0546a unused2) {
                }
            } catch (C0546a unused3) {
                c0646w = null;
            }
        } catch (C0546a unused4) {
        }
    }

    private com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, com.huawei.hms.scankit.aiscan.common.o oVar, com.huawei.hms.scankit.aiscan.common.m mVar, com.huawei.hms.scankit.aiscan.common.x xVar, Map<EnumC0549d, Object> map, float f7) {
        com.huawei.hms.scankit.aiscan.common.x xVarA = null;
        try {
            Xa.a(this.f43932a, xVar);
            if (_a.f44292c && _a.f44307r[1]) {
                _a.f44304o = true;
                xVarA = oVar.a(this.f43933b, map);
                _a.f44304o = false;
                if (xVarA != null && xVarA.i() != null) {
                    return a(xVarA, f7, 0, 0);
                }
            }
        } catch (C0546a unused) {
            _a.f44304o = false;
        }
        float fE = c0646w.e() / c0646w.c();
        if (fE < 1.0f) {
            fE = 1.0f / fE;
        }
        if (!_a.f44298i && !_a.f44299j) {
            double d7 = fE;
            if (d7 > 1.27d && d7 < 1.272d) {
                _a.f44306q = true;
                try {
                    xVarA = oVar.a(new C0646w(new com.huawei.hms.scankit.p.B(mVar)), map);
                    if (xVarA != null && xVarA.i() != null) {
                        return a(xVarA, f7, 0, 0);
                    }
                } catch (C0546a unused2) {
                }
                _a.f44306q = false;
            }
        }
        return xVarA;
    }

    private com.huawei.hms.scankit.aiscan.common.x a(com.huawei.hms.scankit.aiscan.common.o oVar, com.huawei.hms.scankit.aiscan.common.m mVar, C0646w c0646w, Map<EnumC0549d, Object> map, float f7, L l6) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.x xVarA = null;
        if (_a.f44290a && !_a.f44291b) {
            try {
                C0646w c0646w2 = new C0646w(new com.huawei.hms.scankit.p.A(mVar));
                try {
                    xVarA = oVar.a(c0646w2, map);
                    if (xVarA != null && xVarA.i() != null) {
                        M.a(xVarA.h(), f7, l6);
                        return xVarA;
                    }
                } catch (C0546a unused) {
                }
                c0646w = c0646w2;
            } catch (C0546a unused2) {
            }
            if (xVarA != null && xVarA.h() != null && xVarA.h().length >= 3) {
                try {
                    xVarA = a(c0646w, map, xVarA, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d});
                    if (xVarA != null && xVarA.i() != null) {
                        M.a(xVarA.h(), f7, l6);
                        return xVarA;
                    }
                } catch (C0546a unused3) {
                }
            }
        }
        C0646w c0646w3 = new C0646w(new com.huawei.hms.scankit.p.B(mVar));
        try {
            com.huawei.hms.scankit.aiscan.common.x xVarA2 = oVar.a(c0646w3, map);
            if (xVarA2 != null && xVarA2.i() != null) {
                M.a(xVarA2.h(), f7, l6);
                return xVarA2;
            }
            throw C0546a.a();
        } catch (C0546a unused4) {
            if (_a.f44290a && !_a.f44291b && xVarA != null && xVarA.h() != null && xVarA.h().length >= 3 && (xVarA = a(c0646w3, map, xVarA, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d})) != null && xVarA.i() != null) {
                M.a(xVarA.h(), f7, l6);
            }
            return xVarA;
        }
    }

    public com.huawei.hms.scankit.aiscan.common.x a(List<BarcodeFormat> list, L l6) {
        com.huawei.hms.scankit.aiscan.common.x xVarA;
        com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
        HashMap map = new HashMap();
        map.put(EnumC0549d.f43716b, list);
        if (_a.f44292c) {
            map.put(EnumC0549d.f43717c, Boolean.valueOf(_a.f44292c));
        }
        try {
            if (l6 != null) {
                xVarA = oVar.a(this.f43933b, this.f43935d, map, this.f43940i, l6);
            } else {
                xVarA = oVar.a(this.f43933b, (C0646w) null, map, this.f43940i, (L) null);
            }
        } catch (C0546a unused) {
            xVarA = null;
        }
        if (xVarA != null || _a.f44291b || l6 == null || !_a.f44292c || l6.h() >= 0.8d) {
            return xVarA;
        }
        float fI = l6.i() % 180.0f;
        boolean z6 = false;
        boolean z7 = ((double) l6.c()) > ((double) this.f43933b.c()) * 0.97d && ((fI < 5.0f && fI > -5.0f) || fI < -175.0f || fI > 175.0f);
        if (l6.b() > ((double) this.f43933b.e()) * 0.97d && ((fI < 95.0f && fI > 85.0f) || (fI < -85.0f && fI > -95.0f))) {
            z6 = true;
        }
        if (!z7 && !z6) {
            return xVarA;
        }
        this.f43940i.a();
        try {
            return oVar.a(this.f43933b, (C0646w) null, map, this.f43940i, (L) null);
        } catch (C0546a unused2) {
            return xVarA;
        }
    }

    public List<L> a(int i7, boolean z6) {
        List<L> listA;
        C0646w c0646w;
        List<L> arrayList = new ArrayList<>();
        if (_a.f44290a) {
            boolean z7 = _a.f44291b;
            if (!z7) {
                byte[] bArrD = z.d();
                float[] fArrE = z.e();
                int iA = z.a();
                byte[] bArrB = z.b();
                byte[] bArrC = z.c();
                LoadOpencvJNIUtil.setModel(bArrD, bArrD.length, fArrE, iA, bArrB, bArrB.length, bArrC, bArrC.length);
                C0646w c0646wB = this.f43933b;
                long jCurrentTimeMillis = System.currentTimeMillis() % 10;
                boolean z8 = jCurrentTimeMillis % 2 == 0;
                boolean z9 = jCurrentTimeMillis % 3 == 0;
                if (i7 == 0 && !_a.f44292c && z8) {
                    c0646wB = c(this.f43933b);
                } else if (i7 == 0 && !_a.f44292c && z9) {
                    c0646wB = b(c(this.f43933b));
                } else {
                    float fA = this.f43932a.a() / this.f43932a.c();
                    if (fA > 1.35d) {
                        int iA2 = (int) (this.f43932a.a() / 1.3f);
                        this.f43943l = 0;
                        this.f43942k = (-(iA2 - this.f43932a.c())) / 2;
                        com.huawei.hms.scankit.aiscan.common.m mVar = this.f43932a;
                        c0646w = new C0646w(new com.huawei.hms.scankit.p.A(mVar.b(iA2, mVar.a(), -this.f43942k, -this.f43943l)));
                    } else if (1.0f / fA > 1.35d) {
                        int iC = (int) (this.f43932a.c() / 1.3f);
                        this.f43943l = (-(iC - this.f43932a.a())) / 2;
                        this.f43942k = 0;
                        com.huawei.hms.scankit.aiscan.common.m mVar2 = this.f43932a;
                        c0646w = new C0646w(new com.huawei.hms.scankit.p.A(mVar2.b(mVar2.c(), iC, -this.f43942k, -this.f43943l)));
                    }
                    c0646wB = c0646w;
                }
                listA = M.a(_a.f44291b, c0646wB, i7, z6);
            } else {
                listA = M.a(z7, this.f43933b, i7, z6);
            }
            arrayList = listA;
            b(arrayList);
        }
        return arrayList;
    }

    public void a(L l6) {
        try {
            if (_a.f44290a) {
                M.a(_a.f44291b, this.f43933b, l6);
                this.f43935d = l6.f44092l;
            }
        } catch (C0546a unused) {
        }
    }

    private com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, Map<EnumC0549d, Object> map, com.huawei.hms.scankit.aiscan.common.x xVar, double[] dArr) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.x xVarA;
        if (c0646w == null) {
            return null;
        }
        com.huawei.hms.scankit.aiscan.common.o oVar = new com.huawei.hms.scankit.aiscan.common.o();
        int[] iArr = {0, 0};
        byte[] bArrA = com.huawei.hms.scankit.aiscan.common.D.a(c0646w, map, xVar, iArr, dArr);
        int i7 = iArr[0];
        int i8 = iArr[1];
        com.huawei.hms.scankit.aiscan.common.r rVar = new com.huawei.hms.scankit.aiscan.common.r(bArrA, i7, i8, 0, 0, i7, i8, false);
        try {
            xVarA = oVar.a(new C0646w(new com.huawei.hms.scankit.p.A(rVar)), map);
            if (xVarA != null) {
                try {
                    if (xVarA.i() != null) {
                        com.huawei.hms.scankit.aiscan.common.z[] zVarArrA = com.huawei.hms.scankit.aiscan.common.D.a(xVarA.h(), c0646w.e(), c0646w.c(), dArr);
                        xVarA.a();
                        xVarA.b(zVarArrA);
                        return xVarA;
                    }
                } catch (C0546a unused) {
                    C0646w c0646w2 = new C0646w(new com.huawei.hms.scankit.p.B(rVar));
                    try {
                        com.huawei.hms.scankit.aiscan.common.x xVarA2 = oVar.a(c0646w2, map);
                        if (xVarA2 != null && xVarA2.i() != null) {
                            com.huawei.hms.scankit.aiscan.common.z[] zVarArrA2 = com.huawei.hms.scankit.aiscan.common.D.a(xVarA2.h(), c0646w.e(), c0646w.c(), dArr);
                            xVarA2.a();
                            xVarA2.b(zVarArrA2);
                            return xVarA2;
                        }
                        throw C0546a.a();
                    } catch (C0546a unused2) {
                        c0646w2.a(a(rVar.b(), rVar.c(), rVar.a()));
                        try {
                            com.huawei.hms.scankit.aiscan.common.x xVarA3 = oVar.a(c0646w2, map);
                            if (xVarA3 != null && xVarA3.i() != null) {
                                com.huawei.hms.scankit.aiscan.common.z[] zVarArrA3 = com.huawei.hms.scankit.aiscan.common.D.a(xVarA3.h(), c0646w.e(), c0646w.c(), dArr);
                                xVarA3.a();
                                xVarA3.b(zVarArrA3);
                                return xVarA3;
                            }
                            throw C0546a.a();
                        } catch (C0546a unused3) {
                            Log.e("DecodeProcessor", "rotatedQRBinarizer  AIScanException");
                            return xVarA;
                        }
                    }
                }
            }
            throw C0546a.a();
        } catch (C0546a unused4) {
            xVarA = xVar;
        }
    }

    private com.huawei.hms.scankit.aiscan.common.x a(com.huawei.hms.scankit.aiscan.common.x xVar, float f7, int i7, int i8) {
        if (xVar != null && xVar.h().length == 4 && (Math.abs(f7 - 1.0f) >= 1.0E-6f || i7 != 0 || i8 != 0)) {
            com.huawei.hms.scankit.aiscan.common.z[] zVarArr = new com.huawei.hms.scankit.aiscan.common.z[4];
            for (int i9 = 0; i9 < 4; i9++) {
                zVarArr[i9] = new com.huawei.hms.scankit.aiscan.common.z((xVar.h()[i9].b() * f7) + i7, (xVar.h()[i9].c() * f7) + i8);
            }
            xVar.a();
            xVar.a(zVarArr);
        }
        return xVar;
    }

    public static C0654y a(byte[] bArr, int i7, int i8) throws C0546a {
        byte[] bArrAdaptivebinary = LoadOpencvJNIUtil.adaptivebinary(bArr, i8, i7, 45);
        if (bArrAdaptivebinary != null) {
            C0654y c0654y = new C0654y(i7, i8);
            for (int i9 = 0; i9 < i8; i9++) {
                for (int i10 = 0; i10 < i7; i10++) {
                    if (bArrAdaptivebinary[(i9 * i7) + i10] == 0) {
                        c0654y.c(i10, i9);
                    }
                }
            }
            return c0654y;
        }
        throw C0546a.a();
    }

    public float a(C0646w c0646w) {
        byte[] bArrB = (c0646w == null || (c0646w.a() == null && c0646w.a().c() == null)) ? null : c0646w.a().c().b();
        if (bArrB == null) {
            return 1.0f;
        }
        int iE = c0646w.e();
        int iC = c0646w.c();
        long j7 = 0;
        for (int i7 = iC / 4; i7 < (iC * 3) / 4; i7++) {
            for (int i8 = iE / 4; i8 < (iE * 3) / 4; i8++) {
                j7 += (long) (bArrB[(i7 * iE) + i8] & 255);
            }
        }
        return (j7 / ((long) bArrB.length)) * 4;
    }

    public boolean a(List<L> list) {
        int i7;
        for (L l6 : list) {
            boolean z6 = l6.g() == 1.0f && ((double) l6.h()) > 0.7d;
            boolean z7 = l6.g() == 1.0f && ((double) l6.h()) > 0.4d;
            boolean z8 = l6.g() == 2.0f && ((double) l6.h()) > 0.7d;
            boolean z9 = l6.g() == 3.0f && ((double) l6.h()) > 0.7d;
            if (z7 || z8 || z9) {
                if (!z6 && !a(this.f43933b, l6) && (i7 = _a.f44296g) <= 4) {
                    _a.f44296g = i7 + 2;
                } else {
                    _a.f44296g = 0;
                    float fB = H.b(this.f43932a.c(), this.f43932a.a(), new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z(l6.d(), l6.e()), new com.huawei.hms.scankit.aiscan.common.z(l6.d() + l6.f(), l6.e()), new com.huawei.hms.scankit.aiscan.common.z(l6.d(), l6.e() + l6.c())});
                    if (fB > 1.001f) {
                        this.f43938g = fB;
                        this.f43936e = true;
                    }
                }
            }
        }
        return this.f43936e;
    }

    private static boolean a(C0646w c0646w, L l6) {
        if (_a.f44290a && !_a.f44291b) {
            float fD = l6.d();
            float fE = l6.e();
            float f7 = l6.f();
            float fC = l6.c();
            float f8 = fD - ((f7 * 0.2f) / 2.0f);
            if (f8 < 0.0f) {
                f8 = 0.0f;
            }
            float f9 = fE - ((0.2f * fC) / 2.0f);
            float f10 = f9 >= 0.0f ? f9 : 0.0f;
            float fE2 = (f7 * 1.2f) + f8;
            if (fE2 > c0646w.e()) {
                fE2 = c0646w.e();
            }
            float fC2 = (fC * 1.2f) + f10;
            if (fC2 > c0646w.c()) {
                fC2 = c0646w.c();
            }
            float f11 = fE2 - f8;
            float f12 = fC2 - f10;
            if (f11 < c0646w.e() / 2.0f && f12 < c0646w.c() / 2.0f) {
                for (L l7 : M.a(_a.f44291b, c0646w.a((int) f8, (int) f10, (int) f11, (int) f12), 0, true)) {
                    boolean z6 = l7.g() == 1.0f && ((double) l7.h()) > 0.5d;
                    boolean z7 = l6.g() == 2.0f && l7.g() == 2.0f && ((double) l7.h()) > 0.7d;
                    boolean z8 = l6.g() == 3.0f && l7.g() == 3.0f && ((double) l7.h()) > 0.7d;
                    if (z6 || z7 || z8) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }
}
