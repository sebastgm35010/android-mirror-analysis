package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.android.libraries.navigation.internal.adh.bi implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f17677a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17678f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17679b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17682e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private nz f17683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f17684h = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17680c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17681d = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        y yVar = new y();
        f17677a = yVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(y.class, yVar);
    }

    private y() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17684h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17677a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0001\u0001Л\u0002ဉ\u0000\u0003ည\u0001\u0004ဂ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, en.class, "g", "d", "e"});
        }
        if (i8 == 3) {
            return new y();
        }
        if (i8 == 4) {
            return new x();
        }
        if (i8 == 5) {
            return f17677a;
        }
        if (i8 != 6) {
            this.f17684h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17678f;
        if (bcVar == null) {
            synchronized (y.class) {
                try {
                    bcVar = f17678f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17677a);
                        f17678f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void e() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f17680c;
        if (bzVar.c()) {
            return;
        }
        this.f17680c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
