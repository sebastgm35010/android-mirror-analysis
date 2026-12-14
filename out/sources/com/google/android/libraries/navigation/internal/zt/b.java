package com.google.android.libraries.navigation.internal.zt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42703a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f42704d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42705b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42706c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42707e;

    static {
        b bVar = new b();
        f42703a = bVar;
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
            return new dk(f42703a, "\u0001\u0002\u0000\u0001\u0001\u0004\u0002\u0000\u0000\u0000\u0001ဈ\u0001\u0004ဈ\u0000", new Object[]{"e", bc.aL, "b"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42703a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42704d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42704d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42703a);
                        f42704d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
