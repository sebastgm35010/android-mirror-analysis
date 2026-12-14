package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f13261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f13264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f13265e = 2;

    static {
        l lVar = new l();
        f13261a = lVar;
        bi.E(l.class, lVar);
    }

    private l() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13265e);
        }
        if (i8 == 2) {
            return new dk(f13261a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f13261a;
        }
        if (i8 != 6) {
            this.f13265e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13262b;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f13262b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13261a);
                        f13262b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
