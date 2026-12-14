package com.google.android.libraries.navigation.internal.aeb;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16030a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f16031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f16033d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f16032b = dj.f15216a;

    static {
        f fVar = new f();
        f16030a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16033d);
        }
        if (i8 == 2) {
            return new dk(f16030a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", e.class});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f16030a;
        }
        if (i8 != 6) {
            this.f16033d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16031c;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f16031c;
                    if (bcVar == null) {
                        bcVar = new bc(f16030a);
                        f16031c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
