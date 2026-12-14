package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class dc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dc f13613a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13614e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13616c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13617d = "";

    static {
        dc dcVar = new dc();
        f13613a = dcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dc.class, dcVar);
    }

    private dc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13613a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new dc();
        }
        if (i8 == 4) {
            return new db();
        }
        if (i8 == 5) {
            return f13613a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13614e;
        if (bcVar == null) {
            synchronized (dc.class) {
                try {
                    bcVar = f13614e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13613a);
                        f13614e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
