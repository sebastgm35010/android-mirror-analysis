package com.google.android.libraries.navigation.internal.abm;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10797a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10798d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10800c = "";

    static {
        f fVar = new f();
        f10797a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10797a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f10797a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10798d;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f10798d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10797a);
                        f10798d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
