package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class iz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iz f17261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.at f17264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17266f = 2;

    static {
        iz izVar = new iz();
        f17261a = izVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(iz.class, izVar);
    }

    private iz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17266f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17261a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new iz();
        }
        if (i8 == 4) {
            return new iy();
        }
        if (i8 == 5) {
            return f17261a;
        }
        if (i8 != 6) {
            this.f17266f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17262b;
        if (bcVar == null) {
            synchronized (iz.class) {
                try {
                    bcVar = f17262b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17261a);
                        f17262b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
