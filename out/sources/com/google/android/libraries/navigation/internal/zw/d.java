package com.google.android.libraries.navigation.internal.zw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f42726a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42727e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42730d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f42731f = 2;

    static {
        d dVar = new d();
        f42726a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42731f);
        }
        if (i8 == 2) {
            return new dk(f42726a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔆ\u0000\u0002ᔆ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f42726a;
        }
        if (i8 != 6) {
            this.f42731f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42727e;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f42727e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42726a);
                        f42727e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
