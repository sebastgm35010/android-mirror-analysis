package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class pt extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pt f9655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aef.hc f9658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nz f9659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acr.o f9660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f9661g = 2;

    static {
        pt ptVar = new pt();
        f9655a = ptVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(pt.class, ptVar);
    }

    private pt() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9661g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9655a, "\u0001\u0003\u0000\u0001\u0001\t\u0003\u0000\u0000\u0002\u0001ᐉ\u0000\u0005ဉ\u0004\tᐉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new pt();
        }
        if (i8 == 4) {
            return new ps();
        }
        if (i8 == 5) {
            return f9655a;
        }
        if (i8 != 6) {
            this.f9661g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9656b;
        if (bcVar == null) {
            synchronized (pt.class) {
                try {
                    bcVar = f9656b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9655a);
                        f9656b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
