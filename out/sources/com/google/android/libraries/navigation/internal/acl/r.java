package com.google.android.libraries.navigation.internal.acl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f13083a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f13084d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13086c = 1;

    static {
        r rVar = new r();
        f13083a = rVar;
        bi.E(r.class, rVar);
    }

    private r() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13083a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, p.f13080a});
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f13083a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13084d;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f13084d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13083a);
                        f13084d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
