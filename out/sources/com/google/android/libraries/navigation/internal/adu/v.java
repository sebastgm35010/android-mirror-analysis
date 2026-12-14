package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f15751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.b f15754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bh f15755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f15756f = 2;

    static {
        v vVar = new v();
        f15751a = vVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15756f);
        }
        if (i8 == 2) {
            return new dk(f15751a, "\u0001\u0002\u0000\u0001\n\r\u0002\u0000\u0000\u0002\nᐉ\u0007\rᐉ\t", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f15751a;
        }
        if (i8 != 6) {
            this.f15756f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15752b;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f15752b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15751a);
                        f15752b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
