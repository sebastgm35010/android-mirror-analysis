package com.google.android.libraries.navigation.internal.abf;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f10428a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10429d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f10431c = dj.f15216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10432e;

    static {
        h hVar = new h();
        f10428a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10428a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဂ\u0000\u0002\u001b", new Object[]{"e", "b", bc.aL, f.class});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f10428a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10429d;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f10429d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10428a);
                        f10429d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
