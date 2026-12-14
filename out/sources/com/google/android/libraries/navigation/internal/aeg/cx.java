package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cx f17961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f17962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acl.n f17964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f17965e = 2;

    static {
        cx cxVar = new cx();
        f17961a = cxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cx.class, cxVar);
    }

    private cx() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17965e);
        }
        if (i8 == 2) {
            return new dk(f17961a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cx();
        }
        if (i8 == 4) {
            return new cw();
        }
        if (i8 == 5) {
            return f17961a;
        }
        if (i8 != 6) {
            this.f17965e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17962b;
        if (bcVar == null) {
            synchronized (cx.class) {
                try {
                    bcVar = f17962b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17961a);
                        f17962b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
