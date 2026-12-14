package com.google.android.libraries.navigation.internal.gv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f25273a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f25274e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f25276c = x.f15339b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25277d = "";

    static {
        f fVar = new f();
        f25273a = fVar;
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
            return new dk(f25273a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ဈ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f25273a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f25274e;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f25274e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f25273a);
                        f25274e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
