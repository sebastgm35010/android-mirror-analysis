package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class jh extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jh f12407a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12408j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12409b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public hw f12411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12413f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public fq f12416i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f12417k = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12410c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12414g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f12415h = -1;

    static {
        jh jhVar = new jh();
        f12407a = jhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jh.class, jhVar);
    }

    private jh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12417k);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12407a, "\u0001\u0007\u0000\u0001\u0001o\u0007\u0000\u0001\u0003\u0001Л\u0002ᐉ\u0000\u0003င\u0004\bဂ\u0005\tင\u0002\nင\u0003oᐉ\t", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ce.class, "d", "g", com.umeng.analytics.pro.bc.aM, "e", "f", com.umeng.analytics.pro.bc.aI});
        }
        if (i8 == 3) {
            return new jh();
        }
        if (i8 == 4) {
            return new jg();
        }
        if (i8 == 5) {
            return f12407a;
        }
        if (i8 != 6) {
            this.f12417k = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12408j;
        if (bcVar == null) {
            synchronized (jh.class) {
                try {
                    bcVar = f12408j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12407a);
                        f12408j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
