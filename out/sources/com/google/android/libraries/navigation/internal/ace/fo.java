package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fo f12057a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12058c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public fn f12059b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12060d;

    static {
        fo foVar = new fo();
        f12057a = foVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fo.class, foVar);
    }

    private fo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12057a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new fo();
        }
        if (i8 == 4) {
            return new fl();
        }
        if (i8 == 5) {
            return f12057a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12058c;
        if (bcVar == null) {
            synchronized (fo.class) {
                try {
                    bcVar = f12058c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12057a);
                        f12058c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
