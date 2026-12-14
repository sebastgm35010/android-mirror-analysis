package com.google.android.libraries.navigation.internal.adc;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f14936a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f14937f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14941e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f14942g = 2;

    static {
        d dVar = new d();
        f14936a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14942g);
        }
        if (i8 == 2) {
            return new dk(f14936a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f14936a;
        }
        if (i8 != 6) {
            this.f14942g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f14937f;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f14937f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14936a);
                        f14937f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
