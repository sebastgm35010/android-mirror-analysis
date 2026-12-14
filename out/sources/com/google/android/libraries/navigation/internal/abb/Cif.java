package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.abb.if, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public final class Cif extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cif f9068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9073f = 2;

    static {
        Cif cif = new Cif();
        f9068a = cif;
        com.google.android.libraries.navigation.internal.adh.bi.E(Cif.class, cif);
    }

    private Cif() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9073f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9068a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0000\u0004ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new Cif();
        }
        if (i8 == 4) {
            return new ie();
        }
        if (i8 == 5) {
            return f9068a;
        }
        if (i8 != 6) {
            this.f9073f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9069b;
        if (bcVar == null) {
            synchronized (Cif.class) {
                try {
                    bcVar = f9069b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9068a);
                        f9069b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
