package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ql extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ql f9709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9714f = 2;

    static {
        ql qlVar = new ql();
        f9709a = qlVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ql.class, qlVar);
    }

    private ql() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9714f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9709a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0001\u0004ᐉ\u0003\u0005ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ql();
        }
        if (i8 == 4) {
            return new qk();
        }
        if (i8 == 5) {
            return f9709a;
        }
        if (i8 != 6) {
            this.f9714f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9710b;
        if (bcVar == null) {
            synchronized (ql.class) {
                try {
                    bcVar = f9710b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9709a);
                        f9710b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
