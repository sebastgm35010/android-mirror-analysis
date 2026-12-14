package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f41414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ac f41417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.d f41418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f41419f = 2;

    static {
        s sVar = new s();
        f41414a = sVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(s.class, sVar);
    }

    private s() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41419f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41414a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new s();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f41414a;
        }
        if (i8 != 6) {
            this.f41419f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41415b;
        if (bcVar == null) {
            synchronized (s.class) {
                try {
                    bcVar = f41415b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41414a);
                        f41415b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
