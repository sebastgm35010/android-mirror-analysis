package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.abb.fh;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f15757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private fh f15760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.b f15761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f15762f = 2;

    static {
        x xVar = new x();
        f15757a = xVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(x.class, xVar);
    }

    private x() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15762f);
        }
        if (i8 == 2) {
            return new dk(f15757a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f15757a;
        }
        if (i8 != 6) {
            this.f15762f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15758b;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f15758b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15757a);
                        f15758b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
