package com.google.android.libraries.navigation.internal.acl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f13073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acm.d f13076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.n f13077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private n f13078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13079g = 2;

    static {
        n nVar = new n();
        f13073a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
        bj bjVar = bj.f15127a;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13079g);
        }
        if (i8 == 2) {
            return new dk(f13073a, "\u0001\u0003\u0000\u0001\u0001\f\u0003\u0000\u0000\u0003\u0001ᐉ\u000e\bᐉ\u0004\fᐉ\u0003", new Object[]{bc.aL, "f", "e", "d"});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f13073a;
        }
        if (i8 != 6) {
            this.f13079g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13074b;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f13074b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13073a);
                        f13074b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
