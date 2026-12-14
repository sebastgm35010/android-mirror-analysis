package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class fa extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fa f10327a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10328i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f10331d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10332e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10333f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10335h;

    static {
        fa faVar = new fa();
        f10327a = faVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f10327a, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0003᠌\u0006\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007᠌\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ey.f10306a, com.umeng.analytics.pro.bc.aM, eu.f10284a, "d", "e", "f", "g", ew.f10299a});
        }
        if (i8 == 3) {
            return new fa();
        }
        if (i8 == 4) {
            return new et();
        }
        if (i8 == 5) {
            return f10327a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10328i;
        if (bcVar == null) {
            synchronized (fa.class) {
                try {
                    bcVar = f10328i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10327a);
                        f10328i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
