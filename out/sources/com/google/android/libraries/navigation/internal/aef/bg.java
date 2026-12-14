package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bg f16467a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16468e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public mk f16470c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16472f = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f16471d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        bg bgVar = new bg();
        f16467a = bgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bg.class, bgVar);
    }

    private bg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16472f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16467a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0002\u0001ᐉ\u0000\u0002Л", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", mm.class});
        }
        if (i8 == 3) {
            return new bg();
        }
        if (i8 == 4) {
            return new bf();
        }
        if (i8 == 5) {
            return f16467a;
        }
        if (i8 != 6) {
            this.f16472f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16468e;
        if (bcVar == null) {
            synchronized (bg.class) {
                try {
                    bcVar = f16468e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16467a);
                        f16468e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
