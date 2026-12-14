package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class cp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cp f11694a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11695l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f11700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f11701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f11702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f11703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f11704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public q f11705k;

    static {
        cp cpVar = new cp();
        f11694a = cpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cp.class, cpVar);
    }

    private cp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11694a, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k"});
        }
        if (i8 == 3) {
            return new cp();
        }
        if (i8 == 4) {
            return new co();
        }
        if (i8 == 5) {
            return f11694a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11695l;
        if (bcVar == null) {
            synchronized (cp.class) {
                try {
                    bcVar = f11695l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11694a);
                        f11695l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
