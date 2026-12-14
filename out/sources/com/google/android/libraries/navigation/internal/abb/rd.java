package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class rd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rd f9763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9768f = 2;

    static {
        rd rdVar = new rd();
        f9763a = rdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(rd.class, rdVar);
    }

    private rd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9768f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9763a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0001\u0004ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new rd();
        }
        if (i8 == 4) {
            return new rc();
        }
        if (i8 == 5) {
            return f9763a;
        }
        if (i8 != 6) {
            this.f9768f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9764b;
        if (bcVar == null) {
            synchronized (rd.class) {
                try {
                    bcVar = f9764b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9763a);
                        f9764b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
