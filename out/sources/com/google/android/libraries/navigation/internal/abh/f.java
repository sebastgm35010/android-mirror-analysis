package com.google.android.libraries.navigation.internal.abh;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10502a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10503d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bq f10504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bq f10505c;

    static {
        f fVar = new f();
        f10502a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
        bj bjVar = bj.f15127a;
        this.f10504b = bjVar;
        this.f10505c = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10502a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001-\u0002-", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f10502a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10503d;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f10503d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10502a);
                        f10503d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
