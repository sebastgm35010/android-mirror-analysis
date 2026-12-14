package com.google.android.libraries.navigation.internal.wq;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38874a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f38875j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f38877c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f38878d = x.f15339b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38879e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bz f38880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bz f38881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f38882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f38883i;

    static {
        b bVar = new b();
        f38874a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        dj djVar = dj.f15216a;
        this.f38880f = djVar;
        this.f38881g = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38874a, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"b", "e", bc.aL, "d", "f", e.class, "g", bc.aM, bc.aI});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f38874a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38875j;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f38875j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38874a);
                        f38875j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
