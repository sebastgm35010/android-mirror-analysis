package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class jl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jl f12422a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12423m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12434l;

    static {
        jl jlVar = new jl();
        f12422a = jlVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jl.class, jlVar);
    }

    private jl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12422a, "\u0001\n\u0000\u0001\u0001\u000b\n\u0000\u0000\u0000\u0001ဆ\u0000\u0002င\u0001\u0003ဆ\u0002\u0004င\u0005\u0005ဇ\u0006\u0006ခ\u0007\u0007ခ\b\tခ\n\nခ\u000b\u000bဆ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "f"});
        }
        if (i8 == 3) {
            return new jl();
        }
        if (i8 == 4) {
            return new jk();
        }
        if (i8 == 5) {
            return f12422a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12423m;
        if (bcVar == null) {
            synchronized (jl.class) {
                try {
                    bcVar = f12423m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12422a);
                        f12423m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
