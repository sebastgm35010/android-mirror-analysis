package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class in extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in f17230a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17231d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17233c = 1;

    static {
        in inVar = new in();
        f17230a = inVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f17230a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.acn.bb.f13228a});
        }
        if (i8 == 3) {
            return new in();
        }
        if (i8 == 4) {
            return new im();
        }
        if (i8 == 5) {
            return f17230a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17231d;
        if (bcVar == null) {
            synchronized (in.class) {
                try {
                    bcVar = f17231d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17230a);
                        f17231d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
