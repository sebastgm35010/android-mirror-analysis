package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class di extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final di f41246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41249d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f41250e;

    static {
        di diVar = new di();
        f41246a = diVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(di.class, diVar);
    }

    private di() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41246a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new di();
        }
        if (i8 == 4) {
            return new dh();
        }
        if (i8 == 5) {
            return f41246a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41247b;
        if (bcVar == null) {
            synchronized (di.class) {
                try {
                    bcVar = f41247b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41246a);
                        f41247b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
