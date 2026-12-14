package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kv f9265a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9266h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9268c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aeg.z f9270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9272g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private nz f9273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f9274j = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bt f9269d = com.google.android.libraries.navigation.internal.adh.cm.f15173a;

    static {
        kv kvVar = new kv();
        f9265a = kvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kv.class, kvVar);
    }

    private kv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9274j);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9265a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001᠌\u0000\u0002\u0014\u0003ᐉ\u0001\u0004င\u0002\u0005င\u0003\u0006ဉ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, kt.f9261a, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aI});
        }
        if (i8 == 3) {
            return new kv();
        }
        if (i8 == 4) {
            return new ks();
        }
        if (i8 == 5) {
            return f9265a;
        }
        if (i8 != 6) {
            this.f9274j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9266h;
        if (bcVar == null) {
            synchronized (kv.class) {
                try {
                    bcVar = f9266h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9265a);
                        f9266h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
