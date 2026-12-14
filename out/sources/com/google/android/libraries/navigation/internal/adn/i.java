package com.google.android.libraries.navigation.internal.adn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f15420a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f15421e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f15424d;

    static {
        i iVar = new i();
        f15420a = iVar;
        bi.E(i.class, iVar);
    }

    private i() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15420a, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\f\u0003ဉ\u0000", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new i();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f15420a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15421e;
        if (bcVar == null) {
            synchronized (i.class) {
                try {
                    bcVar = f15421e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15420a);
                        f15421e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
