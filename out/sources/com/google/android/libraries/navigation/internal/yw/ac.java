package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;
import com.google.android.libraries.navigation.internal.ys.bo;
import com.google.android.libraries.navigation.internal.ys.bt;
import com.google.android.libraries.navigation.internal.ys.cb;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ac f41973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bh f41974b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f41975l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bz f41978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yt.h f41979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ae f41980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f41981h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ah f41982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f41983j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bo f41984k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f41985m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private aa f41986n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ys.ab f41987o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ys.ad f41988p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ys.f f41989q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yt.f f41990r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private s f41991s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private bt f41992t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f41993u = 2;

    static {
        ac acVar = new ac();
        f41973a = acVar;
        bi.E(ac.class, acVar);
        f41974b = bi.t(cb.f40803a, acVar, acVar, null, 67, es.f15293k, ac.class);
    }

    private ac() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f41978e = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41993u);
        }
        if (i8 == 2) {
            return new dk(f41973a, "\u0001\u000e\u0000\u0003\u0001X\u000e\u0000\u0001\u0006\u0001ᐉ\u0000\u0014\u001b\u001cဉ\u0018\u001eᐉ\u001a\u001fဉ\u001d ဉ\u001f!ဉ #ဉ\"$ဉ#9ᐉ\u001b<ᐉ;>ᐉ=OᐉHXဉP", new Object[]{bc.aL, "d", "m", "n", "e", com.google.android.libraries.navigation.internal.yx.b.class, "f", "o", "g", bc.aM, bc.aI, "j", "k", "p", "q", "r", bc.aH, bc.aO});
        }
        if (i8 == 3) {
            return new ac();
        }
        if (i8 == 4) {
            return new ab();
        }
        if (i8 == 5) {
            return f41973a;
        }
        if (i8 != 6) {
            this.f41993u = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f41975l;
        if (bcVar == null) {
            synchronized (ac.class) {
                try {
                    bcVar = f41975l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41973a);
                        f41975l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
