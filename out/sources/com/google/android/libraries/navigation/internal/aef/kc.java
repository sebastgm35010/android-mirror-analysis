package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class kc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kc f17361a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17362c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17363b = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17364d;

    static {
        kc kcVar = new kc();
        f17361a = kcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kc.class, kcVar);
    }

    private kc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17361a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0001", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new kc();
        }
        if (i8 == 4) {
            return new kb();
        }
        if (i8 == 5) {
            return f17361a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17362c;
        if (bcVar == null) {
            synchronized (kc.class) {
                try {
                    bcVar = f17362c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17361a);
                        f17362c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
