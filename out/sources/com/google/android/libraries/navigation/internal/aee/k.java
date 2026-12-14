package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f16113a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f16114e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16116c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16115b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f16117d = dj.f15216a;

    static {
        k kVar = new k();
        f16113a = kVar;
        bi.E(k.class, kVar);
    }

    private k() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f16113a, "\u0001\u0003\u0001\u0000\u0001\u0004\u0003\u0000\u0001\u0000\u00018\u0000\u0003\u001b\u00045\u0000", new Object[]{bc.aL, "b", "d", i.class});
        }
        if (i8 == 3) {
            return new k();
        }
        if (i8 == 4) {
            return new j();
        }
        if (i8 == 5) {
            return f16113a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f16114e;
        if (bcVar == null) {
            synchronized (k.class) {
                try {
                    bcVar = f16114e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16113a);
                        f16114e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
