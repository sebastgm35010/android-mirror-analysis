package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f16118a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f16119f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f16122d = dj.f15216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x f16123e = x.f15339b;

    static {
        m mVar = new m();
        f16118a = mVar;
        bi.E(m.class, mVar);
    }

    private m() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f16118a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002\u001b\u0003ည\u0002", new Object[]{"b", bc.aL, "d", k.class, "e"});
        }
        if (i8 == 3) {
            return new m();
        }
        if (i8 == 4) {
            return new l();
        }
        if (i8 == 5) {
            return f16118a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f16119f;
        if (bcVar == null) {
            synchronized (m.class) {
                try {
                    bcVar = f16119f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16118a);
                        f16119f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
