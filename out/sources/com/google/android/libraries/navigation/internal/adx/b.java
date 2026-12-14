package com.google.android.libraries.navigation.internal.adx;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.d f15782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15783e = 2;

    static {
        b bVar = new b();
        f15779a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15783e);
        }
        if (i8 == 2) {
            return new dk(f15779a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15779a;
        }
        if (i8 != 6) {
            this.f15783e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15780b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15780b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15779a);
                        f15780b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
