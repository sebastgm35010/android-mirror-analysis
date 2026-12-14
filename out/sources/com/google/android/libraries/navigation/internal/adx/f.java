package com.google.android.libraries.navigation.internal.adx;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f15789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f15792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15793e = 2;

    static {
        f fVar = new f();
        f15789a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15793e);
        }
        if (i8 == 2) {
            return new dk(f15789a, "\u0001\u0001\u0000\u0001\u0019\u0019\u0001\u0000\u0000\u0001\u0019ᐉ\u0003", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f15789a;
        }
        if (i8 != 6) {
            this.f15793e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15790b;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f15790b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15789a);
                        f15790b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
