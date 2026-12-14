package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.aef.if, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public final class Cif extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cif f17206a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17207e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17209c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17210d = "";

    static {
        Cif cif = new Cif();
        f17206a = cif;
        com.google.android.libraries.navigation.internal.adh.bi.E(Cif.class, cif);
    }

    private Cif() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17206a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new Cif();
        }
        if (i8 == 4) {
            return new ie();
        }
        if (i8 == 5) {
            return f17206a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17207e;
        if (bcVar == null) {
            synchronized (Cif.class) {
                try {
                    bcVar = f17207e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17206a);
                        f17207e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
