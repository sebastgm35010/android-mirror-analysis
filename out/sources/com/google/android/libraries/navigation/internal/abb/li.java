package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class li extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final li f9310a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9311n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9313c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9323m;

    static {
        li liVar = new li();
        f9310a = liVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(li.class, liVar);
    }

    private li() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9310a, "\u0001\u000b\u0001\u0001\u0001\r\u000b\u0000\u0000\u0000\u0001ဇ\u0000\u0003စ\u0003\u0004င\u0004\u0005ဇ\u0005\u0006ဇ\u0006\u0007င\u0007\bင\b\nင\n\u000bဇ\u0002\f:\u0000\r:\u0000", new Object[]{"d", com.umeng.analytics.pro.bc.aL, "b", "e", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m", "f"});
        }
        if (i8 == 3) {
            return new li();
        }
        if (i8 == 4) {
            return new lh();
        }
        if (i8 == 5) {
            return f9310a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9311n;
        if (bcVar == null) {
            synchronized (li.class) {
                try {
                    bcVar = f9311n;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9310a);
                        f9311n = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
