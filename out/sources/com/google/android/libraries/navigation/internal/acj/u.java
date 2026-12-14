package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.hi;
import com.google.android.libraries.navigation.internal.ace.jc;
import com.google.android.libraries.navigation.internal.ace.je;
import com.google.android.libraries.navigation.internal.ace.jm;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f13019a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f13020k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public hi f13022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adc.d f13024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13027h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13029j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f13030l = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bz f13028i = dj.f15216a;

    static {
        u uVar = new u();
        f13019a = uVar;
        bi.E(u.class, uVar);
    }

    private u() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13030l);
        }
        if (i8 == 2) {
            return new dk(f13019a, "\u0001\b\u0000\u0001\u0002\u000b\b\u0000\u0001\u0003\u0002ᐉ\u0001\u0003င\u0002\u0004ᐉ\u0003\u0005᠌\u0004\u0006Л\u0007᠌\u0005\b᠌\u0006\u000bင\t", new Object[]{"b", bc.aL, "d", "e", "f", je.f12383a, bc.aI, fy.class, "g", jc.f12377a, bc.aM, jm.f12435a, "j"});
        }
        if (i8 == 3) {
            return new u();
        }
        if (i8 == 4) {
            return new t();
        }
        if (i8 == 5) {
            return f13019a;
        }
        if (i8 != 6) {
            this.f13030l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13020k;
        if (bcVar == null) {
            synchronized (u.class) {
                try {
                    bcVar = f13020k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13019a);
                        f13020k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        bz bzVar = this.f13028i;
        if (bzVar.c()) {
            return;
        }
        this.f13028i = bi.y(bzVar);
    }
}
