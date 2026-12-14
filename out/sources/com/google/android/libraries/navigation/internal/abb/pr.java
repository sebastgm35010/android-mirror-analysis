package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class pr extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pr f9649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9654f = 2;

    static {
        pr prVar = new pr();
        f9649a = prVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(pr.class, prVar);
    }

    private pr() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9654f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9649a, "\u0001\u0002\u0000\u0001\t\u001b\u0002\u0000\u0000\u0001\tᐉ\u000f\u001bဉ\u001a", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new pr();
        }
        if (i8 == 4) {
            return new pq();
        }
        if (i8 == 5) {
            return f9649a;
        }
        if (i8 != 6) {
            this.f9654f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9650b;
        if (bcVar == null) {
            synchronized (pr.class) {
                try {
                    bcVar = f9650b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9649a);
                        f9650b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
