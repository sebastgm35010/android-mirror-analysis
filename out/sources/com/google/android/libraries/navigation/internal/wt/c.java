package com.google.android.libraries.navigation.internal.wt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f38902a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f38903g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f38907e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38909h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public cs f38908f = cs.f15184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38904b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f38905c = x.f15339b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38906d = "";

    static {
        c cVar = new c();
        f38902a = cVar;
        bi.E(c.class, cVar);
    }

    private c() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38902a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{bc.aM, "b", bc.aL, "d", "e", "f", b.f38901a});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f38902a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38903g;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f38903g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38902a);
                        f38903g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
