package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class md extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final md f9385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9390f = 2;

    static {
        md mdVar = new md();
        f9385a = mdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(md.class, mdVar);
    }

    private md() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9390f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9385a, "\u0001\u0002\u0000\u0001\b\n\u0002\u0000\u0000\u0001\bᐉ\b\nဉ\n", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new md();
        }
        if (i8 == 4) {
            return new mc();
        }
        if (i8 == 5) {
            return f9385a;
        }
        if (i8 != 6) {
            this.f9390f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9386b;
        if (bcVar == null) {
            synchronized (md.class) {
                try {
                    bcVar = f9386b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9385a);
                        f9386b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
