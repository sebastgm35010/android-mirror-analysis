package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class jx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jx f9194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9199f = 2;

    static {
        jx jxVar = new jx();
        f9194a = jxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jx.class, jxVar);
    }

    private jx() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9199f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9194a, "\u0001\u0002\u0000\u0001\u0007\t\u0002\u0000\u0000\u0001\u0007ᐉ\u0006\tဉ\u0007", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new jx();
        }
        if (i8 == 4) {
            return new jw();
        }
        if (i8 == 5) {
            return f9194a;
        }
        if (i8 != 6) {
            this.f9199f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9195b;
        if (bcVar == null) {
            synchronized (jx.class) {
                try {
                    bcVar = f9195b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9194a);
                        f9195b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
