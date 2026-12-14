package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f12967a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12968e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dt f12969b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12971d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f12973g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f12970c = dj.f15216a;

    static {
        aq aqVar = new aq();
        f12967a = aqVar;
        bi.E(aq.class, aqVar);
    }

    private aq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12973g);
        }
        if (i8 == 2) {
            return new dk(f12967a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ᐉ\u0000\u0002\u001b\u0003ဏ\u0001", new Object[]{"f", "b", bc.aL, z.class, "d"});
        }
        if (i8 == 3) {
            return new aq();
        }
        if (i8 == 4) {
            return new ap();
        }
        if (i8 == 5) {
            return f12967a;
        }
        if (i8 != 6) {
            this.f12973g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12968e;
        if (bcVar == null) {
            synchronized (aq.class) {
                try {
                    bcVar = f12968e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12967a);
                        f12968e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
