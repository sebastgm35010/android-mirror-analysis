package com.google.android.libraries.navigation.internal.dv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f23223a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile dg f23224q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f23226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f23232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23234k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f23236m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f23238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f23239p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte f23240r = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f23235l = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x f23237n = x.f15339b;

    static {
        s sVar = new s();
        f23223a = sVar;
        bi.E(s.class, sVar);
    }

    private s() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f23240r);
        }
        if (i8 == 2) {
            return new dk(f23223a, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0001\u0001ᐉ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bင\u0007\tင\b\nဈ\t\u000bဂ\n\fည\u000b\rဇ\f\u000eဂ\r", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aM, bc.aI, "j", "k", "l", "m", "n", "o", "p"});
        }
        if (i8 == 3) {
            return new s();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f23223a;
        }
        if (i8 != 6) {
            this.f23240r = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f23224q;
        if (bcVar == null) {
            synchronized (s.class) {
                try {
                    bcVar = f23224q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f23223a);
                        f23224q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
