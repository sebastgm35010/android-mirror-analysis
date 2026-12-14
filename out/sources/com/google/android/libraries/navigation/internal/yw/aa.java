package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aa f41968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f41969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adp.b f41971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f41972e = 2;

    static {
        aa aaVar = new aa();
        f41968a = aaVar;
        bi.E(aa.class, aaVar);
    }

    private aa() {
        dj djVar = dj.f15216a;
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41972e);
        }
        if (i8 == 2) {
            return new dk(f41968a, "\u0001\u0001\u0000\u0001  \u0001\u0000\u0000\u0001 ᐉ\u0019", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new aa();
        }
        if (i8 == 4) {
            return new z();
        }
        if (i8 == 5) {
            return f41968a;
        }
        if (i8 != 6) {
            this.f41972e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f41969b;
        if (bcVar == null) {
            synchronized (aa.class) {
                try {
                    bcVar = f41969b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41968a);
                        f41969b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
