package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f16101a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f16102f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adv.d f16104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zz.f f16106e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f16107g = 2;

    static {
        g gVar = new g();
        f16101a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16107g);
        }
        if (i8 == 2) {
            return new dk(f16101a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"b", bc.aL, "d", e.f16087a, "e"});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f16101a;
        }
        if (i8 != 6) {
            this.f16107g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16102f;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f16102f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16101a);
                        f16102f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
