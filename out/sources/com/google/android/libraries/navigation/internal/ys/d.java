package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f40815a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f40816j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f40823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f40824i;

    static {
        d dVar = new d();
        f40815a = dVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            com.google.android.libraries.navigation.internal.adh.bo boVar = b.f40699a;
            return new dk(f40815a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, boVar, "d", boVar, "e", boVar, "f", boVar, "g", boVar, com.umeng.analytics.pro.bc.aM, boVar, com.umeng.analytics.pro.bc.aI, boVar});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f40815a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40816j;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f40816j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40815a);
                        f40816j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
