package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class il extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final il f17226a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17227c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17228b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17229d;

    static {
        il ilVar = new il();
        f17226a = ilVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(il.class, ilVar);
    }

    private il() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17226a, "\u0001\u0001\u0000\u0001\u0011\u0011\u0001\u0000\u0000\u0000\u0011ဇ\u0012", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new il();
        }
        if (i8 == 4) {
            return new ik();
        }
        if (i8 == 5) {
            return f17226a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17227c;
        if (bcVar == null) {
            synchronized (il.class) {
                try {
                    bcVar = f17227c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17226a);
                        f17227c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
