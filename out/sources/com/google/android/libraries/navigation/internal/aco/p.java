package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f14517a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14518e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bs f14520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bq f14521d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f14522f = 2;

    static {
        p pVar = new p();
        f14517a = pVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14522f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14517a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f14517a;
        }
        if (i8 != 6) {
            this.f14522f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14518e;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f14518e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14517a);
                        f14518e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
