package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hi extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hi f12228a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f12231d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12230b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        hi hiVar = new hi();
        f12228a = hiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hi.class, hiVar);
    }

    private hi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12231d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12228a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", hc.class});
        }
        if (i8 == 3) {
            return new hi();
        }
        if (i8 == 4) {
            return new hh();
        }
        if (i8 == 5) {
            return f12228a;
        }
        if (i8 != 6) {
            this.f12231d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12229c;
        if (bcVar == null) {
            synchronized (hi.class) {
                try {
                    bcVar = f12229c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12228a);
                        f12229c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f12230b;
        if (bzVar.c()) {
            return;
        }
        this.f12230b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
