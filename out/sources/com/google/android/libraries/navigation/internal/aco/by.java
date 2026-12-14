package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class by extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final by f13522a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13523k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public is f13527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13528f = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.aj f13529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.j f13530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.v f13531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13532j;

    static {
        by byVar = new by();
        f13522a = byVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(by.class, byVar);
    }

    private by() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13522a, "\u0001\b\u0000\u0001\u0001)\b\u0000\u0001\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0005ဉ\t\u0017\u001b\u001bဉ\u0011\u001fဉ\u0013\"ဉ\u0014)ဇ\u001a", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", bx.class, "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new by();
        }
        if (i8 == 4) {
            return new bt();
        }
        if (i8 == 5) {
            return f13522a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13523k;
        if (bcVar == null) {
            synchronized (by.class) {
                try {
                    bcVar = f13523k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13522a);
                        f13523k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f13528f;
        if (bzVar.c()) {
            return;
        }
        this.f13528f = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
