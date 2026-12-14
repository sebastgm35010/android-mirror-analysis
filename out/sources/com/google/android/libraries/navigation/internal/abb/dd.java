package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class dd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dd f8686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8691f = 2;

    static {
        dd ddVar = new dd();
        f8686a = ddVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dd.class, ddVar);
    }

    private dd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8691f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8686a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0001\u0004ᐉ\u0003\u0005ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new dd();
        }
        if (i8 == 4) {
            return new dc();
        }
        if (i8 == 5) {
            return f8686a;
        }
        if (i8 != 6) {
            this.f8691f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8687b;
        if (bcVar == null) {
            synchronized (dd.class) {
                try {
                    bcVar = f8687b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8686a);
                        f8687b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
