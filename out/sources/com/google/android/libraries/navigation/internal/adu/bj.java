package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.abb.pd;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bj extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bj f15682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private pd f15685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15686e = 2;

    static {
        bj bjVar = new bj();
        f15682a = bjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bj.class, bjVar);
    }

    private bj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15686e);
        }
        if (i8 == 2) {
            return new dk(f15682a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bj();
        }
        if (i8 == 4) {
            return new bi();
        }
        if (i8 == 5) {
            return f15682a;
        }
        if (i8 != 6) {
            this.f15686e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15683b;
        if (bcVar == null) {
            synchronized (bj.class) {
                try {
                    bcVar = f15683b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15682a);
                        f15683b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
