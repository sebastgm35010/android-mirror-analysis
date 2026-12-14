package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class bs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bs f16505a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16506l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public br f16510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bo f16511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16512g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16513h = 15;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16516k;

    static {
        bs bsVar = new bs();
        f16505a = bsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bs.class, bsVar);
    }

    private bs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16505a, "\u0001\t\u0000\u0001\u0004\u0015\t\u0000\u0000\u0000\u0004ဇ\u0001\bဉ\n\tင\u000b\nင\r\u000bဇ\u000e\rဇ\u000f\u000eဉ\b\u0014င\f\u0015ဇ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "f", "g", com.umeng.analytics.pro.bc.aI, "j", "k", "e", com.umeng.analytics.pro.bc.aM, "d"});
        }
        if (i8 == 3) {
            return new bs();
        }
        if (i8 == 4) {
            return new bp();
        }
        if (i8 == 5) {
            return f16505a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16506l;
        if (bcVar == null) {
            synchronized (bs.class) {
                try {
                    bcVar = f16506l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16505a);
                        f16506l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
