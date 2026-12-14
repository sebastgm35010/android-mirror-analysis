package com.google.android.libraries.navigation.internal.yv;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class ex extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {
    private static volatile com.google.android.libraries.navigation.internal.adh.dg T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ex f41816a;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public float L;
    public float M;
    public int N;
    public int O;
    public boolean P;
    public int Q = 3000;
    public int R = 3000;
    public int S = 25000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f41829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f41830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f41831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f41832q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f41833r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f41834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f41835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f41836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f41837v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f41838w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f41839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f41840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f41841z;

    static {
        ex exVar = new ex();
        f41816a = exVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ex.class, exVar);
    }

    private ex() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41816a, "\u0001*\u0000\u0002\u00013*\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bင\n\fင\u000b\rင\f\u000eဇ\r\u000fဇ\u000e\u0010ဇ\u000f\u0011င\u0010\u0012င\u0011\u0013ဇ\u0012\u0014င\u0013\u0016င\u0016\u001c᠌\u001c\u001d᠌\u001d\u001eင\u0015\u001fင\u001e င\u001f!င #င\"$င#%ဇ$&ဇ%(ဇ')ခ(*ခ)+ခ*,ခ+-᠌,.င-0ဇ/1င02င13င2", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m", "n", "o", "p", "q", "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "w", "y", com.umeng.analytics.pro.bc.aJ, ev.f41810a, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, com.google.android.libraries.navigation.internal.acv.ak.f14764a, "x", "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", et.f41804a, "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH});
        }
        if (i8 == 3) {
            return new ex();
        }
        if (i8 == 4) {
            return new es();
        }
        if (i8 == 5) {
            return f41816a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = T;
        if (bcVar == null) {
            synchronized (ex.class) {
                try {
                    bcVar = T;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41816a);
                        T = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
