package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class jd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jd f14236a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14237e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14240d;

    static {
        jd jdVar = new jd();
        f14236a = jdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jd.class, jdVar);
    }

    private jd() {
    }

    public static /* synthetic */ void c(jd jdVar) {
        jdVar.f14238b |= 2;
        jdVar.f14240d = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14236a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new jd();
        }
        if (i8 == 4) {
            return new jc();
        }
        if (i8 == 5) {
            return f14236a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14237e;
        if (bcVar == null) {
            synchronized (jd.class) {
                try {
                    bcVar = f14237e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14236a);
                        f14237e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
