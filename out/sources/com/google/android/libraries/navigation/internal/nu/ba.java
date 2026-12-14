package com.google.android.libraries.navigation.internal.nu;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ba extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ba f29482a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f29483i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aba.d f29485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f29486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f29487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public az f29488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29490h;

    static {
        ba baVar = new ba();
        f29482a = baVar;
        bi.E(ba.class, baVar);
    }

    private ba() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f29482a, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ဉ\u0003\u0005ဏ\u0004\u0006ဏ\u0005", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aM});
        }
        if (i8 == 3) {
            return new ba();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f29482a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f29483i;
        if (bcVar == null) {
            synchronized (ba.class) {
                try {
                    bcVar = f29483i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f29482a);
                        f29483i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
