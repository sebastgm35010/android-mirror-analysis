package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f15728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f15731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v f15732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private v f15733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.f f15734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f15735h = 2;

    static {
        n nVar = new n();
        f15728a = nVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(n.class, nVar);
    }

    private n() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15735h);
        }
        if (i8 == 2) {
            return new dk(f15728a, "\u0001\u0004\u0000\u0001\u0001Ϫ\u0004\u0000\u0000\u0004\u0001ᐉ\u0001\u0002ᐉ\u0002\u0005ᐉ\u0003Ϫᐉ\u0010", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f15728a;
        }
        if (i8 != 6) {
            this.f15735h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15729b;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f15729b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15728a);
                        f15729b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
