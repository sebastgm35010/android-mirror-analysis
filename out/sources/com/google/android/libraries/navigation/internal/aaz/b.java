package com.google.android.libraries.navigation.internal.aaz;

import com.google.android.libraries.navigation.internal.acn.n;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f8410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f8412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f8413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8414f = 2;

    static {
        b bVar = new b();
        f8409a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        x xVar = x.f15339b;
        bj bjVar = bj.f15127a;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8414f);
        }
        if (i8 == 2) {
            return new dk(f8409a, "\u0001\u0002\u0000\u0001\u0003\f\u0002\u0000\u0000\u0002\u0003ᐉ\u0002\fᐉ\b", new Object[]{bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f8409a;
        }
        if (i8 != 6) {
            this.f8414f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f8410b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f8410b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8409a);
                        f8410b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
