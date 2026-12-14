package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.mv;

/* JADX INFO: loaded from: classes4.dex */
public final class hp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hp f17126a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17127h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public hl f17129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aba.b f17130d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public mv f17132f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.ap f17134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f17135j = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17131e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17133g = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        hp hpVar = new hp();
        f17126a = hpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hp.class, hpVar);
    }

    private hp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17135j);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17126a, "\u0001\u0006\u0000\u0001\u0001\f\u0006\u0000\u0001\u0003\u0001ᐉ\u0000\u0003ဉ\u0002\u0005ဈ\u0004\u0007ᐉ\u0001\u000bᐉ\u0006\f\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", com.umeng.analytics.pro.bc.aI, "f", "g", com.google.android.libraries.navigation.internal.acv.p.class});
        }
        if (i8 == 3) {
            return new hp();
        }
        if (i8 == 4) {
            return new ho();
        }
        if (i8 == 5) {
            return f17126a;
        }
        if (i8 != 6) {
            this.f17135j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17127h;
        if (bcVar == null) {
            synchronized (hp.class) {
                try {
                    bcVar = f17127h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17126a);
                        f17127h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
