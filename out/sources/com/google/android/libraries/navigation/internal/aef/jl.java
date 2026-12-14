package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class jl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jl f17312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17317f = 2;

    static {
        jl jlVar = new jl();
        f17312a = jlVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jl.class, jlVar);
    }

    private jl() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17317f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17312a, "\u0001\u0002\u0000\u0001\u0006\r\u0002\u0000\u0000\u0001\u0006ᐉ\u0005\rဉ\b", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new jl();
        }
        if (i8 == 4) {
            return new jk();
        }
        if (i8 == 5) {
            return f17312a;
        }
        if (i8 != 6) {
            this.f17317f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17313b;
        if (bcVar == null) {
            synchronized (jl.class) {
                try {
                    bcVar = f17313b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17312a);
                        f17313b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
