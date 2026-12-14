package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ot extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ot f9573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9578f = 2;

    static {
        ot otVar = new ot();
        f9573a = otVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ot.class, otVar);
    }

    private ot() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9578f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9573a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ot();
        }
        if (i8 == 4) {
            return new os();
        }
        if (i8 == 5) {
            return f9573a;
        }
        if (i8 != 6) {
            this.f9578f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9574b;
        if (bcVar == null) {
            synchronized (ot.class) {
                try {
                    bcVar = f9574b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9573a);
                        f9574b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
