package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ce extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ce f16569a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16570c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16571b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16572d;

    static {
        ce ceVar = new ce();
        f16569a = ceVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ce.class, ceVar);
    }

    private ce() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16569a, "\u0001\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဇ\u0005", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new ce();
        }
        if (i8 == 4) {
            return new cd();
        }
        if (i8 == 5) {
            return f16569a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16570c;
        if (bcVar == null) {
            synchronized (ce.class) {
                try {
                    bcVar = f16570c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16569a);
                        f16570c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
