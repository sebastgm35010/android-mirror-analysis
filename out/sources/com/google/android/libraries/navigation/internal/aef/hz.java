package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class hz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hz f17180a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17181f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17184d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17185e;

    static {
        hz hzVar = new hz();
        f17180a = hzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hz.class, hzVar);
    }

    private hz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17180a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003စ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new hz();
        }
        if (i8 == 4) {
            return new hy();
        }
        if (i8 == 5) {
            return f17180a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17181f;
        if (bcVar == null) {
            synchronized (hz.class) {
                try {
                    bcVar = f17181f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17180a);
                        f17181f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
