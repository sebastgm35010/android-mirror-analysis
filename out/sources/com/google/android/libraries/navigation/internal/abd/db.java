package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class db extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final db f10161a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10162d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public da f10164c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10165e;

    static {
        db dbVar = new db();
        f10161a = dbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(db.class, dbVar);
    }

    private db() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10161a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new db();
        }
        if (i8 == 4) {
            return new cy();
        }
        if (i8 == 5) {
            return f10161a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10162d;
        if (bcVar == null) {
            synchronized (db.class) {
                try {
                    bcVar = f10162d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10161a);
                        f10162d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
