package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class sf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sf f9844a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9845l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.al f9847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acr.ak f9853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acz.d f9854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acu.b f9855k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private nx f9856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f9857n = 2;

    static {
        sf sfVar = new sf();
        f9844a = sfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(sf.class, sfVar);
    }

    private sf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9857n);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9844a, "\u0001\n\u0000\u0001\u0001\u000b\n\u0000\u0000\u0001\u0001ᐉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004စ\u0004\u0005ဉ\n\u0006စ\u0005\u0007᠌\u0003\bဉ\u0006\nဉ\b\u000bဉ\t", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", com.google.android.libraries.navigation.internal.acr.v.f14695a, "e", com.google.android.libraries.navigation.internal.acr.t.f14685a, "g", "m", com.umeng.analytics.pro.bc.aM, "f", com.google.android.libraries.navigation.internal.acr.x.f14703a, com.umeng.analytics.pro.bc.aI, "j", "k"});
        }
        if (i8 == 3) {
            return new sf();
        }
        if (i8 == 4) {
            return new se();
        }
        if (i8 == 5) {
            return f9844a;
        }
        if (i8 != 6) {
            this.f9857n = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9845l;
        if (bcVar == null) {
            synchronized (sf.class) {
                try {
                    bcVar = f9845l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9844a);
                        f9845l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
