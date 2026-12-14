package com.google.android.libraries.navigation.internal.wj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38698a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f38699e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38702d;

    static {
        b bVar = new b();
        f38698a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38698a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f38698a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38699e;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f38699e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38698a);
                        f38699e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
