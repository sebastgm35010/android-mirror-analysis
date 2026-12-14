package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final an f15589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.f f15592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.d f15593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f15594f = 2;

    static {
        an anVar = new an();
        f15589a = anVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(an.class, anVar);
    }

    private an() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15594f);
        }
        if (i8 == 2) {
            return new dk(f15589a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new an();
        }
        if (i8 == 4) {
            return new am();
        }
        if (i8 == 5) {
            return f15589a;
        }
        if (i8 != 6) {
            this.f15594f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15590b;
        if (bcVar == null) {
            synchronized (an.class) {
                try {
                    bcVar = f15590b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15589a);
                        f15590b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
