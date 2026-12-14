package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class cm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cm f16589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16594f = 2;

    static {
        cm cmVar = new cm();
        f16589a = cmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cm.class, cmVar);
    }

    private cm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16594f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16589a, "\u0001\u0002\u0000\u0001\u0005\b\u0002\u0000\u0000\u0001\u0005ᐉ\u0004\bဉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new cm();
        }
        if (i8 == 4) {
            return new cl();
        }
        if (i8 == 5) {
            return f16589a;
        }
        if (i8 != 6) {
            this.f16594f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16590b;
        if (bcVar == null) {
            synchronized (cm.class) {
                try {
                    bcVar = f16590b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16589a);
                        f16590b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
