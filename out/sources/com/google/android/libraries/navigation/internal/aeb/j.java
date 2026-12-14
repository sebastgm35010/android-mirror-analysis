package com.google.android.libraries.navigation.internal.aeb;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f16037a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f16038e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16039b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f16041d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16042f = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16040c = "";

    static {
        j jVar = new j();
        f16037a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16042f);
        }
        if (i8 == 2) {
            return new dk(f16037a, "\u0001\u0002\u0000\u0001\u0002\u0004\u0002\u0000\u0000\u0001\u0002ဈ\u0001\u0004ᐉ\u0003", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f16037a;
        }
        if (i8 != 6) {
            this.f16042f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16038e;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f16038e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16037a);
                        f16038e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
