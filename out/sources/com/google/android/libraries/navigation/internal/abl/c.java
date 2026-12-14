package com.google.android.libraries.navigation.internal.abl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f10701a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10702d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10704c;

    static {
        c cVar = new c();
        f10701a = cVar;
        bi.E(c.class, cVar);
    }

    private c() {
        bj bjVar = bj.f15127a;
        this.f10704c = 500;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10701a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f10701a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10702d;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f10702d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10701a);
                        f10702d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
