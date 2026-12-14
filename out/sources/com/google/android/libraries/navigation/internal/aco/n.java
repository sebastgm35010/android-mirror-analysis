package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f14512a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14513e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14515c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14516d;

    static {
        n nVar = new n();
        f14512a = nVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(n.class, nVar);
    }

    private n() {
    }

    public static /* synthetic */ void c(n nVar) {
        nVar.f14514b |= 1;
        nVar.f14515c = "This prompt is just a test.";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14512a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", l.f14412a});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f14512a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14513e;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f14513e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14512a);
                        f14513e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
