package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class jk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jk f14266a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14267c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14268b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f14270e = 2;

    static {
        jk jkVar = new jk();
        f14266a = jkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jk.class, jkVar);
    }

    private jk() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14270e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14266a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003င\u0002", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new jk();
        }
        if (i8 == 4) {
            return new jj();
        }
        if (i8 == 5) {
            return f14266a;
        }
        if (i8 != 6) {
            this.f14270e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14267c;
        if (bcVar == null) {
            synchronized (jk.class) {
                try {
                    bcVar = f14267c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14266a);
                        f14267c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
