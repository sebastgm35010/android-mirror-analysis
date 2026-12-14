package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class jv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jv f9188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9193f = 2;

    static {
        jv jvVar = new jv();
        f9188a = jvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jv.class, jvVar);
    }

    private jv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9193f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9188a, "\u0001\u0002\u0000\u0001\u0002\u0004\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0004ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new jv();
        }
        if (i8 == 4) {
            return new ju();
        }
        if (i8 == 5) {
            return f9188a;
        }
        if (i8 != 6) {
            this.f9193f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9189b;
        if (bcVar == null) {
            synchronized (jv.class) {
                try {
                    bcVar = f9189b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9188a);
                        f9189b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
