package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class il extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final il f14175a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14176f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14180e;

    static {
        il ilVar = new il();
        f14175a = ilVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(il.class, ilVar);
    }

    private il() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14175a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ij.f14169a, "d", "e"});
        }
        if (i8 == 3) {
            return new il();
        }
        if (i8 == 4) {
            return new ii();
        }
        if (i8 == 5) {
            return f14175a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14176f;
        if (bcVar == null) {
            synchronized (il.class) {
                try {
                    bcVar = f14176f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14175a);
                        f14176f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
