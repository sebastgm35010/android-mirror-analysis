package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class jg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jg f14255a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f14258d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14257b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        jg jgVar = new jg();
        f14255a = jgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jg.class, jgVar);
    }

    private jg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14258d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14255a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", gl.class});
        }
        if (i8 == 3) {
            return new jg();
        }
        if (i8 == 4) {
            return new jf();
        }
        if (i8 == 5) {
            return f14255a;
        }
        if (i8 != 6) {
            this.f14258d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14256c;
        if (bcVar == null) {
            synchronized (jg.class) {
                try {
                    bcVar = f14256c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14255a);
                        f14256c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
