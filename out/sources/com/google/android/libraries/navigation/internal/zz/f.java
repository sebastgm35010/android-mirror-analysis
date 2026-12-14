package com.google.android.libraries.navigation.internal.zz;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f42816a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42817e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42819c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f42820d;

    static {
        f fVar = new f();
        f42816a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
        x xVar = x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42816a, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f42816a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42817e;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f42817e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42816a);
                        f42817e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
