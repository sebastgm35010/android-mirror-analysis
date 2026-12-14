package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ku extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ku f17469a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17470c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17471b = 120;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17472d;

    static {
        ku kuVar = new ku();
        f17469a = kuVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ku.class, kuVar);
    }

    private ku() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17469a, "\u0001\u0001\u0000\u0001\u0007\u0007\u0001\u0000\u0000\u0000\u0007င\u0003", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new ku();
        }
        if (i8 == 4) {
            return new kt();
        }
        if (i8 == 5) {
            return f17469a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17470c;
        if (bcVar == null) {
            synchronized (ku.class) {
                try {
                    bcVar = f17470c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17469a);
                        f17470c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
