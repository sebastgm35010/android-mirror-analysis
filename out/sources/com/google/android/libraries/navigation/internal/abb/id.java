package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class id extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final id f9062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9067f = 2;

    static {
        id idVar = new id();
        f9062a = idVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(id.class, idVar);
    }

    private id() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9067f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9062a, "\u0001\u0002\u0000\u0001\u0006\u0007\u0002\u0000\u0000\u0001\u0006ᐉ\u0005\u0007ဉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new id();
        }
        if (i8 == 4) {
            return new ic();
        }
        if (i8 == 5) {
            return f9062a;
        }
        if (i8 != 6) {
            this.f9067f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9063b;
        if (bcVar == null) {
            synchronized (id.class) {
                try {
                    bcVar = f9063b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9062a);
                        f9063b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
