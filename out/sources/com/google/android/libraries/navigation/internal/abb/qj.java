package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class qj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qj f9703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9708f = 2;

    static {
        qj qjVar = new qj();
        f9703a = qjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(qj.class, qjVar);
    }

    private qj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9708f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9703a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new qj();
        }
        if (i8 == 4) {
            return new qi();
        }
        if (i8 == 5) {
            return f9703a;
        }
        if (i8 != 6) {
            this.f9708f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9704b;
        if (bcVar == null) {
            synchronized (qj.class) {
                try {
                    bcVar = f9704b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9703a);
                        f9704b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
