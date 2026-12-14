package com.google.android.libraries.navigation.internal.dv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f23188a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f23189g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f23191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23192d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f23194f;

    static {
        k kVar = new k();
        f23188a = kVar;
        bi.E(k.class, kVar);
    }

    private k() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f23188a, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0001\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new k();
        }
        if (i8 == 4) {
            return new j();
        }
        if (i8 == 5) {
            return f23188a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f23189g;
        if (bcVar == null) {
            synchronized (k.class) {
                try {
                    bcVar = f23189g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f23188a);
                        f23189g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
