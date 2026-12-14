package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class be extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final be f41055a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41056f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f41058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41060e;

    static {
        be beVar = new be();
        f41055a = beVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(be.class, beVar);
    }

    private be() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41055a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new be();
        }
        if (i8 == 4) {
            return new bd();
        }
        if (i8 == 5) {
            return f41055a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41056f;
        if (bcVar == null) {
            synchronized (be.class) {
                try {
                    bcVar = f41056f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41055a);
                        f41056f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
