package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class bh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bh f13449a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13450j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13452c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ah f13455f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13458i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f13459k = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13453d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13454e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13456g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13457h = "";

    static {
        bh bhVar = new bh();
        f13449a = bhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bh.class, bhVar);
    }

    private bh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13459k);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13449a, "\u0001\u0007\u0000\u0001\u0001\n\u0007\u0000\u0000\u0001\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0007\u0004ဈ\b\u0005ဈ\u0005\t᠌\t\nᐉ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, bf.f13432a, "d", "g", com.umeng.analytics.pro.bc.aM, "e", com.umeng.analytics.pro.bc.aI, bd.f13427a, "f"});
        }
        if (i8 == 3) {
            return new bh();
        }
        if (i8 == 4) {
            return new bc();
        }
        if (i8 == 5) {
            return f13449a;
        }
        if (i8 != 6) {
            this.f13459k = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13450j;
        if (bcVar == null) {
            synchronized (bh.class) {
                try {
                    bcVar = f13450j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13449a);
                        f13450j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
