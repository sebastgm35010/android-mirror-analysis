package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f9910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9915f = 2;

    static {
        v vVar = new v();
        f9910a = vVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9915f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9910a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f9910a;
        }
        if (i8 != 6) {
            this.f9915f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9911b;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f9911b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9910a);
                        f9911b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
