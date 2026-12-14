package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class dr extends com.google.android.libraries.navigation.internal.adh.bi<dr, dp> implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dr f16702a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16703k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16704b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16708f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16712j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16713l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16705c = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16709g = 1;

    public enum a implements com.google.android.libraries.navigation.internal.adh.bm {
        UNKNOWN_REPORT_INCIDENT_FAB_POSITION(0),
        LOWER_RIGHT(1),
        UPPER_RIGHT(2),
        UPPER_RIGHT_ABSOLUTE_POSITION(4),
        UPPER_LEFT_ABSOLUTE_POSITION(5),
        UPPER_LEFT_ABSOLUTE_POSITION_PRE_ADAPTIVE_TURN_CARDS(6);


        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f16721h;

        a(int i7) {
            this.f16721h = i7;
        }

        public static a b(int i7) {
            if (i7 == 0) {
                return UNKNOWN_REPORT_INCIDENT_FAB_POSITION;
            }
            if (i7 == 1) {
                return LOWER_RIGHT;
            }
            if (i7 == 2) {
                return UPPER_RIGHT;
            }
            if (i7 == 4) {
                return UPPER_RIGHT_ABSOLUTE_POSITION;
            }
            if (i7 == 5) {
                return UPPER_LEFT_ABSOLUTE_POSITION;
            }
            if (i7 != 6) {
                return null;
            }
            return UPPER_LEFT_ABSOLUTE_POSITION_PRE_ADAPTIVE_TURN_CARDS;
        }

        @Override // com.google.android.libraries.navigation.internal.adh.bm
        public final int a() {
            return this.f16721h;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(this.f16721h);
        }
    }

    static {
        dr drVar = new dr();
        f16702a = drVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dr.class, drVar);
    }

    private dr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16702a, "\u0001\t\u0000\u0001\u0001\u0010\t\u0000\u0000\u0000\u0001ဇ\u0002\u0002ဈ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\bဇ\u0007\t᠌\b\nဇ\t\fဇ\u000b\u0010ဇ\f", new Object[]{"l", "b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", dq.f16701a, com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new dr();
        }
        if (i8 == 4) {
            return new dp();
        }
        if (i8 == 5) {
            return f16702a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16703k;
        if (bcVar == null) {
            synchronized (dr.class) {
                try {
                    bcVar = f16703k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16702a);
                        f16703k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
