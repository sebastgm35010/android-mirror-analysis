package com.google.android.libraries.navigation.internal.afg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f20190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f20191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f20193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f20194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f20195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m f20196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f20197h = 2;

    static {
        o oVar = new o();
        f20190a = oVar;
        bi.E(o.class, oVar);
    }

    private o() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f20197h);
        }
        if (i8 == 2) {
            return new dk(f20190a, "\u0001\u0004\u0000\u0001\u0007\u001d\u0004\u0000\u0000\u0004\u0007ᐉ\u0006\bᐉ\u0017\u0010ᐉ\u000b\u001dᐉ\u0012", new Object[]{bc.aL, "d", "g", "e", "f"});
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f20190a;
        }
        if (i8 != 6) {
            this.f20197h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f20191b;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f20191b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f20190a);
                        f20191b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
