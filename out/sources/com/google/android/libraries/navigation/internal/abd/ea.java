package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class ea extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ea f10223a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10224d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10225b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10226c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10227e;

    static {
        ea eaVar = new ea();
        f10223a = eaVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ea.class, eaVar);
    }

    private ea() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10223a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ea();
        }
        if (i8 == 4) {
            return new dz();
        }
        if (i8 == 5) {
            return f10223a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10224d;
        if (bcVar == null) {
            synchronized (ea.class) {
                try {
                    bcVar = f10224d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10223a);
                        f10224d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
