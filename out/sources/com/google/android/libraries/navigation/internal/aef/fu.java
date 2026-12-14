package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class fu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fu f16937a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private fy f16941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16942f = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f16939b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        fu fuVar = new fu();
        f16937a = fuVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fu.class, fuVar);
    }

    private fu() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16942f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16937a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0001\u0001ᔉ\u0000\u0002\u001a", new Object[]{"d", "e", "b"});
        }
        if (i8 == 3) {
            return new fu();
        }
        if (i8 == 4) {
            return new ft();
        }
        if (i8 == 5) {
            return f16937a;
        }
        if (i8 != 6) {
            this.f16942f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16938c;
        if (bcVar == null) {
            synchronized (fu.class) {
                try {
                    bcVar = f16938c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16937a);
                        f16938c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
