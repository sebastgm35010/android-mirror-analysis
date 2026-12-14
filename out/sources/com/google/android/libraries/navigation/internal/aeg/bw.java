package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bw f17850a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f17851g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f17853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17855e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f17857h = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17856f = dj.f15216a;

    static {
        bw bwVar = new bw();
        f17850a = bwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bw.class, bwVar);
    }

    private bw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17857h);
        }
        if (i8 == 2) {
            return new dk(f17850a, "\u0004\u0004\u0000\u0001\"%\u0004\u0000\u0001\u0004\"ᔉ\u0000#ᔄ\u0001$ᔄ\u0002%б", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", bv.class});
        }
        if (i8 == 3) {
            return new bw();
        }
        if (i8 == 4) {
            return new bt();
        }
        if (i8 == 5) {
            return f17850a;
        }
        if (i8 != 6) {
            this.f17857h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17851g;
        if (bcVar == null) {
            synchronized (bw.class) {
                try {
                    bcVar = f17851g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17850a);
                        f17851g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
