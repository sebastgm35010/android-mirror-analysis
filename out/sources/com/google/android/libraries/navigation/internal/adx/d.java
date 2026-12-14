package com.google.android.libraries.navigation.internal.adx;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f15784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f15787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15788e = 2;

    static {
        d dVar = new d();
        f15784a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15788e);
        }
        if (i8 == 2) {
            return new dk(f15784a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f15784a;
        }
        if (i8 != 6) {
            this.f15788e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15785b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f15785b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15784a);
                        f15785b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
