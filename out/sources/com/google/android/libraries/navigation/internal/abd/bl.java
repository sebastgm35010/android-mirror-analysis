package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class bl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bl f10017a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10018c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10019b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10020d;

    static {
        bl blVar = new bl();
        f10017a = blVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bl.class, blVar);
    }

    private bl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10017a, "\u0001\u0001\u0000\u0001\u0007\u0007\u0001\u0000\u0000\u0000\u0007ဇ\u0006", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new bl();
        }
        if (i8 == 4) {
            return new bk();
        }
        if (i8 == 5) {
            return f10017a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10018c;
        if (bcVar == null) {
            synchronized (bl.class) {
                try {
                    bcVar = f10018c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10017a);
                        f10018c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
