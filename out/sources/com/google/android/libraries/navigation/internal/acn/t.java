package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f13289a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f13290d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13292c;

    static {
        t tVar = new t();
        f13289a = tVar;
        bi.E(t.class, tVar);
    }

    private t() {
        dj djVar = dj.f15216a;
        this.f13292c = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13289a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0000\u0004ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f13289a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13290d;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f13290d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13289a);
                        f13290d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
