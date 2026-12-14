package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ap extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f12633a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f12634f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12635b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f12639g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12636c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12637d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12638e = dj.f15216a;

    static {
        ap apVar = new ap();
        f12633a = apVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ap.class, apVar);
    }

    private ap() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12639g);
        }
        if (i8 == 2) {
            return new dk(f12633a, "\u0001\u0003\u0000\u0001\u0002\f\u0003\u0000\u0001\u0001\u0002ဈ\u0000\u0003ဈ\u0001\fЛ", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", bv.class});
        }
        if (i8 == 3) {
            return new ap();
        }
        if (i8 == 4) {
            return new ao();
        }
        if (i8 == 5) {
            return f12633a;
        }
        if (i8 != 6) {
            this.f12639g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12634f;
        if (bcVar == null) {
            synchronized (ap.class) {
                try {
                    bcVar = f12634f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12633a);
                        f12634f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f12638e;
        if (bzVar.c()) {
            return;
        }
        this.f12638e = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
