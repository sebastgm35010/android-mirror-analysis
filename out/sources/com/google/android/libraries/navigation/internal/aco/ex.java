package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ex extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ex f13797a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13798c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13799b = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13800d;

    static {
        ex exVar = new ex();
        f13797a = exVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ex.class, exVar);
    }

    private ex() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13797a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new ex();
        }
        if (i8 == 4) {
            return new ew();
        }
        if (i8 == 5) {
            return f13797a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13798c;
        if (bcVar == null) {
            synchronized (ex.class) {
                try {
                    bcVar = f13798c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13797a);
                        f13798c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
