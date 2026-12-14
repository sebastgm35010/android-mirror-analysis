package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f9946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private aj f9949d;

    static {
        ak akVar = new ak();
        f9946a = akVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ak.class, akVar);
    }

    private ak() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9946a, "\u0001\u0001\u0000\u0001  \u0001\u0000\u0000\u0000 ဉ\u001b", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ak();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f9946a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9947b;
        if (bcVar == null) {
            synchronized (ak.class) {
                try {
                    bcVar = f9947b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9946a);
                        f9947b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
