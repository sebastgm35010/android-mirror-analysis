package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ky extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ky f17475a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17476d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17477b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17478c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17480f;

    static {
        ky kyVar = new ky();
        f17475a = kyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ky.class, kyVar);
    }

    private ky() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17475a, "\u0001\u0002\u0000\u0001\u0013\u001b\u0002\u0000\u0000\u0000\u0013ဇ\u0013\u001bဇ\u001a", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new ky();
        }
        if (i8 == 4) {
            return new kx();
        }
        if (i8 == 5) {
            return f17475a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17476d;
        if (bcVar == null) {
            synchronized (ky.class) {
                try {
                    bcVar = f17476d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17475a);
                        f17476d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
