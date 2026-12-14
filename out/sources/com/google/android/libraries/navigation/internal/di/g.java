package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f22651a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f22652j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aed.d f22659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22660i;

    static {
        g gVar = new g();
        f22651a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f22651a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ဇ\u0004\u0006ဉ\u0005\u0007᠌\u0006", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aM, bc.aI, e.f22645a});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f22651a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f22652j;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f22652j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f22651a);
                        f22652j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
