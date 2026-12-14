package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kb extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kb f9206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9211f = 2;

    static {
        kb kbVar = new kb();
        f9206a = kbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kb.class, kbVar);
    }

    private kb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9211f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9206a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0006\u0002ဉ\u0007", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new kb();
        }
        if (i8 == 4) {
            return new ka();
        }
        if (i8 == 5) {
            return f9206a;
        }
        if (i8 != 6) {
            this.f9211f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9207b;
        if (bcVar == null) {
            synchronized (kb.class) {
                try {
                    bcVar = f9207b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9206a);
                        f9207b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
