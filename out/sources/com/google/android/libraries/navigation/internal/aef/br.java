package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class br extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final br f16495a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16496i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16497b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16502g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f16504j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16498c = 25.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16503h = 75;

    static {
        br brVar = new br();
        f16495a = brVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(br.class, brVar);
    }

    private br() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16495a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ခ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007င\u0006", new Object[]{"j", "b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new br();
        }
        if (i8 == 4) {
            return new bq();
        }
        if (i8 == 5) {
            return f16495a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16496i;
        if (bcVar == null) {
            synchronized (br.class) {
                try {
                    bcVar = f16496i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16495a);
                        f16496i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
