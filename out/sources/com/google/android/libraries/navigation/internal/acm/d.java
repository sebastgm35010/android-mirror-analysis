package com.google.android.libraries.navigation.internal.acm;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.zw.f;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f13100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f13103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f13104e = 2;

    static {
        d dVar = new d();
        f13100a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13104e);
        }
        if (i8 == 2) {
            return new dk(f13100a, "\u0001\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0001\u0006ᐉ\t", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f13100a;
        }
        if (i8 != 6) {
            this.f13104e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13101b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f13101b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13100a);
                        f13101b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
