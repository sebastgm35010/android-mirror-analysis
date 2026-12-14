package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class al extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final al f8479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8484f = 2;

    static {
        al alVar = new al();
        f8479a = alVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(al.class, alVar);
    }

    private al() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8484f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8479a, "\u0001\u0002\u0000\u0001\u0004\u0006\u0002\u0000\u0000\u0001\u0004ᐉ\u0003\u0006ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new al();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f8479a;
        }
        if (i8 != 6) {
            this.f8484f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8480b;
        if (bcVar == null) {
            synchronized (al.class) {
                try {
                    bcVar = f8480b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8479a);
                        f8480b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
