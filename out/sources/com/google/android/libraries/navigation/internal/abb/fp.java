package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class fp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fp f8867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8872f = 2;

    static {
        fp fpVar = new fp();
        f8867a = fpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fp.class, fpVar);
    }

    private fp() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8872f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8867a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0001\u0004ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new fp();
        }
        if (i8 == 4) {
            return new fo();
        }
        if (i8 == 5) {
            return f8867a;
        }
        if (i8 != 6) {
            this.f8872f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8868b;
        if (bcVar == null) {
            synchronized (fp.class) {
                try {
                    bcVar = f8868b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8867a);
                        f8868b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
