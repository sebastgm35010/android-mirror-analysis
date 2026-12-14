package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class hr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hr f17136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17137b;

    static {
        hr hrVar = new hr();
        f17136a = hrVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hr.class, hrVar);
    }

    private hr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17136a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new hr();
        }
        if (i8 == 4) {
            return new hq();
        }
        if (i8 == 5) {
            return f17136a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17137b;
        if (bcVar == null) {
            synchronized (hr.class) {
                try {
                    bcVar = f17137b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17136a);
                        f17137b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
