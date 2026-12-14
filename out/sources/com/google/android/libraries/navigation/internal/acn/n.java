package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.aco.gf;
import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f13266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gf f13269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private al f13270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ba f13271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13272g = 2;

    static {
        n nVar = new n();
        f13266a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
        dj djVar = dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13272g);
        }
        if (i8 == 2) {
            return new dk(f13266a, "\u0001\u0003\u0000\u0001\u00061\u0003\u0000\u0000\u0001\u0006ဉ\u0004\u000fᐉ\u000f1ဉ\u001c", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f13266a;
        }
        if (i8 != 6) {
            this.f13272g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13267b;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f13267b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13266a);
                        f13267b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
