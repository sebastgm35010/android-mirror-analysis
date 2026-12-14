package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f40991a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f40992m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ae f40997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ae f40998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ag f40999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f41000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41003l = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        aq aqVar = new aq();
        f40991a = aqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aq.class, aqVar);
    }

    private aq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            com.google.android.libraries.navigation.internal.adh.bo boVar = com.google.android.libraries.navigation.internal.aef.bt.f16517a;
            return new com.google.android.libraries.navigation.internal.adh.dk(f40991a, "\u0001\n\u0000\u0001\u0001\r\n\u0000\u0001\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ခ\u0006\b᠌\u0007\tင\u000b\r\u001a", new Object[]{"b", com.umeng.analytics.pro.bc.aL, boVar, "d", boVar, "e", boVar, "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", al.f40974a, "k", "l"});
        }
        if (i8 == 3) {
            return new aq();
        }
        if (i8 == 4) {
            return new an();
        }
        if (i8 == 5) {
            return f40991a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f40992m;
        if (bcVar == null) {
            synchronized (aq.class) {
                try {
                    bcVar = f40992m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40991a);
                        f40992m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
