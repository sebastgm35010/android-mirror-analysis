package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class ed extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed f41767a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41768d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f41770c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        ed edVar = new ed();
        f41767a = edVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ed.class, edVar);
    }

    private ed() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41767a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ed();
        }
        if (i8 == 4) {
            return new ec();
        }
        if (i8 == 5) {
            return f41767a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41768d;
        if (bcVar == null) {
            synchronized (ed.class) {
                try {
                    bcVar = f41768d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41767a);
                        f41768d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
