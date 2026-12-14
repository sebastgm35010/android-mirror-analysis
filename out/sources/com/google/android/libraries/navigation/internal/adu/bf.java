package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bf extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bf f15669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.b f15672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.f f15673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.d f15674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private az f15675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f15676h = 2;

    static {
        bf bfVar = new bf();
        f15669a = bfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bf.class, bfVar);
    }

    private bf() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15676h);
        }
        if (i8 == 2) {
            return new dk(f15669a, "\u0001\u0004\u0000\u0001\u0003\u000e\u0004\u0000\u0000\u0004\u0003ᐉ\u0002\u0004ᐉ\u0006\rᐉ\u0004\u000eᐉ\u0010", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "f", "e", "g"});
        }
        if (i8 == 3) {
            return new bf();
        }
        if (i8 == 4) {
            return new be();
        }
        if (i8 == 5) {
            return f15669a;
        }
        if (i8 != 6) {
            this.f15676h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15670b;
        if (bcVar == null) {
            synchronized (bf.class) {
                try {
                    bcVar = f15670b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15669a);
                        f15670b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
