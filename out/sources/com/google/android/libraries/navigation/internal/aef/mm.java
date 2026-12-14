package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class mm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mm f17613a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17614d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ys.cb f17616c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f17617e = 2;

    static {
        mm mmVar = new mm();
        f17613a = mmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mm.class, mmVar);
    }

    private mm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17617e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17613a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new mm();
        }
        if (i8 == 4) {
            return new ml();
        }
        if (i8 == 5) {
            return f17613a;
        }
        if (i8 != 6) {
            this.f17617e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17614d;
        if (bcVar == null) {
            synchronized (mm.class) {
                try {
                    bcVar = f17614d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17613a);
                        f17614d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
