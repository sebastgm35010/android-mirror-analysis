package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class jx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jx f17351a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17352d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17353b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17354c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17355e;

    static {
        jx jxVar = new jx();
        f17351a = jxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jx.class, jxVar);
    }

    private jx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17351a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new jx();
        }
        if (i8 == 4) {
            return new jw();
        }
        if (i8 == 5) {
            return f17351a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17352d;
        if (bcVar == null) {
            synchronized (jx.class) {
                try {
                    bcVar = f17352d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17351a);
                        f17352d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
