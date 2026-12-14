package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f12883a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f12884g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12886c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12888e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acl.n f12891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f12892j = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12887d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12889f = dj.f15216a;

    static {
        x xVar = new x();
        f12883a = xVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(x.class, xVar);
    }

    private x() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12892j);
        }
        if (i8 == 2) {
            return new dk(f12883a, "\u0001\u0005\u0000\u0001\u0001\b\u0005\u0000\u0001\u0002\u0001᠌\u0000\u0002ဈ\u0001\u0003င\u0002\u0004Л\bᐉ\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, v.f12872a, "d", "e", "f", t.class, com.umeng.analytics.pro.bc.aI});
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f12883a;
        }
        if (i8 != 6) {
            this.f12892j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12884g;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f12884g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12883a);
                        f12884g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
