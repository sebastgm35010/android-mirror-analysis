package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ed extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed f8759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8764f = 2;

    static {
        ed edVar = new ed();
        f8759a = edVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ed.class, edVar);
    }

    private ed() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8764f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8759a, "\u0001\u0002\u0000\u0001\u0006\u0007\u0002\u0000\u0000\u0001\u0006ᐉ\b\u0007ဉ\t", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ed();
        }
        if (i8 == 4) {
            return new ec();
        }
        if (i8 == 5) {
            return f8759a;
        }
        if (i8 != 6) {
            this.f8764f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8760b;
        if (bcVar == null) {
            synchronized (ed.class) {
                try {
                    bcVar = f8760b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8759a);
                        f8760b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
