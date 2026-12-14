package com.google.android.libraries.navigation.internal.acd;

import com.google.android.libraries.navigation.internal.acg.am;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f11433a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f11434g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11439f;

    static {
        j jVar = new j();
        f11433a = jVar;
        bi.E(j.class, jVar);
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
            return new dk(f11433a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"b", bc.aL, k.f11440a, "d", g.f11422a, "e", e.f11415a, "f", am.f12606a});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f11433a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11434g;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f11434g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11433a);
                        f11434g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
