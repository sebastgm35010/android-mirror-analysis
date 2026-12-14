package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class gl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gl f13977a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13978g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public aj f13981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ah f13982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13983f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f13984h = 2;

    static {
        gl glVar = new gl();
        f13977a = glVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gl.class, glVar);
    }

    private gl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13984h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13977a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001᠌\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဇ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, gj.f13950a, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new gl();
        }
        if (i8 == 4) {
            return new gi();
        }
        if (i8 == 5) {
            return f13977a;
        }
        if (i8 != 6) {
            this.f13984h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13978g;
        if (bcVar == null) {
            synchronized (gl.class) {
                try {
                    bcVar = f13978g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13977a);
                        f13978g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
