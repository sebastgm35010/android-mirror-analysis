package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f10634a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10635e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f10636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f10638d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10639f;

    static {
        q qVar = new q();
        f10634a = qVar;
        bi.E(q.class, qVar);
    }

    private q() {
        dj djVar = dj.f15216a;
        this.f10636b = djVar;
        this.f10638d = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10634a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002ဇ\u0000\u0003\u001b", new Object[]{"f", "b", p.class, bc.aL, "d", j.class});
        }
        if (i8 == 3) {
            return new q();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f10634a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10635e;
        if (bcVar == null) {
            synchronized (q.class) {
                try {
                    bcVar = f10635e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10634a);
                        f10635e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
