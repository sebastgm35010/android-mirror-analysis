package com.google.android.libraries.navigation.internal.aca;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11203a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f11204l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11205b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11207d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ed f11214k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11206c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bz f11208e = dj.f15216a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11209f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11210g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f11211h = "";

    static {
        d dVar = new d();
        f11203a = dVar;
        bi.E(d.class, dVar);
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
            return new dk(f11203a, "\u0000\t\u0000\u0001\u0001\n\t\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0004Ț\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0002\t\f\nဉ\u0000", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aM, bc.aI, "j", "k"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f11203a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11204l;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f11204l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11203a);
                        f11204l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
