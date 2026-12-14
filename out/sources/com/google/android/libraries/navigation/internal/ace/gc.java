package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class gc extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gc f12111a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12112j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f12114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12116e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12120i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private fq f12121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f12122l = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12117f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f12118g = -1;

    static {
        gc gcVar = new gc();
        f12111a = gcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gc.class, gcVar);
    }

    private gc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12122l);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12111a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0002\u0001ᐉ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ဂ\u0004\u0006င\u0005\u0007ဆ\u0006\bᐉ\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "k"});
        }
        if (i8 == 3) {
            return new gc();
        }
        if (i8 == 4) {
            return new gb();
        }
        if (i8 == 5) {
            return f12111a;
        }
        if (i8 != 6) {
            this.f12122l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12112j;
        if (bcVar == null) {
            synchronized (gc.class) {
                try {
                    bcVar = f12112j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12111a);
                        f12112j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
