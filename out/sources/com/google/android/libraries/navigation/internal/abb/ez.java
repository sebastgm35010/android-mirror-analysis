package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ez extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ez f8817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8821e = 2;

    static {
        ez ezVar = new ez();
        f8817a = ezVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ez.class, ezVar);
    }

    private ez() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8821e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8817a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ez();
        }
        if (i8 == 4) {
            return new ey();
        }
        if (i8 == 5) {
            return f8817a;
        }
        if (i8 != 6) {
            this.f8821e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8818b;
        if (bcVar == null) {
            synchronized (ez.class) {
                try {
                    bcVar = f8818b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8817a);
                        f8818b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
