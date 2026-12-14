package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.abb.nz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f18045a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f18046f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18049d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18050e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private nz f18051g;

    static {
        j jVar = new j();
        f18045a = jVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f18045a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, h.f18040a, "g", "d", "e"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f18045a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f18046f;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f18046f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18045a);
                        f18046f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
