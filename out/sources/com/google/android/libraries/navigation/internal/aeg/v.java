package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f18084a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f18085e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18086b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f18088d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ab f18089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f18090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f18091h = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18087c = 1;

    static {
        v vVar = new v();
        f18084a = vVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f18091h);
        }
        if (i8 == 2) {
            return new dk(f18084a, "\u0001\u0004\u0000\u0001\u0001\u000e\u0004\u0000\u0000\u0004\u0001ᴌ\u0000\u0002ᐉ\u0001\rᐉ\u0004\u000eᐉ\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, t.f18077a, "d", "f", "g"});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f18084a;
        }
        if (i8 != 6) {
            this.f18091h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f18085e;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f18085e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18084a);
                        f18085e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
