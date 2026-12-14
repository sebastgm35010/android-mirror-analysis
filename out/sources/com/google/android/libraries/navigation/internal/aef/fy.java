package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class fy extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fy f16954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16956c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f16958e = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16957d = 1;

    static {
        fy fyVar = new fy();
        f16954a = fyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fy.class, fyVar);
    }

    private fy() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16958e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16954a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᴌ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d", fw.f16943a});
        }
        if (i8 == 3) {
            return new fy();
        }
        if (i8 == 4) {
            return new fv();
        }
        if (i8 == 5) {
            return f16954a;
        }
        if (i8 != 6) {
            this.f16958e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16955b;
        if (bcVar == null) {
            synchronized (fy.class) {
                try {
                    bcVar = f16955b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16954a);
                        f16955b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
