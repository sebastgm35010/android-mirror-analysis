package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class jh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jh f9151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9155e = 2;

    static {
        jh jhVar = new jh();
        f9151a = jhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jh.class, jhVar);
    }

    private jh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9155e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9151a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new jh();
        }
        if (i8 == 4) {
            return new jg();
        }
        if (i8 == 5) {
            return f9151a;
        }
        if (i8 != 6) {
            this.f9155e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9152b;
        if (bcVar == null) {
            synchronized (jh.class) {
                try {
                    bcVar = f9152b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9151a);
                        f9152b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
