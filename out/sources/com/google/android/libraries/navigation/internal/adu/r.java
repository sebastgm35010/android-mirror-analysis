package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.ck;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f15741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ck f15744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15745e = 2;

    static {
        r rVar = new r();
        f15741a = rVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(r.class, rVar);
    }

    private r() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15745e);
        }
        if (i8 == 2) {
            return new dk(f15741a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f15741a;
        }
        if (i8 != 6) {
            this.f15745e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15742b;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f15742b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15741a);
                        f15742b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
