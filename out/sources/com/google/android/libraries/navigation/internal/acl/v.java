package com.google.android.libraries.navigation.internal.acl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f13089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.n f13092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f13093e = 2;

    static {
        v vVar = new v();
        f13089a = vVar;
        bi.E(v.class, vVar);
    }

    private v() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13093e);
        }
        if (i8 == 2) {
            return new dk(f13089a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0000", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f13089a;
        }
        if (i8 != 6) {
            this.f13093e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13090b;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f13090b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13089a);
                        f13090b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
