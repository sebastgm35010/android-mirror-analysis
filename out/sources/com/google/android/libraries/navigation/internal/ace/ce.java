package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ce extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ce f11658a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11659e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public gi f11660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11662d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f11664g = 2;

    static {
        ce ceVar = new ce();
        f11658a = ceVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ce.class, ceVar);
    }

    private ce() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11664g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11658a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᐉ\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ce();
        }
        if (i8 == 4) {
            return new cd();
        }
        if (i8 == 5) {
            return f11658a;
        }
        if (i8 != 6) {
            this.f11664g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11659e;
        if (bcVar == null) {
            synchronized (ce.class) {
                try {
                    bcVar = f11659e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11658a);
                        f11659e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
