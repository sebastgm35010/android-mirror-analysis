package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class jb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jb f17273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.ay f17276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17279g = 2;

    static {
        jb jbVar = new jb();
        f17273a = jbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jb.class, jbVar);
    }

    private jb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17279g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17273a, "\u0001\u0003\u0000\u0001\u0001\u0007\u0003\u0000\u0000\u0002\u0001ᐉ\u0000\u0005ဉ\u0004\u0007ᐉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new jb();
        }
        if (i8 == 4) {
            return new ja();
        }
        if (i8 == 5) {
            return f17273a;
        }
        if (i8 != 6) {
            this.f17279g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17274b;
        if (bcVar == null) {
            synchronized (jb.class) {
                try {
                    bcVar = f17274b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17273a);
                        f17274b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
