package com.google.android.libraries.navigation.internal.dv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f23217a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f23218d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f23219b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f23222f = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f23220c = x.f15339b;

    static {
        q qVar = new q();
        f23217a = qVar;
        bi.E(q.class, qVar);
    }

    private q() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f23222f);
        }
        if (i8 == 2) {
            return new dk(f23217a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ည\u0001", new Object[]{"e", "b", bc.aL});
        }
        if (i8 == 3) {
            return new q();
        }
        if (i8 == 4) {
            return new p();
        }
        if (i8 == 5) {
            return f23217a;
        }
        if (i8 != 6) {
            this.f23222f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f23218d;
        if (bcVar == null) {
            synchronized (q.class) {
                try {
                    bcVar = f23218d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f23217a);
                        f23218d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
