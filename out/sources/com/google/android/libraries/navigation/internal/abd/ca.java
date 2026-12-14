package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class ca extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ca f10070a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10071e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acg.al f10073c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f10076g = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10072b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f10074d = "";

    static {
        ca caVar = new ca();
        f10070a = caVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ca.class, caVar);
    }

    private ca() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10076g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10070a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001\u001a\u0002ᐉ\u0000\u0003ဈ\u0001", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ca();
        }
        if (i8 == 4) {
            return new bz();
        }
        if (i8 == 5) {
            return f10070a;
        }
        if (i8 != 6) {
            this.f10076g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10071e;
        if (bcVar == null) {
            synchronized (ca.class) {
                try {
                    bcVar = f10071e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10070a);
                        f10071e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
