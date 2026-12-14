package com.google.android.libraries.navigation.internal.ps;

import android.util.SparseIntArray;
import androidx.core.math.MathUtils;
import com.google.android.libraries.navigation.internal.ace.el;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bn f32553a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f32554f = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ps.bn");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ai[] f32555g = new ai[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f32556h = new byte[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ai f32557i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ai[] f32559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f32560d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ai[] f32562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final byte[] f32563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f32564l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f32565m = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f32561e = null;

    static {
        bm[] bmVarArr = ai.f32374b;
        int i7 = er.f39868d;
        ai aiVar = new ai(true, true, true, true, true, true, bmVarArr, null, null, lr.f40142a);
        f32557i = aiVar;
        f32553a = h(aiVar);
    }

    public bn(long j7, ai[] aiVarArr, byte[] bArr, SparseIntArray sparseIntArray, boolean z6) {
        this.f32558b = j7;
        this.f32559c = aiVarArr == null ? f32555g : aiVarArr;
        this.f32563k = bArr == null ? f32556h : bArr;
        this.f32560d = sparseIntArray;
        this.f32562j = new ai[23];
        if (z6) {
            return;
        }
        for (int i7 = 0; i7 <= 22; i7++) {
            this.f32562j[i7] = g(i7);
        }
    }

    public static bn h(ai aiVar) {
        return i(aiVar, false);
    }

    public static bn i(ai aiVar, boolean z6) {
        return new bn(-1L, new ai[]{aiVar}, new byte[]{0}, null, z6);
    }

    private static float m(float f7, float f8, int i7, int i8, float f9) {
        if (i7 == i8) {
            return f7;
        }
        double d7 = i7;
        float fPow = (float) ((Math.pow(2.0d, f9) - Math.pow(2.0d, d7)) / (Math.pow(2.0d, i8) - Math.pow(2.0d, d7)));
        return (f8 * fPow) + (f7 * (1.0f - fPow));
    }

    private static int n(int i7, int i8, int i9, int i10, float f7) {
        if (i9 == i10) {
            return i7;
        }
        float f8 = (f7 - i9) / (i10 - i9);
        float f9 = 1.0f - f8;
        return Math.round(((i8 & 255) * f8) + ((i7 & 255) * f9)) | (Math.round((((i8 >> 16) & 255) * f8) + (((i7 >> 16) & 255) * f9)) << 16) | (Math.round((((i8 >> 24) & 255) * f8) + (((i7 >> 24) & 255) * f9)) << 24) | (Math.round((((i8 >> 8) & 255) * f8) + (((i7 >> 8) & 255) * f9)) << 8);
    }

    private static bm[] o(bm[] bmVarArr, bm[] bmVarArr2, int i7, int i8, float f7) {
        if (f7 == i7) {
            return bmVarArr;
        }
        float f8 = i8;
        if (f7 == f8) {
            return bmVarArr2;
        }
        bm[] bmVarArr3 = new bm[Math.max(bmVarArr.length, bmVarArr2.length)];
        int i9 = 0;
        while (true) {
            int length = bmVarArr.length;
            int length2 = bmVarArr2.length;
            if (i9 >= Math.max(length, length2)) {
                return bmVarArr3;
            }
            bm bmVar = i9 < length ? bmVarArr[i9] : bm.f32539a;
            bm bmVar2 = i9 < length2 ? bmVarArr2[i9] : bm.f32539a;
            int iN = n(bmVar.f32541b, bmVar2.f32541b, i7, i8, f7);
            int iN2 = n(bmVar.f32542c, bmVar2.f32542c, i7, i8, f7);
            float fM = m(bmVar.f32543d, bmVar2.f32543d, i7, i8, f7);
            float fM2 = m(bmVar.f32547h, bmVar2.f32547h, i7, i8, f7);
            float fM3 = m(bmVar.f32551l, bmVar2.f32551l, i7, i8, f7);
            float fM4 = m(bmVar.f32552m, bmVar2.f32552m, i7, i8, f7);
            if (f7 < f8) {
                bmVar2 = bmVar;
            }
            bmVarArr3[i9] = new bm(iN, iN2, fM, bmVar.f32544e, fM2, bmVar2.f32548i, fM3, fM4, bmVar2.f32549j, bmVar2.f32550k);
            i9++;
        }
    }

    @Deprecated
    public final byte a(int i7) {
        return this.f32563k[i7];
    }

    public final int b() {
        return this.f32559c.length;
    }

    public final int c(int i7) {
        int i8 = 0;
        if (this.f32559c.length == 0) {
            return 0;
        }
        int length = f(i7).f32387o.length;
        if (length != 0) {
            while (true) {
                int i9 = i8 + i7;
                if (i9 >= 23 || f(i9).f32387o.length != length) {
                    break;
                }
                i8++;
            }
        }
        return i8;
    }

    public final ai d() {
        ai[] aiVarArr = this.f32559c;
        return aiVarArr.length == 0 ? f32557i : aiVarArr[0];
    }

    public final ai e(float f7) {
        ai aiVar;
        float fClamp = MathUtils.clamp(f7, 0.0f, 22.0f);
        int iRound = Math.round(fClamp);
        return (fClamp != ((float) iRound) || (aiVar = this.f32562j[iRound]) == null) ? g(fClamp) : aiVar;
    }

    public final ai f(int i7) {
        return e(i7);
    }

    public final ai g(float f7) {
        ai[] aiVarArr;
        byte b7;
        float fClamp = MathUtils.clamp(f7, 1.0f, 22.0f);
        int i7 = 0;
        byte b8 = 0;
        int i8 = -1;
        while (true) {
            aiVarArr = this.f32559c;
            if (i7 >= aiVarArr.length) {
                b7 = 23;
                i7 = -1;
                break;
            }
            b7 = this.f32563k[i7];
            if (b7 > fClamp) {
                break;
            }
            b8 = b7;
            i8 = i7;
            i7++;
        }
        if (i8 == -1) {
            ah ahVarF = f32557i.f();
            ahVarF.f32368v = d().H;
            return new ai(ahVarF);
        }
        int i9 = i7 == -1 ? i8 : i7;
        if (i7 == -1) {
            b7 = b8;
        }
        ai aiVar = aiVarArr[i8];
        ai aiVar2 = aiVarArr[i9];
        ah ahVar = new ah();
        int i10 = aiVar.f32382j;
        if (i10 != 0) {
            ahVar.f32353g = n(i10, aiVar2.f32382j, b8, b7, fClamp);
        }
        ahVar.f32347a = aiVar.f32376d;
        bm[] bmVarArr = aiVar.f32386n;
        if (bmVarArr.length > 0) {
            bm[] bmVarArr2 = aiVar2.f32386n;
            if (bmVarArr2.length <= 0) {
                bmVarArr2 = bmVarArr;
            }
            ahVar.f32356j = o(bmVarArr, bmVarArr2, b8, b7, fClamp);
        }
        ahVar.f32348b = aiVar.f32377e;
        ahVar.f32369w = aiVar.I;
        if (!aiVar.M.c()) {
            ahVar.A = aiVar.M;
        }
        if (aiVar.h()) {
            ahVar.B = (int) fClamp;
            ahVar.C = aiVar.O;
            ahVar.T = aiVar.T;
            ahVar.U = aiVar.U;
            ahVar.V = aiVar.V;
        }
        if (aiVar2.h() && b7 - fClamp <= 1.0f) {
            ahVar.D = (int) (1.0f + fClamp);
            ahVar.E = aiVar2.O;
            ahVar.W = aiVar2.T;
            ahVar.X = aiVar2.U;
            ahVar.Y = aiVar2.V;
        } else if (aiVar.h()) {
            ahVar.D = (int) (1.0f + fClamp);
            ahVar.E = aiVar.O;
            ahVar.W = aiVar.T;
            ahVar.X = aiVar.U;
            ahVar.Y = aiVar.V;
        }
        int i11 = aiVar.K;
        if (i11 != aiVar2.K) {
            ((com.google.android.libraries.navigation.internal.ye.h) f32554f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1040)).t("lineStrokeRenderingAttributes mismatch for zoom: %d, and zoom: %d", b8, b7);
        } else {
            ahVar.f32371y = i11;
        }
        int i12 = aiVar.L;
        if (i12 != aiVar2.L) {
            ((com.google.android.libraries.navigation.internal.ye.h) f32554f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1039)).t("areaStrokeRenderingAttributes mismatch for zoom: %d, and zoom: %d", b8, b7);
        } else {
            ahVar.f32372z = i12;
        }
        if (aiVar.q()) {
            o oVar = (o) aiVar.f32390r;
            o oVar2 = (o) (aiVar2.q() ? aiVar2.f32390r : aiVar.f32390r);
            ahVar.f32360n = bv.i(n(oVar.f32756a, oVar2.f32756a, b8, b7, fClamp), n(oVar.f32757b, oVar2.f32757b, b8, b7, fClamp), oVar.f32758c, oVar.f32759d, oVar.f32760e, oVar.f32761f, oVar.f32762g, oVar.f32763h);
        }
        if (aiVar.p()) {
            ahVar.f32361o = aiVar.f32391s;
        }
        if (aiVar.i()) {
            ahVar.f32362p = aiVar.f32392t;
        }
        float f8 = aiVar.C;
        if (f8 != 0.0f) {
            ahVar.f32363q = f8;
        }
        float f9 = aiVar.D;
        if (f9 != 0.0f) {
            ahVar.f32364r = f9;
        }
        float f10 = aiVar.E;
        if (f10 != 0.0f) {
            ahVar.f32365s = f10;
        }
        el elVar = aiVar.f32393u;
        if (elVar != null) {
            ahVar.F = elVar;
        }
        com.google.android.libraries.navigation.internal.ace.ai aiVar3 = aiVar.f32394v;
        if (aiVar3 != null) {
            ahVar.G = aiVar3;
        }
        ahVar.H = aiVar.f32395w;
        if (aiVar.n()) {
            ahVar.I = aiVar.f32396x;
        }
        if (!aiVar.f32397y.isEmpty()) {
            ahVar.J = aiVar.f32397y;
        }
        if (aiVar.o()) {
            ahVar.K = aiVar.f32398z;
        }
        com.google.android.libraries.navigation.internal.ace.n nVar = aiVar.A;
        if (nVar != null) {
            ahVar.a(nVar);
        }
        ahVar.M = aiVar.B;
        ahVar.f32349c = aiVar.f32378f;
        bm[] bmVarArr3 = aiVar.f32387o;
        if (bmVarArr3.length > 0) {
            bm[] bmVarArr4 = aiVar2.f32387o;
            if (bmVarArr4.length <= 0) {
                bmVarArr4 = bmVarArr3;
            }
            ahVar.f32357k = o(bmVarArr3, bmVarArr4, b8, b7, fClamp);
        }
        if (aiVar.t()) {
            ahVar.f32366t = n(aiVar.e(), aiVar2.t() ? aiVar2.e() : aiVar.e(), b8, b7, fClamp);
        }
        ahVar.f32352f = aiVar.f32381i;
        if (aiVar.s()) {
            ahVar.f32354h = n(aiVar.f32385m, aiVar2.s() ? aiVar2.f32385m : aiVar.f32385m, b8, b7, fClamp);
            if (aiVar.m()) {
                ahVar.O = Float.valueOf(aiVar.d());
            }
            if (aiVar.k()) {
                ahVar.P = Float.valueOf(aiVar.b());
            }
            if (aiVar.l()) {
                ahVar.Q = Float.valueOf(aiVar.c());
            }
            if (aiVar.j()) {
                ahVar.R = Float.valueOf(aiVar.a());
            }
        }
        if (aiVar.r()) {
            ahVar.N = n(aiVar.R, aiVar2.r() ? aiVar2.R : aiVar.R, b8, b7, fClamp);
        }
        bm[] bmVarArr5 = aiVar.f32388p;
        if (bmVarArr5.length > 0) {
            bm[] bmVarArr6 = aiVar2.f32388p;
            if (bmVarArr6.length <= 0) {
                bmVarArr6 = bmVarArr5;
            }
            ahVar.f32358l = o(bmVarArr5, bmVarArr6, b8, b7, fClamp);
        }
        ahVar.f32350d = aiVar.f32379g;
        ahVar.f32367u = aiVar.G;
        ahVar.f32351e = aiVar.f32380h;
        ahVar.f32355i = n(aiVar.f32383k, aiVar2.f32383k, b8, b7, fClamp);
        bm bmVar = aiVar.f32389q;
        bm bmVar2 = aiVar2.f32389q;
        if (bmVar != null && bmVar2 != null) {
            ahVar.f32359m = o(new bm[]{bmVar}, new bm[]{bmVar2}, b8, b7, fClamp)[0];
        }
        float f11 = aiVar.f32384l;
        if (f11 > 0.0f) {
            ahVar.S = (int) m(f11, aiVar2.f32384l, b8, b7, fClamp);
        }
        ahVar.f32368v = aiVar.H;
        ai aiVar4 = new ai(ahVar);
        return aiVar4.equals(aiVar) ? aiVar : aiVar4;
    }

    public final bn j(com.google.android.libraries.navigation.internal.acg.bo boVar) {
        Map map = this.f32561e;
        if (map != null) {
            return (bn) map.get(boVar);
        }
        return null;
    }

    public final boolean k() {
        if (this.f32564l == null) {
            this.f32564l = Boolean.FALSE;
            int i7 = 0;
            while (true) {
                ai[] aiVarArr = this.f32559c;
                if (i7 >= aiVarArr.length) {
                    break;
                }
                for (bm bmVar : aiVarArr[i7].f32387o) {
                    if (bmVar.d()) {
                        this.f32564l = Boolean.TRUE;
                        return true;
                    }
                }
                i7++;
            }
        }
        return this.f32564l.booleanValue();
    }

    public final void l() {
        if (this.f32565m) {
            return;
        }
        for (int length = this.f32559c.length - 2; length >= 0; length--) {
            ai[] aiVarArr = this.f32559c;
            ai aiVar = aiVarArr[length];
            int length2 = aiVar.f32387o.length;
            int i7 = length + 1;
            ai aiVar2 = aiVarArr[i7];
            int length3 = aiVar2.f32387o.length;
            if (length2 < length3) {
                aiVarArr[length] = aiVar.g(aiVar2);
            } else if (length2 > length3) {
                aiVarArr[i7] = aiVar2.g(aiVar);
            }
        }
        this.f32565m = true;
    }
}
