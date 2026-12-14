package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class mn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mn f9415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9420f = 2;

    static {
        mn mnVar = new mn();
        f9415a = mnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mn.class, mnVar);
    }

    private mn() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9420f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9415a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0001\u0004ᐉ\t\u0005ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new mn();
        }
        if (i8 == 4) {
            return new mm();
        }
        if (i8 == 5) {
            return f9415a;
        }
        if (i8 != 6) {
            this.f9420f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9416b;
        if (bcVar == null) {
            synchronized (mn.class) {
                try {
                    bcVar = f9416b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9415a);
                        f9416b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
