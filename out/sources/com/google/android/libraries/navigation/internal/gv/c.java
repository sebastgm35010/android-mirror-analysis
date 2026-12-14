package com.google.android.libraries.navigation.internal.gv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f25265a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f25266d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25267b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25268c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25269e;

    static {
        c cVar = new c();
        f25265a = cVar;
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
            return new dk(f25265a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"e", "b", bc.aL});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f25265a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f25266d;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f25266d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f25265a);
                        f25266d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
