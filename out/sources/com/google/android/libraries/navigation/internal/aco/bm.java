package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class bm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bm f13465a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13466e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13469d = 2;

    public enum a implements com.google.android.libraries.navigation.internal.adh.bm {
        KILOMETERS(0),
        MILES(1),
        MILES_YARDS(3),
        REGIONAL(2);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f13475e;

        a(int i7) {
            this.f13475e = i7;
        }

        public static a b(int i7) {
            if (i7 == 0) {
                return KILOMETERS;
            }
            if (i7 == 1) {
                return MILES;
            }
            if (i7 == 2) {
                return REGIONAL;
            }
            if (i7 != 3) {
                return null;
            }
            return MILES_YARDS;
        }

        @Override // com.google.android.libraries.navigation.internal.adh.bm
        public final int a() {
            return this.f13475e;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(this.f13475e);
        }
    }

    static {
        bm bmVar = new bm();
        f13465a = bmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bm.class, bmVar);
    }

    private bm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13465a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001င\u0000\u0003᠌\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", bl.f13464a});
        }
        if (i8 == 3) {
            return new bm();
        }
        if (i8 == 4) {
            return new bk();
        }
        if (i8 == 5) {
            return f13465a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13466e;
        if (bcVar == null) {
            synchronized (bm.class) {
                try {
                    bcVar = f13466e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13465a);
                        f13466e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
