package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bv extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bv f12783a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12784e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12785b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f12788f = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12786c = 37;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12787d = dj.f15216a;

    static {
        bv bvVar = new bv();
        f12783a = bvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bv.class, bvVar);
    }

    private bv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12788f);
        }
        if (i8 == 2) {
            return new dk(f12783a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0002\u0001ᴌ\u0000\u0002Л", new Object[]{"b", com.umeng.analytics.pro.bc.aL, bt.f12756a, "d", bs.class});
        }
        if (i8 == 3) {
            return new bv();
        }
        if (i8 == 4) {
            return new bq();
        }
        if (i8 == 5) {
            return f12783a;
        }
        if (i8 != 6) {
            this.f12788f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12784e;
        if (bcVar == null) {
            synchronized (bv.class) {
                try {
                    bcVar = f12784e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12783a);
                        f12784e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f12787d;
        if (bzVar.c()) {
            return;
        }
        this.f12787d = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
