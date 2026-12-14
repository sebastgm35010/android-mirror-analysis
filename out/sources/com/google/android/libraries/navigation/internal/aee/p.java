package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f16124a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f16125g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16128d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16130f;

    static {
        p pVar = new p();
        f16124a = pVar;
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
            return new dk(f16124a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f16124a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f16125g;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f16125g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16124a);
                        f16125g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
