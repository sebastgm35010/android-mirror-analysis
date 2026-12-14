package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f42125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yt.n f42128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f42129e = 2;

    static {
        s sVar = new s();
        f42125a = sVar;
        bi.E(s.class, sVar);
    }

    private s() {
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42129e);
        }
        if (i8 == 2) {
            return new dk(f42125a, "\u0001\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0001\u0006ᐉ\u0004", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new s();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f42125a;
        }
        if (i8 != 6) {
            this.f42129e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42126b;
        if (bcVar == null) {
            synchronized (s.class) {
                try {
                    bcVar = f42126b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42125a);
                        f42126b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
