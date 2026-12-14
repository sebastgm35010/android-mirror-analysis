package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final at f13204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private al f13207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acp.b f13208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f13209f = 2;

    static {
        at atVar = new at();
        f13204a = atVar;
        bi.E(at.class, atVar);
    }

    private at() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13209f);
        }
        if (i8 == 2) {
            return new dk(f13204a, "\u0001\u0002\u0000\u0001\u0003\r\u0002\u0000\u0000\u0002\u0003ᐉ\u0003\rᐉ\b", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new at();
        }
        if (i8 == 4) {
            return new as();
        }
        if (i8 == 5) {
            return f13204a;
        }
        if (i8 != 6) {
            this.f13209f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13205b;
        if (bcVar == null) {
            synchronized (at.class) {
                try {
                    bcVar = f13205b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13204a);
                        f13205b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
