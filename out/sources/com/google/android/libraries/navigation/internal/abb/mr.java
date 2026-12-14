package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class mr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mr f9425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f9427c = 2;

    static {
        mr mrVar = new mr();
        f9425a = mrVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mr.class, mrVar);
    }

    private mr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9427c);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9425a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new mr();
        }
        if (i8 == 4) {
            return new mq();
        }
        if (i8 == 5) {
            return f9425a;
        }
        if (i8 != 6) {
            this.f9427c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9426b;
        if (bcVar == null) {
            synchronized (mr.class) {
                try {
                    bcVar = f9426b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9425a);
                        f9426b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
