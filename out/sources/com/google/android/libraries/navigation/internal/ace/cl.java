package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class cl extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cl f11684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private cj f11687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f11688e = 2;

    static {
        cl clVar = new cl();
        f11684a = clVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cl.class, clVar);
    }

    private cl() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11688e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11684a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cl();
        }
        if (i8 == 4) {
            return new ck();
        }
        if (i8 == 5) {
            return f11684a;
        }
        if (i8 != 6) {
            this.f11688e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11685b;
        if (bcVar == null) {
            synchronized (cl.class) {
                try {
                    bcVar = f11685b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11684a);
                        f11685b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
