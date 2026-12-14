package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f14578a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f14579f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f14582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14583e = "";

    static {
        aj ajVar = new aj();
        f14578a = ajVar;
        bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14578a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ခ\u0001\u0003ဈ\u0002", new Object[]{"b", bc.aL, ah.f14573a, "d", "e"});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ag();
        }
        if (i8 == 5) {
            return f14578a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14579f;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f14579f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14578a);
                        f14579f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
