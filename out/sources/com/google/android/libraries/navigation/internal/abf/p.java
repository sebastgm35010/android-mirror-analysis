package com.google.android.libraries.navigation.internal.abf;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f10446a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f10447f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f10450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abg.j f10451e;

    static {
        p pVar = new p();
        f10446a = pVar;
        bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10446a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f10446a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10447f;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f10447f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10446a);
                        f10447f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
