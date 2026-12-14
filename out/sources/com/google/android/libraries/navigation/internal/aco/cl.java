package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cl f13567a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f13572f = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13569b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13570c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        cl clVar = new cl();
        f13567a = clVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cl.class, clVar);
    }

    private cl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13572f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13567a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000", new Object[]{"e", com.umeng.analytics.pro.bc.aL, cj.class, "b"});
        }
        if (i8 == 3) {
            return new cl();
        }
        if (i8 == 4) {
            return new ck();
        }
        if (i8 == 5) {
            return f13567a;
        }
        if (i8 != 6) {
            this.f13572f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13568d;
        if (bcVar == null) {
            synchronized (cl.class) {
                try {
                    bcVar = f13568d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13567a);
                        f13568d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
