package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class fg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fg f16895a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16896c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16897b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16898d;

    static {
        fg fgVar = new fg();
        f16895a = fgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fg.class, fgVar);
    }

    private fg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16895a, "\u0001\u0001\u0000\u0001\u0010\u0010\u0001\u0000\u0000\u0000\u0010ဇ\u000f", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new fg();
        }
        if (i8 == 4) {
            return new ff();
        }
        if (i8 == 5) {
            return f16895a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16896c;
        if (bcVar == null) {
            synchronized (fg.class) {
                try {
                    bcVar = f16896c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16895a);
                        f16896c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
