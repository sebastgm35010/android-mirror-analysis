package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f40650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adp.b f40653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40654e = 2;

    static {
        ab abVar = new ab();
        f40650a = abVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ab.class, abVar);
    }

    private ab() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40654e);
        }
        if (i8 == 2) {
            return new dk(f40650a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f40650a;
        }
        if (i8 != 6) {
            this.f40654e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40651b;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f40651b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40650a);
                        f40651b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
