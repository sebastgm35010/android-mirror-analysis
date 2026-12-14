package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fq extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fq f12061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f12063c = 2;

    static {
        fq fqVar = new fq();
        f12061a = fqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fq.class, fqVar);
    }

    private fq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12063c);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12061a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new fq();
        }
        if (i8 == 4) {
            return new fp();
        }
        if (i8 == 5) {
            return f12061a;
        }
        if (i8 != 6) {
            this.f12063c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12062b;
        if (bcVar == null) {
            synchronized (fq.class) {
                try {
                    bcVar = f12062b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12061a);
                        f12062b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
