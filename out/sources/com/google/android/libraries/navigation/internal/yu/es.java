package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class es extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final es f41350a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41351d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41353c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f41354e = 2;

    static {
        es esVar = new es();
        f41350a = esVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(es.class, esVar);
    }

    private es() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f41352b = djVar;
        this.f41353c = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41354e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41350a, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0002\u0001Л\u0002Л", new Object[]{"b", er.class, com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.ys.cb.class});
        }
        if (i8 == 3) {
            return new es();
        }
        if (i8 == 4) {
            return new ep();
        }
        if (i8 == 5) {
            return f41350a;
        }
        if (i8 != 6) {
            this.f41354e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41351d;
        if (bcVar == null) {
            synchronized (es.class) {
                try {
                    bcVar = f41351d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41350a);
                        f41351d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
