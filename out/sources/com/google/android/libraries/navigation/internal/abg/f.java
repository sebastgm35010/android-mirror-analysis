package com.google.android.libraries.navigation.internal.abg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10475a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f10476g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zq.b f10479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bz f10480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bz f10481f;

    static {
        f fVar = new f();
        f10475a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
        dj djVar = dj.f15216a;
        this.f10480e = djVar;
        this.f10481f = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10475a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"b", bc.aL, "e", d.class, "d", "f", h.class});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f10475a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10476g;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f10476g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10475a);
                        f10476g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
