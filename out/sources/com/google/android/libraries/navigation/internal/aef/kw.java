package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class kw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kw f17473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17474b;

    static {
        kw kwVar = new kw();
        f17473a = kwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kw.class, kwVar);
    }

    private kw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17473a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new kw();
        }
        if (i8 == 4) {
            return new kv();
        }
        if (i8 == 5) {
            return f17473a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17474b;
        if (bcVar == null) {
            synchronized (kw.class) {
                try {
                    bcVar = f17474b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17473a);
                        f17474b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
