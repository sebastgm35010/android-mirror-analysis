package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class qf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qf f9691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9696f = 2;

    static {
        qf qfVar = new qf();
        f9691a = qfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(qf.class, qfVar);
    }

    private qf() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9696f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9691a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new qf();
        }
        if (i8 == 4) {
            return new qe();
        }
        if (i8 == 5) {
            return f9691a;
        }
        if (i8 != 6) {
            this.f9696f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9692b;
        if (bcVar == null) {
            synchronized (qf.class) {
                try {
                    bcVar = f9692b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9691a);
                        f9692b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
