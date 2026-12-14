package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class in extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in f12341a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12342d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f12344c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12345e;

    static {
        in inVar = new in();
        f12341a = inVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(in.class, inVar);
    }

    private in() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12341a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new in();
        }
        if (i8 == 4) {
            return new im();
        }
        if (i8 == 5) {
            return f12341a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12342d;
        if (bcVar == null) {
            synchronized (in.class) {
                try {
                    bcVar = f12342d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12341a);
                        f12342d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
