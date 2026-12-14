package com.google.android.libraries.navigation.internal.zj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.yt.n;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f42484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.b f42487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.d f42488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.f f42489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n f42490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f42491h = 2;

    static {
        h hVar = new h();
        f42484a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42491h);
        }
        if (i8 == 2) {
            return new dk(f42484a, "\u0001\u0004\u0000\u0001\u0001\u0013\u0004\u0000\u0000\u0004\u0001ᐉ\u0000\u0004ᐉ\u0002\fᐉ\r\u0013ᐉ\u0012", new Object[]{bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f42484a;
        }
        if (i8 != 6) {
            this.f42491h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42485b;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f42485b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42484a);
                        f42485b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
