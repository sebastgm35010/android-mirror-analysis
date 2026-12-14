package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.abb.pr;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f15746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private pr f15749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15750e = 2;

    static {
        t tVar = new t();
        f15746a = tVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(t.class, tVar);
    }

    private t() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15750e);
        }
        if (i8 == 2) {
            return new dk(f15746a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f15746a;
        }
        if (i8 != 6) {
            this.f15750e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15747b;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f15747b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15746a);
                        f15747b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
