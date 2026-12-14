package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ej extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ej f16767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private jh f16770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jj f16771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16772f = 2;

    static {
        ej ejVar = new ej();
        f16767a = ejVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ej.class, ejVar);
    }

    private ej() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16772f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16767a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ej();
        }
        if (i8 == 4) {
            return new ei();
        }
        if (i8 == 5) {
            return f16767a;
        }
        if (i8 != 6) {
            this.f16772f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16768b;
        if (bcVar == null) {
            synchronized (ej.class) {
                try {
                    bcVar = f16768b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16767a);
                        f16768b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
