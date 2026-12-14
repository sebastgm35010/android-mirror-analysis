package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ba extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ba f13417a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13418e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13420c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13419b = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f13422f = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13421d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        ba baVar = new ba();
        f13417a = baVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ba.class, baVar);
    }

    private ba() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13422f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13417a, "\u0001\u0003\u0001\u0000\u0001\u0004\u0003\u0000\u0001\u0001\u00017\u0000\u0002Л\u00047\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "b", "d", az.class});
        }
        if (i8 == 3) {
            return new ba();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f13417a;
        }
        if (i8 != 6) {
            this.f13422f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13418e;
        if (bcVar == null) {
            synchronized (ba.class) {
                try {
                    bcVar = f13418e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13417a);
                        f13418e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
