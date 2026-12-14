package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f14667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zj.f f14670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aaz.b f14671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adx.f f14672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f14673g = 2;

    static {
        o oVar = new o();
        f14667a = oVar;
        bi.E(o.class, oVar);
    }

    private o() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14673g);
        }
        if (i8 == 2) {
            return new dk(f14667a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0003\u0001ᐉ\u0000\u0002ᐉ\u0002\u0004ᐉ\u0001", new Object[]{bc.aL, "d", "f", "e"});
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f14667a;
        }
        if (i8 != 6) {
            this.f14673g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f14668b;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f14668b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14667a);
                        f14668b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
