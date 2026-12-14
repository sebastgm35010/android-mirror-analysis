package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class qd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qd f9685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9690f = 2;

    static {
        qd qdVar = new qd();
        f9685a = qdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(qd.class, qdVar);
    }

    private qd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9690f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9685a, "\u0001\u0002\u0000\u0001\u0005\u000e\u0002\u0000\u0000\u0001\u0005ဉ\u0006\u000eᐉ\u0007", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new qd();
        }
        if (i8 == 4) {
            return new qc();
        }
        if (i8 == 5) {
            return f9685a;
        }
        if (i8 != 6) {
            this.f9690f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9686b;
        if (bcVar == null) {
            synchronized (qd.class) {
                try {
                    bcVar = f9686b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9685a);
                        f9686b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
