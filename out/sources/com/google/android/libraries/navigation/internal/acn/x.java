package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.ace.be;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f13320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private be f13323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yt.n f13324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f13325f = 2;

    static {
        x xVar = new x();
        f13320a = xVar;
        bi.E(x.class, xVar);
    }

    private x() {
        dj djVar = dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13325f);
        }
        if (i8 == 2) {
            return new dk(f13320a, "\u0001\u0002\u0000\u0001\"7\u0002\u0000\u0000\u0002\"ᐉ\b7ᐉ\f", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f13320a;
        }
        if (i8 != 6) {
            this.f13325f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13321b;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f13321b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13320a);
                        f13321b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
