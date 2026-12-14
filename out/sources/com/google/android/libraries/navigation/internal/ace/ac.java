package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ac f11461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f11463c = 2;

    static {
        ac acVar = new ac();
        f11461a = acVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ac.class, acVar);
    }

    private ac() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11463c);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11461a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ac();
        }
        if (i8 == 4) {
            return new ab();
        }
        if (i8 == 5) {
            return f11461a;
        }
        if (i8 != 6) {
            this.f11463c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11462b;
        if (bcVar == null) {
            synchronized (ac.class) {
                try {
                    bcVar = f11462b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11461a);
                        f11462b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
