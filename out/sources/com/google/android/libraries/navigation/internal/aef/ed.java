package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ed extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed f16753a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16758f = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f16755b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        ed edVar = new ed();
        f16753a = edVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ed.class, edVar);
    }

    private ed() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16758f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16753a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000", new Object[]{"d", "b", com.google.android.libraries.navigation.internal.ys.cb.class, "e"});
        }
        if (i8 == 3) {
            return new ed();
        }
        if (i8 == 4) {
            return new ec();
        }
        if (i8 == 5) {
            return f16753a;
        }
        if (i8 != 6) {
            this.f16758f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16754c;
        if (bcVar == null) {
            synchronized (ed.class) {
                try {
                    bcVar = f16754c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16753a);
                        f16754c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
