package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class bs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bs f11629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f11632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f11633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f11634f = 2;

    static {
        bs bsVar = new bs();
        f11629a = bsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bs.class, bsVar);
    }

    private bs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11634f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11629a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔁ\u0000\u0002ᔁ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bs();
        }
        if (i8 == 4) {
            return new br();
        }
        if (i8 == 5) {
            return f11629a;
        }
        if (i8 != 6) {
            this.f11634f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11630b;
        if (bcVar == null) {
            synchronized (bs.class) {
                try {
                    bcVar = f11630b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11629a);
                        f11630b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
