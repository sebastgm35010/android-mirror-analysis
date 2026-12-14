package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ax extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ax f15625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.b f15628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15629e = 2;

    static {
        ax axVar = new ax();
        f15625a = axVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ax.class, axVar);
    }

    private ax() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15629e);
        }
        if (i8 == 2) {
            return new dk(f15625a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ax();
        }
        if (i8 == 4) {
            return new aw();
        }
        if (i8 == 5) {
            return f15625a;
        }
        if (i8 != 6) {
            this.f15629e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15626b;
        if (bcVar == null) {
            synchronized (ax.class) {
                try {
                    bcVar = f15626b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15625a);
                        f15626b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
