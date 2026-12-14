package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ax extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ax f12672a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f12673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f12675d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12674b = dj.f15216a;

    static {
        ax axVar = new ax();
        f12672a = axVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ax.class, axVar);
    }

    private ax() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12675d);
        }
        if (i8 == 2) {
            return new dk(f12672a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", av.class});
        }
        if (i8 == 3) {
            return new ax();
        }
        if (i8 == 4) {
            return new aw();
        }
        if (i8 == 5) {
            return f12672a;
        }
        if (i8 != 6) {
            this.f12675d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12673c;
        if (bcVar == null) {
            synchronized (ax.class) {
                try {
                    bcVar = f12673c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12672a);
                        f12673c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
