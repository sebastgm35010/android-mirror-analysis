package com.google.android.libraries.navigation.internal.zl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42499a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42500e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42503d;

    static {
        b bVar = new b();
        f42499a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        dj djVar = dj.f15216a;
        this.f42502c = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42499a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဈ\u0000\u0003င\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42499a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42500e;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42500e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42499a);
                        f42500e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
