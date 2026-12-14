package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class br extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final br f10047a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10048c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10049b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10050d;

    static {
        br brVar = new br();
        f10047a = brVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(br.class, brVar);
    }

    private br() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10047a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new br();
        }
        if (i8 == 4) {
            return new bq();
        }
        if (i8 == 5) {
            return f10047a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10048c;
        if (bcVar == null) {
            synchronized (br.class) {
                try {
                    bcVar = f10048c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10047a);
                        f10048c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
