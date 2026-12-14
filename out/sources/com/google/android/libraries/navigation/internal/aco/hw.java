package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class hw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hw f14109a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14110c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ig f14111b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f14113e = 2;

    static {
        hw hwVar = new hw();
        f14109a = hwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hw.class, hwVar);
    }

    private hw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14113e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14109a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new hw();
        }
        if (i8 == 4) {
            return new hv();
        }
        if (i8 == 5) {
            return f14109a;
        }
        if (i8 != 6) {
            this.f14113e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14110c;
        if (bcVar == null) {
            synchronized (hw.class) {
                try {
                    bcVar = f14110c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14109a);
                        f14110c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
