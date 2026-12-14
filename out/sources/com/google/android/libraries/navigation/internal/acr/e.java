package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f14599a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14600e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14602c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14604f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14601b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14603d = "";

    static {
        e eVar = new e();
        f14599a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14599a, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002;\u0000\u0003=\u0000\u00047\u0000\u0005:\u0000", new Object[]{bc.aL, "b", "f", "d"});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f14599a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14600e;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f14600e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14599a);
                        f14600e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
