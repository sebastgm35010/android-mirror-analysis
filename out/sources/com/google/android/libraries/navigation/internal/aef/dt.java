package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class dt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dt f16722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private dx f16725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f16726e = 2;

    static {
        dt dtVar = new dt();
        f16722a = dtVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dt.class, dtVar);
    }

    private dt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16726e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16722a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dt();
        }
        if (i8 == 4) {
            return new ds();
        }
        if (i8 == 5) {
            return f16722a;
        }
        if (i8 != 6) {
            this.f16726e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16723b;
        if (bcVar == null) {
            synchronized (dt.class) {
                try {
                    bcVar = f16723b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16722a);
                        f16723b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
