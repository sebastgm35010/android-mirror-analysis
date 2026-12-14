package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class cg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cg f10081a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10082e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public by f10084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.cs f10085d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f10086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f10087g;

    static {
        cg cgVar = new cg();
        f10081a = cgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cg.class, cgVar);
    }

    private cg() {
        com.google.android.libraries.navigation.internal.adh.cs csVar = com.google.android.libraries.navigation.internal.adh.cs.f15184a;
        this.f10085d = csVar;
        this.f10086f = csVar;
        this.f10087g = (byte) 2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10087g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10081a, "\u0001\u0003\u0000\u0001\u0001\b\u0003\u0002\u0000\u0001\u0001ᐉ\u0000\u00032\b2", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", cf.f10080a, "f", ce.f10079a});
        }
        if (i8 == 3) {
            return new cg();
        }
        if (i8 == 4) {
            return new cb();
        }
        if (i8 == 5) {
            return f10081a;
        }
        if (i8 != 6) {
            this.f10087g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10082e;
        if (bcVar == null) {
            synchronized (cg.class) {
                try {
                    bcVar = f10082e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10081a);
                        f10082e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
