package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f8497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f8500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8502f = 2;

    static {
        ar arVar = new ar();
        f8497a = arVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ar.class, arVar);
    }

    private ar() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8502f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8497a, "\u0001\u0002\u0000\u0001\u0005\u000b\u0002\u0000\u0000\u0001\u0005ဉ\u0005\u000bᐉ\u0007", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new aq();
        }
        if (i8 == 5) {
            return f8497a;
        }
        if (i8 != 6) {
            this.f8502f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8498b;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f8498b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8497a);
                        f8498b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
