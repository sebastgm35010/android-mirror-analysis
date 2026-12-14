package com.google.android.libraries.navigation.internal.ace;

import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class cr extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cr f11706a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11707p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11708b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11710d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11718l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11721o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private byte f11722q = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11709c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11711e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11712f = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11719m = ViewCompat.MEASURED_STATE_MASK;

    static {
        cr crVar = new cr();
        f11706a = crVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cr.class, crVar);
    }

    private cr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11722q);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11706a, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0003\u0003င\u0004\u0004င\u0005\u0005င\u0002\u0006ဆ\n\u0007ဆ\f\bဋ\u0001\tင\u0006\nင\u0007\u000bင\b\fင\t\rဋ\u000b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "f", "g", com.umeng.analytics.pro.bc.aM, "e", "m", "o", "d", com.umeng.analytics.pro.bc.aI, "j", "k", "l", "n"});
        }
        if (i8 == 3) {
            return new cr();
        }
        if (i8 == 4) {
            return new cq();
        }
        if (i8 == 5) {
            return f11706a;
        }
        if (i8 != 6) {
            this.f11722q = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11707p;
        if (bcVar == null) {
            synchronized (cr.class) {
                try {
                    bcVar = f11707p;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11706a);
                        f11707p = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
