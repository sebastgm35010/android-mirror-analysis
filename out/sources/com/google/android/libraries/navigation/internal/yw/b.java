package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.ys.cd;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42047a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f42048k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42049b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public cd f42051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42053f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f42056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f42057j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f42058l = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42050c = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42054g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f42055h = -1;

    static {
        b bVar = new b();
        f42047a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42058l);
        }
        if (i8 == 2) {
            return new dk(f42047a, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0000\u0001\u0001င\u0000\u0002င\u0003\u0005င\u0005\u0006င\u0006\u0007င\u0007\bင\u0004\rᐉ\u000b\u000fဉ\u0002", new Object[]{"b", bc.aL, "e", "g", bc.aM, bc.aI, "f", "j", "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42047a;
        }
        if (i8 != 6) {
            this.f42058l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42048k;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42048k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42047a);
                        f42048k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
