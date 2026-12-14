package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fi extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fi f12037a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12038n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f12046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f12047j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12048k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12049l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12050m;

    static {
        fi fiVar = new fi();
        f12037a = fiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fi.class, fiVar);
    }

    private fi() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f12040c = djVar;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f12041d = bjVar;
        this.f12042e = djVar;
        this.f12043f = bjVar;
        this.f12046i = "";
        this.f12047j = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12037a, "\u0001\u000b\u0000\u0001\u0001\u000f\u000b\u0000\u0004\u0000\u0001\u001b\u0004င\u0002\u0005ဇ\u0003\u0006'\u0007ဈ\u0004\tဈ\u0006\u000bခ\b\fင\n\rခ\t\u000e\u001b\u000f'", new Object[]{"b", com.umeng.analytics.pro.bc.aL, hz.class, "g", com.umeng.analytics.pro.bc.aM, "d", com.umeng.analytics.pro.bc.aI, "j", "k", "m", "l", "e", hz.class, "f"});
        }
        if (i8 == 3) {
            return new fi();
        }
        if (i8 == 4) {
            return new fh();
        }
        if (i8 == 5) {
            return f12037a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12038n;
        if (bcVar == null) {
            synchronized (fi.class) {
                try {
                    bcVar = f12038n;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12037a);
                        f12038n = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f12040c;
        if (bzVar.c()) {
            return;
        }
        this.f12040c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
