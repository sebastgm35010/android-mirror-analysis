package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f41388a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41389e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f41392d;

    static {
        i iVar = new i();
        f41388a = iVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(i.class, iVar);
    }

    private i() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41388a, "\u0001\u0002\u0000\u0001\u0001\u0007\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0007ဉ\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.aef.e.f16744a, "d"});
        }
        if (i8 == 3) {
            return new i();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f41388a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41389e;
        if (bcVar == null) {
            synchronized (i.class) {
                try {
                    bcVar = f41389e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41388a);
                        f41389e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
