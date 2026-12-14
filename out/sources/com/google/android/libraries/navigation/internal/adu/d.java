package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.gu;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f15702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gu f15705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15706e = 2;

    static {
        d dVar = new d();
        f15702a = dVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15706e);
        }
        if (i8 == 2) {
            return new dk(f15702a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f15702a;
        }
        if (i8 != 6) {
            this.f15706e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15703b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f15703b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15702a);
                        f15703b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
