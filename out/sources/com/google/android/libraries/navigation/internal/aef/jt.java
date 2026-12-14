package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class jt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jt f17339a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17340c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public jn f17341b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nz f17343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17344f = 2;

    static {
        jt jtVar = new jt();
        f17339a = jtVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jt.class, jtVar);
    }

    private jt() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17344f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17339a, "\u0001\u0002\u0000\u0001\u0001\u0005\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0005ဉ\u0004", new Object[]{"d", "b", "e"});
        }
        if (i8 == 3) {
            return new jt();
        }
        if (i8 == 4) {
            return new js();
        }
        if (i8 == 5) {
            return f17339a;
        }
        if (i8 != 6) {
            this.f17344f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17340c;
        if (bcVar == null) {
            synchronized (jt.class) {
                try {
                    bcVar = f17340c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17339a);
                        f17340c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
