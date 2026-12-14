package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class ef extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ef f10241a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10242i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ea f10244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ec f10245d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10247f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10249h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10246e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10248g = "";

    static {
        ef efVar = new ef();
        f10241a = efVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ef.class, efVar);
    }

    private ef() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10241a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ef();
        }
        if (i8 == 4) {
            return new dy();
        }
        if (i8 == 5) {
            return f10241a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10242i;
        if (bcVar == null) {
            synchronized (ef.class) {
                try {
                    bcVar = f10242i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10241a);
                        f10242i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
