package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class el extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final el f8780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8784e = 2;

    static {
        el elVar = new el();
        f8780a = elVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(el.class, elVar);
    }

    private el() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8784e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8780a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new el();
        }
        if (i8 == 4) {
            return new ek();
        }
        if (i8 == 5) {
            return f8780a;
        }
        if (i8 != 6) {
            this.f8784e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8781b;
        if (bcVar == null) {
            synchronized (el.class) {
                try {
                    bcVar = f8781b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8780a);
                        f8781b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
