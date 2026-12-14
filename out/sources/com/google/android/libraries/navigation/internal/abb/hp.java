package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class hp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hp f9023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9028f = 2;

    static {
        hp hpVar = new hp();
        f9023a = hpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hp.class, hpVar);
    }

    private hp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9028f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9023a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0001\u0004ᐉ\u0003\u0005ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new hp();
        }
        if (i8 == 4) {
            return new ho();
        }
        if (i8 == 5) {
            return f9023a;
        }
        if (i8 != 6) {
            this.f9028f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9024b;
        if (bcVar == null) {
            synchronized (hp.class) {
                try {
                    bcVar = f9024b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9023a);
                        f9024b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
