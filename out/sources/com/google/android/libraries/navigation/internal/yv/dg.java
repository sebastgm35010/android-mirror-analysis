package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class dg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dg f41689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f41691c = 2;

    static {
        dg dgVar = new dg();
        f41689a = dgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dg.class, dgVar);
    }

    private dg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41691c);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41689a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dg();
        }
        if (i8 == 4) {
            return new df();
        }
        if (i8 == 5) {
            return f41689a;
        }
        if (i8 != 6) {
            this.f41691c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41690b;
        if (bcVar == null) {
            synchronized (dg.class) {
                try {
                    bcVar = f41690b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41689a);
                        f41690b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
