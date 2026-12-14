package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class gi extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gi f16982a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16983d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16985c;

    static {
        gi giVar = new gi();
        f16982a = giVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gi.class, giVar);
    }

    private gi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16982a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003င\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new gi();
        }
        if (i8 == 4) {
            return new gh();
        }
        if (i8 == 5) {
            return f16982a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16983d;
        if (bcVar == null) {
            synchronized (gi.class) {
                try {
                    bcVar = f16983d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16982a);
                        f16983d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
