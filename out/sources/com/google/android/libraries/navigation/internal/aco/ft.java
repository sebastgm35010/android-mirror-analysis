package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ft extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ft f13896a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13897e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13898b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ah f13900d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13902g = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f13901f = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13899c = "";

    static {
        ft ftVar = new ft();
        f13896a = ftVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ft.class, ftVar);
    }

    private ft() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13902g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13896a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002", new Object[]{"b", "f", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ft();
        }
        if (i8 == 4) {
            return new fs();
        }
        if (i8 == 5) {
            return f13896a;
        }
        if (i8 != 6) {
            this.f13902g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13897e;
        if (bcVar == null) {
            synchronized (ft.class) {
                try {
                    bcVar = f13897e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13896a);
                        f13897e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
