package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class lb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb f9290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9295f = 2;

    static {
        lb lbVar = new lb();
        f9290a = lbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lb.class, lbVar);
    }

    private lb() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9295f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9290a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0001\u0004ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new lb();
        }
        if (i8 == 4) {
            return new la();
        }
        if (i8 == 5) {
            return f9290a;
        }
        if (i8 != 6) {
            this.f9295f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9291b;
        if (bcVar == null) {
            synchronized (lb.class) {
                try {
                    bcVar = f9291b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9290a);
                        f9291b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
