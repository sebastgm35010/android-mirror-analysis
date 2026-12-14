package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class it extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final it f9107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9112f = 2;

    static {
        it itVar = new it();
        f9107a = itVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(it.class, itVar);
    }

    private it() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9112f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9107a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new it();
        }
        if (i8 == 4) {
            return new is();
        }
        if (i8 == 5) {
            return f9107a;
        }
        if (i8 != 6) {
            this.f9112f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9108b;
        if (bcVar == null) {
            synchronized (it.class) {
                try {
                    bcVar = f9108b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9107a);
                        f9108b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
