package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class jn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jn f9167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9171e = 2;

    static {
        jn jnVar = new jn();
        f9167a = jnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jn.class, jnVar);
    }

    private jn() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9171e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9167a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0005ᐉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new jn();
        }
        if (i8 == 4) {
            return new jm();
        }
        if (i8 == 5) {
            return f9167a;
        }
        if (i8 != 6) {
            this.f9171e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9168b;
        if (bcVar == null) {
            synchronized (jn.class) {
                try {
                    bcVar = f9168b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9167a);
                        f9168b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
