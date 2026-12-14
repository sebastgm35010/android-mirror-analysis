package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bt extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bt f11013a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile dg f11014m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11022i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11023j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11024k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11025l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11026n;

    static {
        bt btVar = new bt();
        f11013a = btVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bt.class, btVar);
    }

    private bt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11013a, "\u0004\u000b\u0000\u0001\u0002\f\u000b\u0000\u0000\u0000\u0002ဂ\u0002\u0003င\u0005\u0004ဇ\u0006\u0005ဇ\u0007\u0006င\b\u0007င\t\bင\n\tင\u000b\nဂ\u0001\u000bဂ\u0003\fင\u0004", new Object[]{"n", com.umeng.analytics.pro.bc.aL, "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "b", "d", "e"});
        }
        if (i8 == 3) {
            return new bt();
        }
        if (i8 == 4) {
            return new bs();
        }
        if (i8 == 5) {
            return f11013a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11014m;
        if (bcVar == null) {
            synchronized (bt.class) {
                try {
                    bcVar = f11014m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11013a);
                        f11014m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
