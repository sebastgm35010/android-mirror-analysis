package com.google.android.libraries.navigation.internal.adc;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f14934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f14935e = 2;

    static {
        b bVar = new b();
        f14931a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14935e);
        }
        if (i8 == 2) {
            return new dk(f14931a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14931a;
        }
        if (i8 != 6) {
            this.f14935e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f14932b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f14932b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14931a);
                        f14932b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
