package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class mh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mh f9397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9402f = 2;

    static {
        mh mhVar = new mh();
        f9397a = mhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mh.class, mhVar);
    }

    private mh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9402f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9397a, "\u0001\u0002\u0000\u0001\u0003\u0005\u0002\u0000\u0000\u0001\u0003ᐉ\u0002\u0005ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new mh();
        }
        if (i8 == 4) {
            return new mg();
        }
        if (i8 == 5) {
            return f9397a;
        }
        if (i8 != 6) {
            this.f9402f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9398b;
        if (bcVar == null) {
            synchronized (mh.class) {
                try {
                    bcVar = f9398b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9397a);
                        f9398b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
