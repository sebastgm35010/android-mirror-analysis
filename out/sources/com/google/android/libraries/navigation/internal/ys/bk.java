package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.yu.ee;
import com.google.android.libraries.navigation.internal.yu.eg;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bk f40756a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f40757g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.ay f40759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.ak f40760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.bs f40761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yt.d f40762f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yt.f f40764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private bm f40765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yu.b f40766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ee f40767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private eg f40768m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f40769n = 2;

    static {
        bk bkVar = new bk();
        f40756a = bkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bk.class, bkVar);
    }

    private bk() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40769n);
        }
        if (i8 == 2) {
            return new dk(f40756a, "\u0004\t\u0000\u0002\u0004/\t\u0000\u0000\u0002\u0004ဉ\u0003\nဉ\u0007\rဉ\n\u000fᐉ\u000e\u0013ᐉ\u0012\u001fဉ\u001f%ဉ#-ဉ+/ဉ-", new Object[]{"b", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aL, "d", "e", com.umeng.analytics.pro.bc.aI, "j", "f", "k", "l", "m"});
        }
        if (i8 == 3) {
            return new bk();
        }
        if (i8 == 4) {
            return new bj();
        }
        if (i8 == 5) {
            return f40756a;
        }
        if (i8 != 6) {
            this.f40769n = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40757g;
        if (bcVar == null) {
            synchronized (bk.class) {
                try {
                    bcVar = f40757g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40756a);
                        f40757g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
