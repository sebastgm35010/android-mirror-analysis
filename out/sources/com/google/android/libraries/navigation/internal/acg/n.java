package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f12850a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f12851f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bb f12854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zw.d f12855e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.d f12856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.d f12857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f12858i = 2;

    static {
        n nVar = new n();
        f12850a = nVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(n.class, nVar);
    }

    private n() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12858i);
        }
        if (i8 == 2) {
            return new dk(f12850a, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0004\u0001ᐉ\u0003\u0002ဋ\u0000\u0003ᐉ\u0004\u0005ᐉ\u0005\u0006ᐉ\u0006", new Object[]{"b", "d", com.umeng.analytics.pro.bc.aL, "e", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f12850a;
        }
        if (i8 != 6) {
            this.f12858i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12851f;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f12851f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12850a);
                        f12851f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
