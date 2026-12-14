package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bi f40740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.bh f40741b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f40742i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f40746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yt.b f40747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yt.l f40748h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ab f40749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j f40750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yt.f f40751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private bm f40752m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yu.b f40753n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.s f40754o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte f40755p = 2;

    static {
        bi biVar = new bi();
        f40740a = biVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bi.class, biVar);
        f40741b = com.google.android.libraries.navigation.internal.adh.bi.t(cb.f40803a, biVar, biVar, null, 363, es.f15293k, bi.class);
    }

    private bi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40755p);
        }
        if (i8 == 2) {
            return new dk(f40740a, "\u0004\t\u0000\u0003\u0001H\t\u0000\u0000\u0005\u0001ᐉ\u0000\u0007ᐉ\u0006\u000bᐉ\n\u000eဂ\r\u0012ᐉ\u0011%ဉ$+ဉ*7ᐉ6HဉG", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "j", "k", "l", "f", "m", "g", "n", "o", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new bi();
        }
        if (i8 == 4) {
            return new bh();
        }
        if (i8 == 5) {
            return f40740a;
        }
        if (i8 != 6) {
            this.f40755p = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40742i;
        if (bcVar == null) {
            synchronized (bi.class) {
                try {
                    bcVar = f40742i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40740a);
                        f40742i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
