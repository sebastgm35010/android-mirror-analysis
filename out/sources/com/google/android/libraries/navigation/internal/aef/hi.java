package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class hi extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hi f17083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f17085c = 2;

    static {
        hi hiVar = new hi();
        f17083a = hiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hi.class, hiVar);
    }

    private hi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17085c);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17083a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new hi();
        }
        if (i8 == 4) {
            return new hh();
        }
        if (i8 == 5) {
            return f17083a;
        }
        if (i8 != 6) {
            this.f17085c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17084b;
        if (bcVar == null) {
            synchronized (hi.class) {
                try {
                    bcVar = f17084b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17083a);
                        f17084b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
