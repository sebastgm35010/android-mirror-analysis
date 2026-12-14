package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class fa extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fa f16884a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16885e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16888d = "";

    static {
        fa faVar = new fa();
        f16884a = faVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fa.class, faVar);
    }

    private fa() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16884a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ey.f16846a, "d"});
        }
        if (i8 == 3) {
            return new fa();
        }
        if (i8 == 4) {
            return new ex();
        }
        if (i8 == 5) {
            return f16884a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16885e;
        if (bcVar == null) {
            synchronized (fa.class) {
                try {
                    bcVar = f16885e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16884a);
                        f16885e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
