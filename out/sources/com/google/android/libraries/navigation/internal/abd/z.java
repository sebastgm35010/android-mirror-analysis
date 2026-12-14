package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f10403a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10404c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f10405b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private v f10408f;

    static {
        z zVar = new z();
        f10403a = zVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(z.class, zVar);
    }

    private z() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10403a, "\u0001\u0002\u0000\u000217\u0002\u0000\u0000\u00001ဉ\u00007ဉ\"", new Object[]{"d", "e", "b", "f"});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f10403a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10404c;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f10404c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10403a);
                        f10404c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
