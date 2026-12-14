package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f13251a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f13252e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13254c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f13255d;

    static {
        h hVar = new h();
        f13251a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13251a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f13251a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13252e;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f13252e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13251a);
                        f13252e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
