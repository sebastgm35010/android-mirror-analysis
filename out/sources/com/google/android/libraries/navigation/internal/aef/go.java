package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class go extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final go f17000a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17001c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17002b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17003d;

    static {
        go goVar = new go();
        f17000a = goVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(go.class, goVar);
    }

    private go() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17000a, "\u0001\u0001\u0000\u0001\r\r\u0001\u0000\u0000\u0000\rဇ\t", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new go();
        }
        if (i8 == 4) {
            return new gn();
        }
        if (i8 == 5) {
            return f17000a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17001c;
        if (bcVar == null) {
            synchronized (go.class) {
                try {
                    bcVar = f17001c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17000a);
                        f17001c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
