package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class qb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qb f9679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9684f = 2;

    static {
        qb qbVar = new qb();
        f9679a = qbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(qb.class, qbVar);
    }

    private qb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9684f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9679a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new qb();
        }
        if (i8 == 4) {
            return new qa();
        }
        if (i8 == 5) {
            return f9679a;
        }
        if (i8 != 6) {
            this.f9684f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9680b;
        if (bcVar == null) {
            synchronized (qb.class) {
                try {
                    bcVar = f9680b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9679a);
                        f9680b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
