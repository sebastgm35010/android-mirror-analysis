package com.google.android.libraries.navigation.internal.aeb;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16025a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f16026d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16028c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16027b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f16029e = 2;

    static {
        e eVar = new e();
        f16025a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16029e);
        }
        if (i8 == 2) {
            return new dk(f16025a, "\u0001\u0003\u0001\u0000\u0002\u0004\u0003\u0000\u0000\u0002\u0002м\u0000\u0003м\u0000\u0004<\u0000", new Object[]{bc.aL, "b", l.class, h.class, p.class});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f16025a;
        }
        if (i8 != 6) {
            this.f16029e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16026d;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f16026d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16025a);
                        f16026d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
