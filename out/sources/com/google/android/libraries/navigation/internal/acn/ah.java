package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f13160a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f13161h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bq f13163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bq f13164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bz f13166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yt.l f13167g;

    static {
        ah ahVar = new ah();
        f13160a = ahVar;
        bi.E(ah.class, ahVar);
    }

    private ah() {
        bj bjVar = bj.f15127a;
        this.f13163c = bjVar;
        this.f13164d = bjVar;
        this.f13166f = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13160a, "\u0001\u0005\u0000\u0001\u0002\u001a\u0005\u0000\u0003\u0000\u0002ࠞ\u0003ࠞ\tဇ\u0005\r\u001b\u001aဉ\u0013", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ac.f13111a, "d", af.f13138a, "e", "f", d.class, "g"});
        }
        if (i8 == 3) {
            return new ah();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f13160a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13161h;
        if (bcVar == null) {
            synchronized (ah.class) {
                try {
                    bcVar = f13161h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13160a);
                        f13161h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        bz bzVar = this.f13166f;
        if (bzVar.c()) {
            return;
        }
        this.f13166f = bi.y(bzVar);
    }
}
