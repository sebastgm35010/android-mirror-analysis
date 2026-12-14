package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ci extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ci f16577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16582f = 2;

    static {
        ci ciVar = new ci();
        f16577a = ciVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ci.class, ciVar);
    }

    private ci() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16582f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16577a, "\u0001\u0002\u0000\u0001\u0005\u0007\u0002\u0000\u0000\u0001\u0005ᐉ\u0003\u0007ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ci();
        }
        if (i8 == 4) {
            return new ch();
        }
        if (i8 == 5) {
            return f16577a;
        }
        if (i8 != 6) {
            this.f16582f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16578b;
        if (bcVar == null) {
            synchronized (ci.class) {
                try {
                    bcVar = f16578b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16577a);
                        f16578b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
