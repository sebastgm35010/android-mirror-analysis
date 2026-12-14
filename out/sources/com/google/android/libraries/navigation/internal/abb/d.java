package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8679f = 2;

    static {
        d dVar = new d();
        f8674a = dVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8679f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8674a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ဉ\u0002\u0003ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f8674a;
        }
        if (i8 != 6) {
            this.f8679f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8675b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f8675b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8674a);
                        f8675b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
