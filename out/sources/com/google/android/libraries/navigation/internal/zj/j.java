package com.google.android.libraries.navigation.internal.zj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f42492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f42495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f42496e = 2;

    static {
        j jVar = new j();
        f42492a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42496e);
        }
        if (i8 == 2) {
            return new dk(f42492a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f42492a;
        }
        if (i8 != 6) {
            this.f42496e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42493b;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f42493b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42492a);
                        f42493b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
