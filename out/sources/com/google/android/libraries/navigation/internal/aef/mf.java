package com.google.android.libraries.navigation.internal.aef;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class mf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {
    private static volatile com.google.android.libraries.navigation.internal.adh.dg K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mf f17574a;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private com.google.android.libraries.navigation.internal.adh.cs Q;
    private com.google.android.libraries.navigation.internal.adh.cs R;
    private com.google.android.libraries.navigation.internal.adh.cs S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f17583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ls f17585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f17587n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.cs f17589p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f17590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17591r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ly f17592s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f17593t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f17594u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f17595v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f17596w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f17597x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f17598y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f17599z;

    static {
        mf mfVar = new mf();
        f17574a = mfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mf.class, mfVar);
    }

    private mf() {
        com.google.android.libraries.navigation.internal.adh.cs csVar = com.google.android.libraries.navigation.internal.adh.cs.f15184a;
        this.Q = csVar;
        this.f17589p = csVar;
        this.R = csVar;
        this.S = csVar;
        this.f17575b = 10080;
        this.f17576c = 43200;
        this.f17578e = true;
        this.f17581h = "https://www.google.com/maps/vt/";
        this.f17582i = "https://www.google.com/maps/vt/";
        this.f17583j = 15.0f;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f17584k = 30;
        this.f17587n = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f17593t = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17574a, "\u0001%\u0000\u0005\u0004¨%\u0004\u0000\u0000\u0004င\u0004\u0007င\b\bဇ\t\r᠌\u000e\u000fဇ\u0010\u0010ဈ\u0011\u0011ဈ\u0012\u0019ခ\u00174࠲8င,9ဉ-:ဇ.Rင\u0005ZဇJ[ဇ@\\2^2kငTrဉ\\vဇ^zဇb{ဇc}ဇe\u0085ဇj\u0092ငt\u0094ဇv\u0097ဇy\u0099ဇ{\u009aဇ|\u009bဇ}\u009cင~\u009dဇ\u007f¡ဇ\u0082¢ဇ\u0083¥ဇ\u0086§2¨ဇ\u0088", new Object[]{"L", "M", "N", "O", "P", "b", "d", "e", "f", lv.f17552a, "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "Q", mc.f17571a, ma.f17563a, "k", "l", "m", com.umeng.analytics.pro.bc.aL, "q", "o", "p", md.f17572a, "R", lu.f17551a, "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "w", "x", "y", com.umeng.analytics.pro.bc.aJ, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", ExifInterface.LATITUDE_SOUTH, me.f17573a, "J"});
        }
        if (i8 == 3) {
            return new mf();
        }
        if (i8 == 4) {
            return new lt();
        }
        if (i8 == 5) {
            return f17574a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = K;
        if (bcVar == null) {
            synchronized (mf.class) {
                try {
                    bcVar = K;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17574a);
                        K = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
