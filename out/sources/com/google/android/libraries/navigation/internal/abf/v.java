package com.google.android.libraries.navigation.internal.abf;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f10458a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10459e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10462d;

    static {
        v vVar = new v();
        f10458a = vVar;
        bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10458a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f10458a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10459e;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f10459e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10458a);
                        f10459e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
