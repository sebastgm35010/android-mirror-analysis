package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bb extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bb f15659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ap f15662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15663e = 2;

    static {
        bb bbVar = new bb();
        f15659a = bbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bb.class, bbVar);
    }

    private bb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15663e);
        }
        if (i8 == 2) {
            return new dk(f15659a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bb();
        }
        if (i8 == 4) {
            return new ba();
        }
        if (i8 == 5) {
            return f15659a;
        }
        if (i8 != 6) {
            this.f15663e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15660b;
        if (bcVar == null) {
            synchronized (bb.class) {
                try {
                    bcVar = f15660b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15659a);
                        f15660b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
