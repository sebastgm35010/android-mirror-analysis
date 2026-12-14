package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ej;
import com.google.android.libraries.navigation.internal.ace.el;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f32373a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final bm[] f32374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ai f32375c;
    public final com.google.android.libraries.navigation.internal.ace.n A;
    public final int B;
    public final float C;
    public final float D;
    public final float E;
    public int F;
    public final float[] G;
    public final int H;
    public final float I;
    public final Object J;
    public final int K;
    public final int L;
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.n M;
    public final int N;
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.n O;
    public final int P;
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.n Q;
    public final int R;
    public Integer S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    private final float Z;
    private final Float aa;
    private final Float ab;
    private final Float ac;
    private final Float ad;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f32378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f32381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f32382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f32383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f32384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f32385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final bm[] f32386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final bm[] f32387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final bm[] f32388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final bm f32389q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final bv f32390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final bt f32391s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ab f32392t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final el f32393u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.ai f32394v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f32395w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.b f32396x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final er f32397y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ej f32398z;

    static {
        bm[] bmVarArr = new bm[0];
        f32374b = bmVarArr;
        bv bvVar = bv.f32584m;
        bt btVar = bt.f32579p;
        int i7 = er.f39868d;
        f32375c = new ai(false, false, false, false, false, false, bmVarArr, bvVar, btVar, lr.f40142a);
    }

    public ai(ah ahVar) {
        this.J = new Object();
        this.S = null;
        this.f32376d = ahVar.f32347a;
        this.f32377e = ahVar.f32348b;
        this.f32378f = ahVar.f32349c;
        this.f32379g = ahVar.f32350d;
        this.f32380h = ahVar.f32351e;
        this.f32381i = ahVar.f32352f;
        this.f32382j = ahVar.f32353g;
        this.f32385m = ahVar.f32354h;
        this.f32386n = ahVar.f32356j;
        this.f32387o = ahVar.f32357k;
        this.f32388p = ahVar.f32358l;
        this.f32383k = ahVar.f32355i;
        this.f32389q = ahVar.f32359m;
        this.f32390r = ahVar.f32360n;
        this.f32391s = ahVar.f32361o;
        this.f32392t = ahVar.f32362p;
        this.C = ahVar.f32363q;
        this.D = ahVar.f32364r;
        this.E = ahVar.f32365s;
        this.F = ahVar.f32366t;
        this.G = ahVar.f32367u;
        this.H = ahVar.f32368v;
        this.I = ahVar.f32369w;
        this.Z = ahVar.f32370x;
        this.K = ahVar.f32371y;
        this.L = ahVar.f32372z;
        this.M = ahVar.A;
        this.N = ahVar.B;
        this.O = ahVar.C;
        this.T = ahVar.T;
        this.U = ahVar.U;
        this.V = ahVar.V;
        this.P = ahVar.D;
        this.Q = ahVar.E;
        this.W = ahVar.W;
        this.X = ahVar.X;
        this.Y = ahVar.Y;
        this.f32393u = ahVar.F;
        this.f32394v = ahVar.G;
        this.f32395w = ahVar.H;
        this.f32396x = ahVar.I;
        this.f32397y = ahVar.J;
        this.f32398z = ahVar.K;
        this.A = ahVar.L;
        this.B = ahVar.M;
        this.R = ahVar.N;
        this.aa = ahVar.O;
        this.ab = ahVar.P;
        this.ac = ahVar.Q;
        this.ad = ahVar.R;
        this.f32384l = ahVar.S;
    }

    private static int u(int i7, int i8) {
        return Math.abs(com.google.android.libraries.navigation.internal.qw.b.b(i7) - com.google.android.libraries.navigation.internal.qw.b.b(i8)) + Math.abs(com.google.android.libraries.navigation.internal.qw.b.e(i7) - com.google.android.libraries.navigation.internal.qw.b.e(i8)) + Math.abs(com.google.android.libraries.navigation.internal.qw.b.d(i7) - com.google.android.libraries.navigation.internal.qw.b.d(i8)) + Math.abs(com.google.android.libraries.navigation.internal.qw.b.c(i7) - com.google.android.libraries.navigation.internal.qw.b.c(i8));
    }

    private static void v(int[] iArr, bm[] bmVarArr, bm[] bmVarArr2, ag agVar) {
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 <= bmVarArr.length; i10++) {
            while (i8 < iArr.length && iArr[i8] == i10) {
                i8++;
                i9++;
            }
            if (i10 < bmVarArr.length) {
                int i11 = i9 + 1;
                bm bmVar = bmVarArr[i10];
                bm bmVar2 = bmVarArr2[i9];
                int iU = (u(bmVar.f32541b, bmVar2.f32541b) + u(bmVar.f32542c, bmVar2.f32542c)) / 2;
                if (bmVar.c() != bmVar2.c()) {
                    iU += 2048;
                }
                i7 += iU;
                i9 = i11;
            }
        }
        if (i7 < agVar.f32346b) {
            agVar.f32346b = i7;
            System.arraycopy(iArr, 0, agVar.f32345a, 0, iArr.length);
        }
    }

    public final float a() {
        Float f7 = this.ad;
        if (f7 != null) {
            return f7.floatValue();
        }
        return 0.0f;
    }

    public final float b() {
        Float f7 = this.ab;
        if (f7 != null) {
            return f7.floatValue();
        }
        return 0.0f;
    }

    public final float c() {
        Float f7 = this.ac;
        if (f7 != null) {
            return f7.floatValue();
        }
        return 0.0f;
    }

    public final float d() {
        Float f7 = this.aa;
        if (f7 != null) {
            return f7.floatValue();
        }
        return 0.0f;
    }

    public final int e() {
        int i7;
        synchronized (this.J) {
            i7 = this.F;
        }
        return i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ai.class != obj.getClass()) {
            return false;
        }
        ai aiVar = (ai) obj;
        if (this.f32376d != aiVar.f32376d || this.f32377e != aiVar.f32377e || this.f32378f != aiVar.f32378f || this.f32379g != aiVar.f32379g || this.f32380h != aiVar.f32380h || this.f32381i != aiVar.f32381i || this.f32382j != aiVar.f32382j || this.f32385m != aiVar.f32385m || this.f32383k != aiVar.f32383k || !Arrays.equals(this.f32386n, aiVar.f32386n) || !Arrays.equals(this.f32387o, aiVar.f32387o) || !Arrays.equals(this.f32388p, aiVar.f32388p)) {
            return false;
        }
        bm bmVar = this.f32389q;
        if (bmVar == null) {
            if (aiVar.f32389q != null) {
                return false;
            }
        } else if (!bmVar.equals(aiVar.f32389q)) {
            return false;
        }
        bt btVar = this.f32391s;
        if (btVar == null) {
            if (aiVar.f32391s != null) {
                return false;
            }
        } else if (!btVar.equals(aiVar.f32391s)) {
            return false;
        }
        bv bvVar = this.f32390r;
        if (bvVar == null) {
            if (aiVar.f32390r != null) {
                return false;
            }
        } else if (!bvVar.equals(aiVar.f32390r)) {
            return false;
        }
        if (this.H != aiVar.H) {
            return false;
        }
        ab abVar = this.f32392t;
        if (abVar == null) {
            if (aiVar.f32392t != null) {
                return false;
            }
        } else if (!abVar.equals(aiVar.f32392t)) {
            return false;
        }
        if (this.C != aiVar.C || this.D != aiVar.D || this.E != aiVar.E || e() != aiVar.e() || !Arrays.equals(this.G, aiVar.G) || !this.M.equals(aiVar.M) || this.N != aiVar.N || !this.O.equals(aiVar.O)) {
            return false;
        }
        int i7 = this.T;
        boolean z6 = i7 == aiVar.T;
        if (i7 == 0) {
            throw null;
        }
        if (!z6) {
            return false;
        }
        int i8 = this.U;
        boolean z7 = i8 == aiVar.U;
        if (i8 == 0) {
            throw null;
        }
        if (!z7) {
            return false;
        }
        int i9 = this.V;
        boolean z8 = i9 == aiVar.V;
        if (i9 == 0) {
            throw null;
        }
        if (!z8 || this.P != aiVar.P || !this.Q.equals(aiVar.Q)) {
            return false;
        }
        int i10 = this.W;
        boolean z9 = i10 == aiVar.W;
        if (i10 == 0) {
            throw null;
        }
        if (!z9) {
            return false;
        }
        int i11 = this.X;
        boolean z10 = i11 == aiVar.X;
        if (i11 == 0) {
            throw null;
        }
        if (!z10) {
            return false;
        }
        int i12 = this.Y;
        boolean z11 = i12 == aiVar.Y;
        if (i12 != 0) {
            return z11 && com.google.android.libraries.navigation.internal.ya.am.a(this.f32393u, aiVar.f32393u) && com.google.android.libraries.navigation.internal.ya.am.a(this.f32394v, aiVar.f32394v) && this.f32395w == aiVar.f32395w && com.google.android.libraries.navigation.internal.ya.am.a(this.f32396x, aiVar.f32396x) && ht.i(this.f32397y, aiVar.f32397y) && com.google.android.libraries.navigation.internal.ya.am.a(this.f32398z, aiVar.f32398z) && this.R == aiVar.R && com.google.android.libraries.navigation.internal.ya.am.a(this.aa, aiVar.aa) && com.google.android.libraries.navigation.internal.ya.am.a(this.ab, aiVar.ab) && com.google.android.libraries.navigation.internal.ya.am.a(this.ad, aiVar.ad) && com.google.android.libraries.navigation.internal.ya.am.a(this.ac, aiVar.ac);
        }
        throw null;
    }

    public final ah f() {
        ah ahVar = new ah();
        ahVar.f32347a = this.f32376d;
        ahVar.f32348b = this.f32377e;
        ahVar.f32349c = this.f32378f;
        ahVar.f32350d = this.f32379g;
        ahVar.f32351e = this.f32380h;
        ahVar.f32352f = this.f32381i;
        ahVar.f32353g = this.f32382j;
        ahVar.f32354h = this.f32385m;
        ahVar.f32356j = this.f32386n;
        ahVar.f32357k = this.f32387o;
        ahVar.f32358l = this.f32388p;
        ahVar.f32355i = this.f32383k;
        ahVar.f32359m = this.f32389q;
        ahVar.S = this.f32384l;
        ahVar.f32360n = this.f32390r;
        ahVar.f32361o = this.f32391s;
        ahVar.f32362p = this.f32392t;
        ahVar.f32363q = this.C;
        ahVar.f32364r = this.D;
        ahVar.f32365s = this.E;
        ahVar.f32367u = this.G;
        ahVar.f32368v = this.H;
        ahVar.f32369w = this.I;
        ahVar.f32370x = this.Z;
        ahVar.f32371y = this.K;
        ahVar.f32372z = this.L;
        ahVar.A = this.M;
        ahVar.B = this.N;
        ahVar.C = this.O;
        ahVar.T = this.T;
        ahVar.U = this.U;
        ahVar.V = this.V;
        ahVar.D = this.P;
        ahVar.E = this.Q;
        ahVar.W = this.W;
        ahVar.X = this.X;
        ahVar.Y = this.Y;
        ahVar.F = this.f32393u;
        ahVar.G = this.f32394v;
        ahVar.H = this.f32395w;
        ahVar.I = this.f32396x;
        ahVar.J = this.f32397y;
        ahVar.K = this.f32398z;
        ahVar.a(this.A);
        ahVar.M = this.B;
        ahVar.N = this.R;
        ahVar.O = this.aa;
        ahVar.P = this.ab;
        ahVar.Q = this.ac;
        ahVar.R = this.ad;
        synchronized (this.J) {
            ahVar.f32366t = this.F;
        }
        return ahVar;
    }

    public final ai g(ai aiVar) {
        bm[] bmVarArr = this.f32387o;
        bm[] bmVarArr2 = aiVar.f32387o;
        int length = bmVarArr.length;
        int length2 = bmVarArr2.length;
        if (length >= length2) {
            return this;
        }
        int i7 = length2 - length;
        int[] iArr = new int[i7];
        ag agVar = new ag(i7);
        for (int i8 = 0; i8 <= length; i8++) {
            iArr[0] = i8;
            if (i7 > 1) {
                for (int i9 = i8; i9 <= length; i9++) {
                    iArr[1] = i9;
                    if (i7 > 2) {
                        for (int i10 = i9; i10 <= length; i10++) {
                            iArr[2] = i10;
                            if (i7 > 3) {
                                for (int i11 = i10; i11 <= length; i11++) {
                                    iArr[3] = i11;
                                    v(iArr, bmVarArr, bmVarArr2, agVar);
                                }
                            } else {
                                v(iArr, bmVarArr, bmVarArr2, agVar);
                            }
                        }
                    } else {
                        v(iArr, bmVarArr, bmVarArr2, agVar);
                    }
                }
            } else {
                v(iArr, bmVarArr, bmVarArr2, agVar);
            }
        }
        if (agVar.f32346b == Integer.MAX_VALUE) {
            throw new IllegalStateException("Couldn't find best insertion indices");
        }
        bm[] bmVarArr3 = new bm[length2];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 <= length; i14++) {
            while (true) {
                int[] iArr2 = agVar.f32345a;
                if (i12 >= iArr2.length || iArr2[i12] != i14) {
                    break;
                }
                bm bmVar = bmVarArr2[i13];
                int i15 = bmVar.f32541b;
                int i16 = bmVar.f32542c;
                float f7 = bmVar.f32547h;
                int[] iArr3 = f32373a;
                com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b;
                bmVarArr3[i13] = new bm(i15, i16, 0.0f, iArr3, f7, nVar, 0.0f, 0.0f, nVar, nVar);
                i12++;
                i13++;
            }
            if (i14 < length) {
                bmVarArr3[i13] = bmVarArr[i14];
                i13++;
            }
        }
        ah ahVarF = f();
        ahVarF.f32357k = bmVarArr3;
        return new ai(ahVarF);
    }

    public final boolean h() {
        return (this.O.c() && this.Q.c()) ? false : true;
    }

    public final int hashCode() {
        int i7;
        if (this.S == null) {
            boolean z6 = this.f32376d;
            boolean z7 = this.f32377e;
            boolean z8 = this.f32378f;
            boolean z9 = this.f32379g;
            boolean z10 = this.f32380h;
            boolean z11 = this.f32381i;
            int i8 = this.f32382j;
            int i9 = this.f32385m;
            int i10 = this.f32383k;
            bm[] bmVarArr = this.f32386n;
            int i11 = true != z6 ? 1237 : 1231;
            int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((i11 + 31) * 31) + (true != z7 ? 1237 : 1231)) * 31) + (true != z8 ? 1237 : 1231)) * 31) + (true != z9 ? 1237 : 1231)) * 31) + (true != z10 ? 1237 : 1231)) * 31) + (true != z11 ? 1237 : 1231)) * 31) + i8) * 31) + i9) * 31) + i10) * 31) + Arrays.hashCode(bmVarArr)) * 31) + Arrays.hashCode(this.f32387o)) * 31) + Arrays.hashCode(this.f32388p)) * 31) + Arrays.hashCode(new Object[]{this.f32389q})) * 31) + Arrays.hashCode(new Object[]{this.f32390r})) * 31) + Arrays.hashCode(new Object[]{this.f32391s})) * 31) + Arrays.hashCode(new Object[]{this.f32392t})) * 31) + Arrays.hashCode(new Object[]{Float.valueOf(this.C)})) * 31) + Arrays.hashCode(new Object[]{Float.valueOf(this.D)})) * 31) + Arrays.hashCode(new Object[]{Float.valueOf(this.E)})) * 31) + Arrays.hashCode(new Object[]{this.f32393u})) * 31) + Arrays.hashCode(new Object[]{this.f32394v})) * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.f32395w)})) * 31) + Arrays.hashCode(new Object[]{this.f32396x})) * 31) + this.f32397y.hashCode()) * 31) + Arrays.hashCode(new Object[]{this.f32398z})) * 31) + Arrays.hashCode(new Object[]{this.M})) * 31) + this.N) * 31) + Arrays.hashCode(new Object[]{this.O})) * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.T)})) * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.U)})) * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.V)})) * 31) + this.P) * 31) + Arrays.hashCode(new Object[]{this.Q})) * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.W)})) * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.X)})) * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.Y)});
            synchronized (this.J) {
                i7 = (iHashCode * 31) + this.F;
            }
            int iHashCode2 = ((((i7 * 31) + Arrays.hashCode(this.G)) * 31) + this.H) * 31;
            int i12 = this.R;
            Float f7 = this.aa;
            int iHashCode3 = iHashCode2 + i12;
            if (f7 != null) {
                iHashCode3 = (iHashCode3 * 31) + f7.hashCode();
            }
            Float f8 = this.ab;
            if (f8 != null) {
                iHashCode3 = (iHashCode3 * 31) + f8.hashCode();
            }
            Float f9 = this.ad;
            if (f9 != null) {
                iHashCode3 = (iHashCode3 * 31) + f9.hashCode();
            }
            Float f10 = this.ac;
            if (f10 != null) {
                iHashCode3 = (iHashCode3 * 31) + f10.hashCode();
            }
            this.S = Integer.valueOf(iHashCode3);
        }
        return this.S.intValue();
    }

    public final boolean i() {
        return this.f32392t != null;
    }

    public final boolean j() {
        return this.ad != null;
    }

    public final boolean k() {
        return this.ab != null;
    }

    public final boolean l() {
        return this.ac != null;
    }

    public final boolean m() {
        return this.aa != null;
    }

    public final boolean n() {
        return this.f32396x != null;
    }

    public final boolean o() {
        return this.f32398z != null;
    }

    public final boolean p() {
        return this.f32391s != null;
    }

    public final boolean q() {
        return this.f32390r != null;
    }

    public final boolean r() {
        return this.R != 0;
    }

    public final boolean s() {
        return this.f32385m != 0;
    }

    public final boolean t() {
        boolean z6;
        synchronized (this.J) {
            z6 = this.F != 0;
        }
        return z6;
    }

    protected ai(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, bm[] bmVarArr, bv bvVar, bt btVar, er erVar) {
        this.J = new Object();
        this.S = null;
        this.f32376d = z6;
        this.f32377e = z7;
        this.f32378f = z8;
        this.f32379g = z9;
        this.f32380h = z10;
        this.f32381i = z11;
        this.f32382j = 0;
        this.f32385m = 0;
        this.f32386n = bmVarArr;
        this.f32387o = bmVarArr;
        this.f32383k = 0;
        this.f32384l = 0.0f;
        this.f32389q = null;
        this.f32388p = bmVarArr;
        this.f32390r = bvVar;
        this.f32391s = btVar;
        this.f32392t = null;
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = 0.0f;
        this.f32398z = null;
        this.F = 0;
        this.G = null;
        this.H = 0;
        this.I = 0.375f;
        this.Z = 0.375f;
        this.K = 0;
        this.L = 0;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b;
        this.M = nVar;
        this.N = -1;
        this.O = nVar;
        int i7 = com.google.android.libraries.navigation.internal.ace.ax.f11514a;
        this.T = i7;
        int i8 = com.google.android.libraries.navigation.internal.ace.at.f11504a;
        this.U = i8;
        int i9 = com.google.android.libraries.navigation.internal.ace.av.f11509a;
        this.V = i9;
        this.P = -1;
        this.Q = nVar;
        this.W = i7;
        this.X = i8;
        this.Y = i9;
        this.f32396x = null;
        this.f32397y = erVar;
        this.f32393u = null;
        this.f32394v = null;
        this.f32395w = 0;
        this.A = null;
        this.B = 0;
        this.R = 0;
        this.aa = null;
        this.ab = null;
        this.ac = null;
        this.ad = null;
    }
}
