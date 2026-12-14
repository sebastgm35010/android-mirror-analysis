package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ge extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ge f12123a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f12126d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12125b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        ge geVar = new ge();
        f12123a = geVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ge.class, geVar);
    }

    private ge() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12126d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12123a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", gc.class});
        }
        if (i8 == 3) {
            return new ge();
        }
        if (i8 == 4) {
            return new gd();
        }
        if (i8 == 5) {
            return f12123a;
        }
        if (i8 != 6) {
            this.f12126d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12124c;
        if (bcVar == null) {
            synchronized (ge.class) {
                try {
                    bcVar = f12124c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12123a);
                        f12124c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
