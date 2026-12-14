package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class cy extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cy f16620a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16621e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16624d;

    static {
        cy cyVar = new cy();
        f16620a = cyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cy.class, cyVar);
    }

    private cy() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16620a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cy();
        }
        if (i8 == 4) {
            return new cx();
        }
        if (i8 == 5) {
            return f16620a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16621e;
        if (bcVar == null) {
            synchronized (cy.class) {
                try {
                    bcVar = f16621e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16620a);
                        f16621e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
