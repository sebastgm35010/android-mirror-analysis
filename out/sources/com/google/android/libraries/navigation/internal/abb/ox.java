package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ox extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ox f9585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9590f = 2;

    static {
        ox oxVar = new ox();
        f9585a = oxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ox.class, oxVar);
    }

    private ox() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9590f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9585a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ᐉ\u0004\u0006ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ox();
        }
        if (i8 == 4) {
            return new ow();
        }
        if (i8 == 5) {
            return f9585a;
        }
        if (i8 != 6) {
            this.f9590f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9586b;
        if (bcVar == null) {
            synchronized (ox.class) {
                try {
                    bcVar = f9586b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9585a);
                        f9586b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
