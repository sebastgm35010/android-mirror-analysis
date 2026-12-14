package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class jt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jt f9182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9187f = 2;

    static {
        jt jtVar = new jt();
        f9182a = jtVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jt.class, jtVar);
    }

    private jt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9187f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9182a, "\u0001\u0002\u0000\u0001\u0003\u0006\u0002\u0000\u0000\u0001\u0003ᐉ\u0003\u0006ဉ\u0007", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new jt();
        }
        if (i8 == 4) {
            return new js();
        }
        if (i8 == 5) {
            return f9182a;
        }
        if (i8 != 6) {
            this.f9187f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9183b;
        if (bcVar == null) {
            synchronized (jt.class) {
                try {
                    bcVar = f9183b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9182a);
                        f9183b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
