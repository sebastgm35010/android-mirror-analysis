package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ho extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ho f12239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bs f12242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f12243e = 2;

    static {
        ho hoVar = new ho();
        f12239a = hoVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ho.class, hoVar);
    }

    private ho() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12243e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12239a, "\u0001\u0001\u0000\u0001ϨϨ\u0001\u0000\u0000\u0001Ϩᐉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ho();
        }
        if (i8 == 4) {
            return new hn();
        }
        if (i8 == 5) {
            return f12239a;
        }
        if (i8 != 6) {
            this.f12243e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12240b;
        if (bcVar == null) {
            synchronized (ho.class) {
                try {
                    bcVar = f12240b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12239a);
                        f12240b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
