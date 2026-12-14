package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f42628a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f42629d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42631c;

    static {
        v vVar = new v();
        f42628a = vVar;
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
            return new dk(f42628a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, e.f42556a});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f42628a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42629d;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f42629d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42628a);
                        f42629d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
