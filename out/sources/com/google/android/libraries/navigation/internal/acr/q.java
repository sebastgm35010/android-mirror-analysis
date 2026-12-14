package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f14674a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f14675f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f14677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public am f14678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14679e = "";

    static {
        q qVar = new q();
        f14674a = qVar;
        bi.E(q.class, qVar);
    }

    private q() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14674a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0003ဉ\u0002\u0004ဈ\u0003", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new q();
        }
        if (i8 == 4) {
            return new p();
        }
        if (i8 == 5) {
            return f14674a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14675f;
        if (bcVar == null) {
            synchronized (q.class) {
                try {
                    bcVar = f14675f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14674a);
                        f14675f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
