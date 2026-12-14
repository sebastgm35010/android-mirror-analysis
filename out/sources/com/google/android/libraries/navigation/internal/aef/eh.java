package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class eh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eh f16765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16766b;

    static {
        eh ehVar = new eh();
        f16765a = ehVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eh.class, ehVar);
    }

    private eh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16765a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new eh();
        }
        if (i8 == 4) {
            return new eg();
        }
        if (i8 == 5) {
            return f16765a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16766b;
        if (bcVar == null) {
            synchronized (eh.class) {
                try {
                    bcVar = f16766b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16765a);
                        f16766b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
