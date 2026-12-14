package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.abb.hn;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f15736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private hn f15739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15740e = 2;

    static {
        p pVar = new p();
        f15736a = pVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15740e);
        }
        if (i8 == 2) {
            return new dk(f15736a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f15736a;
        }
        if (i8 != 6) {
            this.f15740e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15737b;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f15737b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15736a);
                        f15737b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
