package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.adh.bi implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f17668a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17669f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17670b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f17672d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private nx f17674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f17676i = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17671c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17673e = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        v vVar = new v();
        f17668a = vVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17676i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17668a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0002\u0001Л\u0002ဉ\u0000\u0003ဉ\u0001\u0004ည\u0002\u0005ᐉ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, en.class, "d", "g", "e", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f17668a;
        }
        if (i8 != 6) {
            this.f17676i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17669f;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f17669f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17668a);
                        f17669f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void e() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f17671c;
        if (bzVar.c()) {
            return;
        }
        this.f17671c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
