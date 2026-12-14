package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ev extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ev f8807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8811e = 2;

    static {
        ev evVar = new ev();
        f8807a = evVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ev.class, evVar);
    }

    private ev() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8811e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8807a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ev();
        }
        if (i8 == 4) {
            return new eu();
        }
        if (i8 == 5) {
            return f8807a;
        }
        if (i8 != 6) {
            this.f8811e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8808b;
        if (bcVar == null) {
            synchronized (ev.class) {
                try {
                    bcVar = f8808b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8807a);
                        f8808b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
