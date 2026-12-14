package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ha extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ha f17058a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17059f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17060b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17062d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17061c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17063e = "";

    static {
        ha haVar = new ha();
        f17058a = haVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ha.class, haVar);
    }

    private ha() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17058a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", gx.f17032a, "e"});
        }
        if (i8 == 3) {
            return new ha();
        }
        if (i8 == 4) {
            return new gz();
        }
        if (i8 == 5) {
            return f17058a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17059f;
        if (bcVar == null) {
            synchronized (ha.class) {
                try {
                    bcVar = f17059f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17058a);
                        f17059f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
